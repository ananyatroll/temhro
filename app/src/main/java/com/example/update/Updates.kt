package com.example.update

import android.content.Context
import android.content.Intent
import android.content.SharedPreferences
import android.net.Uri
import android.os.Build
import android.provider.Settings
import android.util.Log
import androidx.core.content.FileProvider
import com.example.BuildConfig
import com.example.ui.tools.TimerStore
import java.io.File
import java.io.FileOutputStream
import java.io.IOException
import java.net.HttpURLConnection
import java.net.URL
import java.security.MessageDigest
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.delay
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import org.json.JSONObject

/** What the website says about the newest app. */
data class NewVersion(val code: Int, val name: String, val size: Long, val sha256: String)

data class Update(val version: NewVersion, val step: Step, val percent: Int = 0) {
    enum class Step { Offered, Loading, Ready, Failed }
}

/** The app looks on its website for a newer one, downloads it when the student wants it, and hands it to the installer of the phone. */
object Updates {
    enum class Look { Looking, Newest, NoAnswer }

    internal const val SITE = "https://temhiro-web.vercel.app"
    private const val AWAY = 10 * 60_000L
    private const val GOES_ON = "update_goes_on"

    internal var site = SITE
    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.IO)
    private var job: Job? = null
    private var isOpened = false
    private var leftAt = 0L
    private var isWatched = false

    val update = MutableStateFlow<Update?>(null)

    /** The popup is wanted. It waits until the student is not in the middle of something. */
    val isAsking = MutableStateFlow(false)

    /** The student tapped for it, so the popup comes at once, whatever else is still waiting for its turn. */
    val isTapped = MutableStateFlow(false)

    /** The small popup of the first seconds is open: the app looks for an update. */
    val isChecking = MutableStateFlow(false)

    /** How the last look went, for the popup of the start and the row in the profile. */
    val look = MutableStateFlow<Look?>(null)

    private fun prefs(context: Context): SharedPreferences = TimerStore.prefs(context)
    private fun folder(context: Context) = File(context.cacheDir, "updates")
    internal fun file(context: Context, version: NewVersion) = File(folder(context), "temhiro-${version.sha256.take(16)}.apk")

    /** The Play Store keeps its own apps up to date and does not want them to do it themselves. */
    private fun isFromPlay(context: Context) = runCatching {
        val source = if (Build.VERSION.SDK_INT >= 30) context.packageManager.getInstallSourceInfo(context.packageName).installingPackageName
        else @Suppress("DEPRECATION") context.packageManager.getInstallerPackageName(context.packageName)
        source == "com.android.vending"
    }.getOrDefault(false)

    /**
     * The student opened the app: it says that it looks for an update, and offers one every time.
     * Coming back from the bank app, Telegram or the camera is not opening it, so a short time away does not count.
     */
    fun opened(context: Context, now: Long = System.currentTimeMillis()) {
        if (isOpened && now - leftAt in 0 until AWAY) return
        isOpened = true
        if (isFromPlay(context)) return
        val step = update.value?.step
        if (step == Update.Step.Loading) return
        // Android closed the app when it got the permission; then the installer comes at once
        val goesOn = prefs(context).getInt(GOES_ON, 0) != 0
        look(context)
        if (!goesOn) isChecking.value = true
    }

    fun left(now: Long = System.currentTimeMillis()) {
        leftAt = now
    }

    /** [isAsked]: the student tapped the row, so the popup comes at once. */
    fun look(context: Context, isAsked: Boolean = false) {
        val app = context.applicationContext
        if (isAsked) {
            isTapped.value = true // a look that is already going on sees this too
            if (update.value != null) {
                isAsking.value = true
                return
            }
        }
        if (isFromPlay(app) || job?.isActive == true) return
        val prefs = prefs(app)
        look.value = Look.Looking
        job = scope.launch {
            val version = fetchVersion(site)
            if (version == null) {
                look.value = Look.NoAnswer
                isTapped.value = false
                return@launch
            }
            if (version.code <= BuildConfig.VERSION_CODE) {
                update.value = null
                isAsking.value = false
                isTapped.value = false
                folder(app).deleteRecursively() // the file of the version that is running now
                look.value = Look.Newest
                return@launch
            }
            val isHere = isWhole(file(app, version), version)
            update.value = Update(version, if (isHere) Update.Step.Ready else Update.Step.Offered)
            if (isHere && prefs.getInt(GOES_ON, 0) == version.code) isTapped.value = true // Android closed the app when it got the permission
            isAsking.value = true
            look.value = Look.Newest
        }
    }

    /** Not now. It asks again when the app is opened the next time, or when the row in the profile is tapped. A download goes on. */
    fun later(context: Context) {
        isAsking.value = false
        isTapped.value = false
        isWatched = false
        prefs(context).edit().remove(GOES_ON).apply()
    }

    fun download(context: Context) {
        val app = context.applicationContext
        val version = update.value?.version ?: return
        if (update.value?.step == Update.Step.Loading) return
        job?.cancel() // a look at the website must not swallow the tap
        isWatched = true
        update.value = Update(version, Update.Step.Loading)
        job = scope.launch {
            val dest = file(app, version)
            var isHere = false
            // On slow internet the line breaks often. What came is kept, so it goes on from there
            for (turn in 1..5) {
                isHere = fetchApp(site, version, dest) { percent -> update.update { it?.copy(percent = percent) } }
                if (isHere || !partOf(dest).exists()) break
                if (turn < 5) delay(3_000)
            }
            update.value = Update(version, if (isHere) Update.Step.Ready else Update.Step.Failed)
            if (isHere) isAsking.value = true // it was asked for, so it comes back when it is ready
        }
    }

    /** The phone asks the student itself, and takes only an app with the same signature as this one. */
    fun install(context: Context) {
        val version = update.value?.version ?: return
        val file = file(context, version)
        if (!file.exists()) { // the phone cleared it away to make room
            update.value = Update(version, Update.Step.Offered)
            return
        }
        if (!mayInstall(context)) {
            // Straight to the right switch, because the phone's own message about it often leads nowhere. Written at once, because Android may close the app there
            prefs(context).edit().putInt(GOES_ON, version.code).commit()
            try {
                context.startActivity(Intent(Settings.ACTION_MANAGE_UNKNOWN_APP_SOURCES, Uri.parse("package:${context.packageName}")).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK))
                return
            } catch (e: Exception) {
                Log.w("Updates", "This phone has no page for the permission", e)
            }
        }
        try {
            val address = FileProvider.getUriForFile(context, "${context.packageName}.scans", file)
            context.startActivity(
                Intent(Intent.ACTION_VIEW).setDataAndType(address, "application/vnd.android.package-archive")
                    .addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION or Intent.FLAG_ACTIVITY_NEW_TASK)
            )
        } catch (e: Exception) {
            Log.e("Updates", "The installer did not open", e)
            update.value = Update(version, Update.Step.Failed)
        }
    }

    private fun mayInstall(context: Context) = Build.VERSION.SDK_INT < 26 || context.packageManager.canRequestPackageInstalls()

    /** True once: for who watched the download need not tap again, and for who comes back from the settings of the phone with the permission. */
    fun goesOn(context: Context): Boolean {
        if (isWatched) {
            isWatched = false
            return true
        }
        val prefs = prefs(context)
        if (prefs.getInt(GOES_ON, 0) != update.value?.version?.code || !mayInstall(context)) return false
        prefs.edit().remove(GOES_ON).apply()
        return true
    }

    /** The way that always works: the browser of the phone downloads the app. */
    fun openSite(context: Context) {
        runCatching { context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse("$SITE/temhiro.apk")).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)) }
    }

    internal fun forget() {
        job?.cancel()
        job = null
        isOpened = false
        leftAt = 0L
        isChecking.value = false
        update.value = null
        isAsking.value = false
        isTapped.value = false
        isWatched = false
        look.value = null
        site = SITE
    }
}

