package com.example.ads

import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clipToBounds
import androidx.compose.ui.layout.layout
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.Constraints
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.compose.LocalLifecycleOwner
import com.example.ui.components.lineColor
import com.google.android.gms.ads.AdListener
import com.google.android.gms.ads.AdRequest
import com.google.android.gms.ads.AdSize
import com.google.android.gms.ads.AdView
import com.google.android.gms.ads.LoadAdError
import kotlinx.coroutines.delay

/** The strip at the bottom of the app. It takes no room until there is an ad in it. */
@Composable
fun BannerAd(isVisible: Boolean, modifier: Modifier = Modifier) {
    val isReady by AdManager.isReady.collectAsState()
    val isTest by AdManager.isTest.collectAsState()
    if (!isReady) return
    BoxWithConstraints(modifier.fillMaxWidth()) {
        val width = maxWidth.value.toInt()
        val context = LocalContext.current
        val size = remember(width) { AdSize.getCurrentOrientationAnchoredAdaptiveBannerAdSize(context, width) }
        var isLoaded by remember(width, isTest) { mutableStateOf(false) }
        var failures by remember(width, isTest) { mutableIntStateOf(0) }
        val ad = remember(width, isTest) {
            // Fails on a phone whose web view is missing or being updated
            runCatching { AdView(context) }.getOrNull()?.apply {
                setAdSize(size)
                adUnitId = bannerId(isTest)
                adListener = object : AdListener() {
                    override fun onAdLoaded() {
                        isLoaded = true
                        failures = 0
                        AdManager.tell("Banner", "Showing")
                    }

                    override fun onAdFailedToLoad(error: LoadAdError) {
                        Log.w("BannerAd", "Banner not loaded: ${error.message} (${error.code})")
                        failures += 1
                        AdManager.tell("Banner", "${reasonOf(error.code)} (${error.code})")
                    }
                }
            }
        } ?: return@BoxWithConstraints
        var wasVisible by remember(width, isTest) { mutableStateOf(false) }
        LaunchedEffect(isVisible) { if (isVisible) wasVisible = true }
        LaunchedEffect(ad, failures, wasVisible) {
            // An ad that is already on the screen stays there when a newer one fails, and Google refreshes it by itself
            if (isLoaded || !wasVisible) return@LaunchedEffect
            if (failures > 0) delay(retryDelay(failures))
            ad.loadAd(AdRequest.Builder().build())
        }

        val lifecycle = LocalLifecycleOwner.current.lifecycle
        DisposableEffect(ad, lifecycle, isVisible) {
            // An ad nobody sees must not count or load new ones
            fun follow() = if (isVisible && lifecycle.currentState.isAtLeast(Lifecycle.State.RESUMED)) ad.resume() else ad.pause()
            val observer = LifecycleEventObserver { _, _ -> follow() }
            lifecycle.addObserver(observer)
            follow()
            onDispose { lifecycle.removeObserver(observer) }
        }
        DisposableEffect(ad) { onDispose { ad.destroy() } }

        BannerStrip(isVisible && isLoaded, size.height) { key(ad) { AndroidView({ ad }) } }
    }
}

/** A line and some room keep the ad apart from the buttons above it, so nobody taps it by mistake. */
@Composable
internal fun BannerStrip(isShown: Boolean, adHeight: Int, ad: @Composable () -> Unit) {
    // Google refuses to draw an ad in a place without height, so it always gets its full size and only the room for it is closed
    Column(
        Modifier.fillMaxWidth().clipToBounds().layout { inside, limits ->
            val strip = inside.measure(limits.copy(minHeight = 0, maxHeight = Constraints.Infinity))
            layout(strip.width, if (isShown) strip.height else 0) { strip.place(0, 0) }
        }.background(MaterialTheme.colorScheme.background)
    ) {
        HorizontalDivider(color = lineColor)
        Box(Modifier.fillMaxWidth().padding(top = 8.dp).height(adHeight.dp), contentAlignment = Alignment.Center) { ad() }
    }
}
