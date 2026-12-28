package com.example

import android.app.Application
import android.content.Intent
import android.provider.Settings
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertWidthIsAtLeast
import androidx.compose.ui.unit.dp
import com.example.ui.StudyViewModel
import com.example.ui.components.TappedCard
import com.example.ui.screens.DashboardScreen
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onAllNodesWithTag
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.test.core.app.ApplicationProvider
import com.example.ui.TranslationManager
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import com.example.ui.screens.CheckingDialog
import com.example.ui.screens.UpdateDialog
import com.example.ui.theme.MyApplicationTheme
import com.example.update.NewVersion
import com.example.update.Update
import com.example.update.Updates
import com.example.update.fetchApp
import com.example.update.fetchVersion
import java.io.File
import java.net.InetAddress
import java.net.ServerSocket
import java.security.MessageDigest
import java.util.concurrent.CopyOnWriteArrayList
import kotlin.concurrent.thread
import kotlinx.coroutines.runBlocking
import org.junit.After
import org.junit.Assert.assertArrayEquals
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.Shadows.shadowOf
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class UpdateTest {
    @get:Rule val rule = createComposeRule()
    private val app = ApplicationProvider.getApplicationContext<Application>()
    private val apk = ByteArray(300_000) { (it % 241).toByte() }
    private val sum = MessageDigest.getInstance("SHA-256").digest(apk).joinToString("") { "%02x".format(it) }
    private val next = BuildConfig.VERSION_CODE + 1

    /** A small website. [breaksOnce]: the first download stops in the middle. */
    private inner class Site(var code: Int = next, var sha: String = sum, var breaksOnce: Boolean = false, var waits: Long = 0) : AutoCloseable {
        private val socket = ServerSocket(0, 10, InetAddress.getByName("127.0.0.1"))
        val url = "http://127.0.0.1:${socket.localPort}"
        val starts = CopyOnWriteArrayList<Int>()

        init {
            thread(isDaemon = true) {
                while (true) {
                    val client = try { socket.accept() } catch (e: Exception) { break }
                    thread(isDaemon = true) {
                        client.use {
                            val lines = it.getInputStream().bufferedReader().let { reader -> generateSequence { reader.readLine()?.takeIf(String::isNotEmpty) }.toList() }
                            val out = it.getOutputStream()
                            if ("version.json" in lines.first()) {
                                Thread.sleep(waits)
                                val words = """{"code":$code,"name":"9.9","size":${apk.size},"sha256":"$sha"}"""
                                out.write("HTTP/1.1 200 OK\r\nContent-Length: ${words.length}\r\nConnection: close\r\n\r\n$words".toByteArray())
                            } else {
                                val from = lines.firstOrNull { l -> l.startsWith("Range:", true) }?.substringAfter("bytes=")?.substringBefore("-")?.toInt() ?: 0
                                starts += from
                                out.write((if (from > 0) "HTTP/1.1 206 Partial Content\r\nContent-Range: bytes $from-${apk.size - 1}/${apk.size}\r\n" else "HTTP/1.1 200 OK\r\n").toByteArray())
                                out.write("Content-Length: ${apk.size - from}\r\nConnection: close\r\n\r\n".toByteArray())
                                out.write(apk, from, (if (breaksOnce) apk.size / 2 else apk.size) - from)
                                breaksOnce = false
                            }
                            out.flush()
                        }
                    }
                }
            }
        }

        override fun close() = socket.close()
    }

    @Before fun allowed() = shadowOf(app.packageManager).setCanRequestPackageInstalls(true)

    @After fun end() {
        Updates.forget()
        // It remembers the folders of the first test, and every test has its own
        androidx.core.content.FileProvider::class.java.getDeclaredField("sCache").apply { isAccessible = true }.let { (it.get(null) as MutableMap<*, *>).clear() }
    }

    private fun words(key: String) = TranslationManager.get(key, "en")
    private fun waitFor(what: () -> Boolean) = rule.waitFor(10_000) { what() }

    @Test
    fun aNewVersionIsOfferedDownloadedAndHandedToThePhone(): Unit = Site().use { site ->
        Updates.site = site.url
        Updates.look(app)
        waitFor { Updates.isAsking.value }
        assertEquals(Update.Step.Offered, Updates.update.value?.step)
        rule.setContent { MyApplicationTheme { UpdateDialog("en") } }
        rule.onNodeWithText("Temhiro 9.9 is here", substring = true).assertIsDisplayed()
        rule.onNodeWithTag("update_now").performClick()
        waitFor { rule.waitForIdle(); shadowOf(app).peekNextStartedActivity() != null }
        assertEquals(Update.Step.Ready, Updates.update.value?.step)
        val sent = shadowOf(app).nextStartedActivity
        assertEquals("application/vnd.android.package-archive", sent.type)
        assertEquals("content", sent.data!!.scheme)
        assertTrue(sent.flags and Intent.FLAG_GRANT_READ_URI_PERMISSION != 0)
        assertArrayEquals(apk, app.contentResolver.openInputStream(sent.data!!)!!.use { it.readBytes() })
        rule.onNodeWithTag("update_install").assertIsDisplayed() // for who said no to the phone
    }

    @Test
    fun withoutThePermissionItOpensTheRightSwitchAndGoesOnAfterwards(): Unit = Site().use { site ->
        shadowOf(app.packageManager).setCanRequestPackageInstalls(false)
        Updates.site = site.url
        Updates.look(app)
        waitFor { Updates.isAsking.value }
        Updates.later(app)
        Updates.look(app, isAsked = true)
        Updates.download(app)
        waitFor { Updates.update.value?.step == Update.Step.Ready }
        Updates.goesOn(app)
        Updates.install(app)
        val page = shadowOf(app).nextStartedActivity
        assertEquals(Settings.ACTION_MANAGE_UNKNOWN_APP_SOURCES, page.action)
        assertEquals("package:${app.packageName}", page.dataString)

        assertFalse("back without the permission", Updates.goesOn(app))
        // Android closes the app when it gets the permission, so everything starts again, even after a "not now" of today
        Updates.forget()
        Updates.site = site.url
        shadowOf(app.packageManager).setCanRequestPackageInstalls(true)
        Updates.look(app)
        waitFor { Updates.isAsking.value }
        assertTrue(Updates.isTapped.value)
        rule.setContent { MyApplicationTheme { UpdateDialog("en") } }
        rule.waitForIdle()
        assertEquals("application/vnd.android.package-archive", shadowOf(app).nextStartedActivity.type)
        assertFalse(Updates.goesOn(app))
    }

    @Test
    fun aTapIsNeverSwallowedByALookThatIsGoingOn(): Unit = Site().use { site ->
        Updates.site = site.url
        Updates.look(app)
        waitFor { Updates.update.value != null }
        site.waits = 3_000
        Updates.look(app)
        Updates.download(app)
        assertEquals(Update.Step.Loading, Updates.update.value?.step)
        waitFor { Updates.update.value?.step == Update.Step.Ready }
    }

    @Test
    fun aDownloadThatBreaksGoesOnByItself(): Unit = Site(breaksOnce = true).use { site ->
        Updates.site = site.url
        Updates.look(app, isAsked = true)
        waitFor { Updates.isAsking.value }
        Updates.download(app)
        waitFor { Updates.update.value?.step == Update.Step.Ready }
        assertEquals(listOf(0, apk.size / 2), site.starts.toList())
    }

    @Test
    fun theBrowserIsThereForAPhoneThatDoesNotInstall(): Unit = Site().use { site ->
        Updates.site = site.url
        Updates.look(app)
        waitFor { Updates.isAsking.value }
        rule.setContent { MyApplicationTheme { UpdateDialog("en") } }
        rule.onNodeWithTag("update_site").assertDoesNotExist()
        Updates.update.value = Updates.update.value!!.copy(step = Update.Step.Failed)
        rule.onNodeWithTag("update_site").performClick()
        rule.waitForIdle()
        assertEquals("https://temhiro-web.vercel.app/temhiro.apk", shadowOf(app).nextStartedActivity.dataString)
    }

    @Test
    fun theSameOrAnOlderVersionIsNoUpdate(): Unit = Site(code = BuildConfig.VERSION_CODE).use { site ->
        Updates.site = site.url
        File(app.cacheDir, "updates").apply { mkdirs() }.resolve("old.apk").writeText("x")
        Updates.look(app, isAsked = true)
        waitFor { Updates.look.value == Updates.Look.Newest && !File(app.cacheDir, "updates").exists() }
        assertNull(Updates.update.value)
        assertFalse(Updates.isAsking.value)
    }

    @Test
    fun everyTimeTheAppIsOpenedItOffersTheUpdateAgain(): Unit = Site().use { site ->
        val now = System.currentTimeMillis()
        Updates.site = site.url
        Updates.opened(app, now)
        assertTrue(Updates.isChecking.value)
        waitFor { Updates.isAsking.value }
        Updates.isChecking.value = false
        Updates.later(app)
        assertFalse(Updates.isAsking.value)

        // A minute in the bank app is not a new start
        Updates.left(now)
        Updates.opened(app, now + 60_000L)
        assertFalse(Updates.isChecking.value || Updates.isAsking.value)
        Updates.left(now)
        Updates.opened(app, now + 11 * 60_000L)
        assertTrue(Updates.isChecking.value)
        waitFor { Updates.isAsking.value }

        Updates.later(app)
        Updates.forget() // the app was closed
        Updates.site = site.url
        Updates.opened(app, now + 12 * 60_000L)
        assertTrue(Updates.isChecking.value)
        waitFor { Updates.isAsking.value }
    }

    @Test
    fun theCheckingPopupSaysWhatItFoundAndLeavesByItself(): Unit = Site(waits = 2_000).use { site ->
        Updates.site = site.url
        rule.mainClock.autoAdvance = false
        rule.setContent { MyApplicationTheme { if (Updates.isChecking.collectAsState().value) CheckingDialog("en") } }
        Updates.opened(app)
        rule.mainClock.advanceTimeBy(500)
        rule.onNodeWithText("Checking for update").assertExists()
        rule.waitFor(10_000) { Updates.isAsking.value && Updates.look.value == Updates.Look.Newest }
        rule.mainClock.advanceTimeBy(300)
        rule.onNodeWithText(words("update_title")).assertExists()
        rule.mainClock.advanceTimeBy(1_500)
        assertTrue(Updates.isChecking.value)
        rule.mainClock.advanceTimeBy(2_500)
        assertFalse(Updates.isChecking.value)
        assertTrue("the popup of the update comes next", Updates.isAsking.value)
    }

    @Test
    @Config(qualifiers = "w320dp-h640dp-xhdpi")
    fun afterNotNowAButtonAtTheTopOpensTheUpdateAgain(): Unit = Site().use { site ->
        Updates.site = site.url
        val viewModel = StudyViewModel(app)
        viewModel.activateFreeTrialConfirmed("euee_natural", app)
        rule.setContent { MyApplicationTheme { DashboardScreen(viewModel); if (Updates.isAsking.collectAsState().value) UpdateDialog("en") } }
        rule.onNodeWithTag("update_button").assertDoesNotExist()
        Updates.look(app)
        waitFor { Updates.isAsking.value }
        rule.waitForIdle()
        fun button() = rule.onNodeWithTag("update_button").fetchSemanticsNode().boundsInRoot
        rule.onNodeWithTag("update_later").performClick()
        waitFor { !Updates.isAsking.value }
        rule.waitForIdle()
        assertTrue("the popup runs into the button", TappedCard.bounds!!.contains(button().center))
        // Everything at the top keeps the size of a finger, also on the smallest phone
        for (tag in listOf("tools_sidebar_toggle", "update_button", "theme_toggle", "language_button")) rule.onNodeWithTag(tag).assertIsDisplayed().assertWidthIsAtLeast(if (tag == "tools_sidebar_toggle") 40.dp else 48.dp)
        rule.onNodeWithTag("update_button").performClick()
        rule.waitForIdle()
        rule.onNodeWithTag("update_now").assertIsDisplayed()
        // The same for who goes on studying while it downloads
        TappedCard.bounds = null
        Updates.update.value = Updates.update.value!!.copy(step = Update.Step.Loading, percent = 40)
        rule.waitForIdle()
        rule.onNodeWithTag("update_later").performClick()
        waitFor { !Updates.isAsking.value }
        rule.waitForIdle()
        assertTrue(TappedCard.bounds!!.contains(button().center))
        assertEquals(Update.Step.Loading, Updates.update.value?.step)
        // The newest version is on the phone
        site.code = BuildConfig.VERSION_CODE
        Updates.look(app)
        waitFor { Updates.update.value == null }
        rule.waitForIdle()
        rule.onNodeWithTag("update_button").assertDoesNotExist()
    }

    @Test
    fun whoClosesTheCheckingPopupIsStillOfferedTheUpdate(): Unit = Site(waits = 1_500).use { site ->
        Updates.site = site.url
        rule.setContent { MyApplicationTheme { if (Updates.isChecking.collectAsState().value) CheckingDialog("en") else if (Updates.isAsking.collectAsState().value) UpdateDialog("en") } }
        rule.mainClock.autoAdvance = false
        Updates.opened(app)
        rule.mainClock.advanceTimeBy(700)
        rule.onNodeWithTag("update_checking_close").performClick()
        rule.mainClock.advanceTimeBy(1_000)
        assertFalse(Updates.isChecking.value)
        assertFalse(Updates.isAsking.value)
        // The answer comes from another thread, so the page may hear of it a moment later
        waitFor { rule.mainClock.advanceTimeBy(200); rule.onAllNodesWithTag("update_now").fetchSemanticsNodes().isNotEmpty() }
    }

    @Test
    fun aBrokenDownloadGoesOnAndAWrongFileIsNeverKept(): Unit = runBlocking {
        Site(breaksOnce = true).use { site ->
            val version = fetchVersion(site.url)!!
            val dest = File(app.cacheDir, "updates/a.apk")
            assertFalse(fetchApp(site.url, version, dest) {})
            assertFalse(dest.exists())
            assertTrue(fetchApp(site.url, version, dest) {})
            assertEquals(listOf(0, apk.size / 2), site.starts.toList())
            assertArrayEquals(apk, dest.readBytes())
            val wrong = NewVersion(next, "9.9", apk.size.toLong(), "0".repeat(64))
            assertFalse(fetchApp(site.url, wrong, File(app.cacheDir, "updates/b.apk")) {})
            assertEquals(0, File(app.cacheDir, "updates").listFiles()!!.size)
        }
    }

    @Test
    fun withoutInternetOrWithNonsenseNothingHappens(): Unit = runBlocking {
        assertNull(fetchVersion("http://127.0.0.1:1"))
        Site(sha = "abc").use { assertNull(fetchVersion(it.url)) }
        Updates.site = "http://127.0.0.1:1"
        Updates.look(app, isAsked = true)
        waitFor { Updates.look.value == Updates.Look.NoAnswer }
        assertFalse(Updates.isAsking.value)
    }
}