private fun open(address: String, from: Long = 0): HttpURLConnection = (URL(address).openConnection() as HttpURLConnection).apply {
    connectTimeout = 30_000
    readTimeout = 30_000
    useCaches = false
    setRequestProperty("User-Agent", "Temhiro")
    setRequestProperty("Accept-Encoding", "identity")
    if (from > 0) setRequestProperty("Range", "bytes=$from-")
}

/** Null when there is no internet or no sensible answer. */
internal suspend fun fetchVersion(site: String): NewVersion? = withContext(Dispatchers.IO) {
    var connection: HttpURLConnection? = null
    try {
        connection = open("$site/version.json")
        if (connection.responseCode != 200) return@withContext null
        val json = JSONObject(connection.inputStream.use { it.readBytes() }.decodeToString())
        NewVersion(json.getInt("code"), json.getString("name").take(12), json.getLong("size"), json.getString("sha256").lowercase())
            .takeIf { it.size > 0 && Regex("[0-9a-f]{64}").matches(it.sha256) }
    } catch (e: Exception) {
        if (e is CancellationException) throw e
        null
    } finally {
        connection?.disconnect()
    }
}

internal fun isWhole(file: File, version: NewVersion): Boolean {
    if (file.length() != version.size) return false
    val digest = MessageDigest.getInstance("SHA-256")
    file.inputStream().use { input -> val part = ByteArray(65_536); while (true) { val n = input.read(part); if (n < 0) break; digest.update(part, 0, n) } }
    return digest.digest().joinToString("") { "%02x".format(it) } == version.sha256
}

internal fun partOf(file: File) = File(file.parentFile, "${file.name}.part")

/** Goes on where a broken download stopped. Only the exact file the website named is ever kept. */
internal suspend fun fetchApp(site: String, version: NewVersion, dest: File, onPercent: (Int) -> Unit): Boolean = withContext(Dispatchers.IO) {
    val part = partOf(dest)
    var connection: HttpURLConnection? = null
    try {
        dest.parentFile?.mkdirs()
        dest.parentFile?.listFiles()?.forEach { if (it != dest && it != part) it.delete() }
        if (isWhole(dest, version)) return@withContext true
        if (part.length() >= version.size) part.delete()
        var here = part.length()
        connection = open("$site/temhiro.apk", here)
        val goesOn = connection.responseCode == 206 && connection.getHeaderField("Content-Range").orEmpty().startsWith("bytes $here-")
        if (!goesOn) {
            if (connection.responseCode != 200) throw IOException("Answer ${connection.responseCode}")
            here = 0
        }
        connection.inputStream.use { input ->
            FileOutputStream(part, goesOn).use { output ->
                val bytes = ByteArray(65_536)
                while (true) {
                    val n = input.read(bytes)
                    if (n < 0) break
                    ensureActive()
                    output.write(bytes, 0, n)
                    here += n
                    if (here > version.size) throw IOException("More than was announced")
                    onPercent((here * 100 / version.size).toInt().coerceIn(0, 99))
                }
            }
        }
        if (part.length() < version.size) return@withContext false // what came is kept for the next try
        if (isWhole(part, version) && part.renameTo(dest)) true else { part.delete(); false }
    } catch (e: Exception) {
        if (e is CancellationException) throw e
        if (part.length() > version.size) part.delete()
        Log.w("Updates", "The update did not come: ${e.javaClass.simpleName}")
        false
    } finally {
        connection?.disconnect()
    }
}
