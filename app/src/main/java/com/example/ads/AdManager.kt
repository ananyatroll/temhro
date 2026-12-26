package com.example.ads

import android.app.Activity
import android.content.Context
import android.content.ContextWrapper
import android.os.Handler
import android.os.Looper
import android.os.SystemClock
import android.telephony.TelephonyManager
import android.util.Log
import com.example.BuildConfig
import com.google.android.gms.ads.AdError
import com.google.android.gms.ads.AdRequest
import com.google.android.gms.ads.FullScreenContentCallback
import com.google.android.gms.ads.LoadAdError
import com.google.android.gms.ads.MobileAds
import com.google.android.gms.ads.RequestConfiguration
import com.google.android.gms.ads.interstitial.InterstitialAd
import com.google.android.gms.ads.interstitial.InterstitialAdLoadCallback
import com.google.android.ump.ConsentInformation
import com.google.android.ump.ConsentRequestParameters
import com.google.android.ump.UserMessagingPlatform
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import java.util.TimeZone
import kotlin.concurrent.thread

/** When a full-screen ad may be shown. Times are in milliseconds since the phone started. */
class InterstitialRules(startedAt: Long) {
    // As if one was just shown, so the first ad does not meet a student who only opened the app
    private var lastShownAt = startedAt - GAP + FIRST_WAIT

    fun mayShow(now: Long): Boolean = now - lastShownAt >= GAP

    fun shown(now: Long) { lastShownAt = now }

    companion object {
        const val GAP = 3 * 60_000L
        const val FIRST_WAIT = 60_000L

        /** Google refuses a full-screen ad that was loaded an hour ago. */
        const val FRESH_FOR = 55 * 60_000L
    }
}

/** Countries whose law asks for a consent form before any ad: the EU, its neighbours in the EEA, the UK and Switzerland. */
private val FORM_COUNTRIES = setOf(
    "at", "be", "bg", "hr", "cy", "cz", "dk", "ee", "fi", "fr", "de", "gr", "hu", "ie", "it", "lv", "lt", "lu", "mt", "nl",
    "pl", "pt", "ro", "sk", "si", "es", "se", "is", "li", "no", "gb", "ch"
)

/** For when Google's consent service gives no answer, which would otherwise stop all ads. Only where no form is needed. */
fun needsNoForm(country: String, timeZone: String): Boolean =
    if (country.isNotBlank()) country.lowercase(java.util.Locale.ROOT) !in FORM_COUNTRIES else timeZone.startsWith("Africa/")

/** What the owner reads about an ad that did not come. */
fun reasonOf(code: Int): String = when (code) {
    AdRequest.ERROR_CODE_NO_FILL -> "AdMob has no ad for this app now. Check in AdMob that the app and account are approved."
    AdRequest.ERROR_CODE_NETWORK_ERROR -> "No internet, or it is too slow"
    AdRequest.ERROR_CODE_INVALID_REQUEST -> "AdMob does not accept the ad ID"
    AdRequest.ERROR_CODE_APP_ID_MISSING -> "The AdMob app ID is missing"
    else -> "Error inside Google's ads"
}

/** 15 s, 30 s, 1 min, 2 min, then every 4 minutes. */
fun retryDelay(failures: Int): Long = 15_000L shl (failures - 1).coerceIn(0, 4)

fun bannerId(isTest: Boolean) = if (isTest) "ca-app-pub-3940256099942544/6300978111" else "ca-app-pub-3415839336282886/4115800948"
fun fullScreenId(isTest: Boolean) = if (isTest) "ca-app-pub-3940256099942544/1033173712" else "ca-app-pub-3415839336282886/1988331053"

/** The bottom banner and the full-screen ads. All of it runs on the main thread. */
object AdManager {
    private const val TAG = "AdManager"

    /** The owner can switch to Google's sample ads. When those show and the real ones do not, the app is right and AdMob holds the ads back.
     * Debug builds always start with them, because loading live ads while developing can get the AdMob account suspended. */
    val isTest = MutableStateFlow(BuildConfig.DEBUG)

    fun setTest(activity: Activity, isOn: Boolean) {
        if (isTest.value == isOn) return
        isTest.value = isOn
        interstitial = null
        isLoading = false
        failures = 0
        report.update { it + ("Banner" to "Waiting") + ("Full screen" to "Waiting") }
        val showAtOnce: (InterstitialAd) -> Unit = { ad -> if (!activity.isFinishing && !activity.isDestroyed) ad.show(activity) }
        loadInterstitial(activity.applicationContext, showAtOnce.takeIf { isOn })
    }

    private val _isReady = MutableStateFlow(false)

    /** True once the student's privacy choice is known and Google's ads have started. No ad may be asked for before. */
    val isReady: StateFlow<Boolean> = _isReady

    /** Only for the owner: how each part of the ads is doing, in plain words. */
    val report = MutableStateFlow(mapOf("Start" to "Not started yet", "Banner" to "Waiting", "Full screen" to "Waiting"))

    fun tell(part: String, words: String) = report.update { it + (part to words) }

    private val mainHandler = Handler(Looper.getMainLooper())
    private val rules = InterstitialRules(SystemClock.elapsedRealtime())
    private var isAskingConsent = false
    private var hasStarted = false
    private var interstitial: InterstitialAd? = null
    private var loadedAt = 0L
    private var isLoading = false
    private var failures = 0

