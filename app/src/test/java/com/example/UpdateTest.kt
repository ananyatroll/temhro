package com.example

import android.app.Application
import android.content.Intent
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.test.core.app.ApplicationProvider
import com.example.ui.TranslationManager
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
    private inner class Site(var code: Int = next, var sha: String = sum, var breaksOnce: Boolean = false) : AutoCloseable {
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

    @After fun end() = Updates.forget()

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
        waitFor { Updates.update.value?.step == Update.Step.Ready }
        rule.waitForIdle()
        val sent = shadowOf(app).nextStartedActivity
        assertEquals("application/vnd.android.package-archive", sent.type)
        assertEquals("content", sent.data!!.scheme)
        assertTrue(sent.flags and Intent.FLAG_GRANT_READ_URI_PERMISSION != 0)
        assertArrayEquals(apk, app.contentResolver.openInputStream(sent.data!!)!!.use { it.readBytes() })
        rule.onNodeWithTag("update_install").assertIsDisplayed() // for who said no to the phone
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
    fun notNowIsKeptForADayButNotWhenTheStudentAsks(): Unit = Site().use { site ->
        val now = System.currentTimeMillis()
        Updates.site = site.url
        Updates.look(app, now = now)
        waitFor { Updates.isAsking.value }
        Updates.later(app, now)
        assertFalse(Updates.isAsking.value)
        fun again(hours: Int) { Updates.forget(); Updates.site = site.url; Updates.look(app, now = now + hours * 3_600_000L); waitFor { Updates.update.value != null }; Thread.sleep(100) }
        again(5)
        assertFalse(Updates.isAsking.value)
        Updates.look(app, isAsked = true)
        assertTrue(Updates.isAsking.value)
        again(25)
        assertTrue(Updates.isAsking.value)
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