    /** Called whenever the app comes to the front: without internet the first try fails, and the next one makes up for it. */
    fun start(activity: Activity) {
        if (hasStarted) return loadInterstitial(activity.applicationContext)
        if (isAskingConsent) return
        isAskingConsent = true
        val consent = UserMessagingPlatform.getConsentInformation(activity)
        consent.requestConsentInfoUpdate(
            activity,
            ConsentRequestParameters.Builder().setTagForUnderAgeOfConsent(false).build(),
            {
                UserMessagingPlatform.loadAndShowConsentFormIfRequired(activity) { error ->
                    if (error != null) Log.w(TAG, "Consent form: ${error.message}")
                    isAskingConsent = false
                    if (consent.canRequestAds()) startAds(activity.applicationContext)
                    else tell("Start", "Waiting for the privacy choice")
                }
            },
            { error ->
                Log.w(TAG, "Consent update: ${error.message}")
                isAskingConsent = false
                val isUnknown = consent.consentStatus == ConsentInformation.ConsentStatus.UNKNOWN
                if (consent.canRequestAds() || isUnknown && needsNoForm(countryOf(activity), TimeZone.getDefault().id)) startAds(activity.applicationContext)
                else tell("Start", "The privacy check failed: ${error.message}")
            }
        )
        // On slow internet the answer can take very long or never come
        mainHandler.postDelayed({
            isAskingConsent = false
            val isUnknown = consent.consentStatus == ConsentInformation.ConsentStatus.UNKNOWN
            if (!hasStarted && isUnknown && needsNoForm(countryOf(activity), TimeZone.getDefault().id)) startAds(activity.applicationContext)
        }, 6_000)
        // The answer of an earlier day still counts
        if (consent.canRequestAds()) startAds(activity.applicationContext)
    }

    private fun countryOf(context: Context): String {
        val phone = context.getSystemService(Context.TELEPHONY_SERVICE) as? TelephonyManager ?: return ""
        return phone.networkCountryIso.orEmpty().ifBlank { phone.simCountryIso.orEmpty() }
    }

    private fun startAds(context: Context) {
        if (hasStarted) return
        hasStarted = true
        tell("Start", "Starting")
        // Google's start-up reads files, which would hold up the first screen
        thread(name = "ads-start") {
            try {
                MobileAds.setRequestConfiguration(
                    RequestConfiguration.Builder().setMaxAdContentRating(RequestConfiguration.MAX_AD_CONTENT_RATING_G).build()
                )
                MobileAds.initialize(context) {
                    mainHandler.post {
                        _isReady.value = true
                        tell("Start", "Working")
                        loadInterstitial(context)
                    }
                }
            } catch (e: Exception) { // a phone without Google's services still has to work, just without ads
                Log.e(TAG, "Ads did not start", e)
                tell("Start", "Google's ads did not start on this phone")
            }
        }
    }

    private fun loadInterstitial(context: Context, onLoaded: ((InterstitialAd) -> Unit)? = null) {
        if (!_isReady.value || isLoading || interstitial != null) return
        isLoading = true
        val id = fullScreenId(isTest.value)
        InterstitialAd.load(context, id, AdRequest.Builder().build(), object : InterstitialAdLoadCallback() {
            override fun onAdLoaded(ad: InterstitialAd) {
                if (id != fullScreenId(isTest.value)) return // asked for before the owner switched
                interstitial = ad
                loadedAt = SystemClock.elapsedRealtime()
                isLoading = false
                failures = 0
                tell("Full screen", "Ready to show")
                if (onLoaded != null) {
                    interstitial = null
                    onLoaded(ad)
                    loadInterstitial(context)
                }
            }

            override fun onAdFailedToLoad(error: LoadAdError) {
                Log.w(TAG, "Full-screen ad not loaded: ${error.message} (${error.code})")
                if (id != fullScreenId(isTest.value)) return
                isLoading = false
                failures += 1
                tell("Full screen", "${reasonOf(error.code)} (${error.code})")
                // Then it waits until the app is opened again or an ad is due, instead of asking all day
                if (failures <= 5) mainHandler.postDelayed({ loadInterstitial(context) }, retryDelay(failures))
            }
        })
    }

    /** Shows a full-screen ad if one is due, then goes on with [next]. Without an ad [next] runs at once. */
    fun showAdThen(context: Context, next: () -> Unit) {
        val activity = findActivity(context)
        val now = SystemClock.elapsedRealtime()
        if (interstitial != null && now - loadedAt > InterstitialRules.FRESH_FOR) interstitial = null
        val ad = interstitial
        if (ad == null) loadInterstitial(context.applicationContext)
        if (ad == null || activity == null || activity.isFinishing || activity.isDestroyed || !rules.mayShow(now)) return next()

        interstitial = null // an ad can be shown once, and a second tap must not show it again
        var isDone = false
        fun goOn() {
            if (isDone) return
            isDone = true
            loadInterstitial(activity.applicationContext)
            next()
        }
        ad.fullScreenContentCallback = object : FullScreenContentCallback() {
            override fun onAdDismissedFullScreenContent() {
                rules.shown(SystemClock.elapsedRealtime())
                goOn()
            }

            override fun onAdFailedToShowFullScreenContent(error: AdError) {
                Log.w(TAG, "Full-screen ad not shown: ${error.message}")
                goOn()
            }
        }
        ad.show(activity)
    }

    fun findActivity(context: Context): Activity? =
        generateSequence(context) { (it as? ContextWrapper)?.baseContext }.filterIsInstance<Activity>().firstOrNull()
}
