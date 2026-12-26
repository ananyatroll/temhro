package com.example

import com.example.ui.screens.downloadTextbookToCache
import com.example.ui.screens.partOfBook
import kotlinx.coroutines.cancelAndJoin
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertArrayEquals
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.rules.TemporaryFolder
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import java.net.InetAddress
import java.net.ServerSocket
import java.util.concurrent.CopyOnWriteArrayList
import java.util.concurrent.CountDownLatch
import java.util.concurrent.TimeUnit
import kotlin.concurrent.thread

/** A pause keeps what is here, and the next try goes on from there. */
@RunWith(RobolectricTestRunner::class)
class BookDownloadTest {
    @get:Rule val folder = TemporaryFolder()

    private val book = "%PDF-1.4".toByteArray() + ByteArray(200_000) { (it % 251).toByte() }
    private val half = book.size / 2

    /** Answers like a book server. The first answer stops in the middle: [hangs] leaves the line open, otherwise it breaks. */
    private inner class Server(val hangs: Boolean, val knowsRanges: Boolean = true) : AutoCloseable {
        private val socket = ServerSocket(0, 10, InetAddress.getByName("127.0.0.1"))
        private val release = CountDownLatch(1)
        val asked = CopyOnWriteArrayList<Int>()
        val url = "http://127.0.0.1:${socket.localPort}/book.pdf"

        init {
            thread(isDaemon = true) {
                while (!socket.isClosed) {
                    val client = try { socket.accept() } catch (e: Exception) { break }
                    thread(isDaemon = true) {
                        client.use {
                            val lines = it.getInputStream().bufferedReader().let { reader -> generateSequence { reader.readLine()?.takeIf(String::isNotEmpty) }.toList() }
                            val start = lines.firstOrNull { line -> line.startsWith("Range:", true) }?.substringAfter("bytes=")?.substringBefore("-")?.toInt() ?: 0
                            val isFirst = asked.isEmpty()
                            asked += start
                            val from = if (knowsRanges) start else 0
                            val head = if (from > 0) "HTTP/1.1 206 Partial Content\r\nContent-Range: bytes $from-${book.size - 1}/${book.size}\r\n" else "HTTP/1.1 200 OK\r\n"
                            val out = it.getOutputStream()
                            out.write("${head}Content-Length: ${book.size - from}\r\nConnection: close\r\n\r\n".toByteArray())
                            out.write(book, from, (if (isFirst) half else book.size) - from)
                            out.flush()
                            if (isFirst && hangs) release.await(10, TimeUnit.SECONDS)
                        }
                    }
                }
            }
        }

        fun letGo() = release.countDown()
        override fun close() { letGo(); socket.close() }
    }

    @Test
    fun aPausedBookGoesOnFromWhereItWas() = runBlocking {
        Server(hangs = true).use { server ->
            val dest = folder.root.resolve("a.pdf")
            var percent = 0
            val first = launch(kotlinx.coroutines.Dispatchers.IO) { downloadTextbookToCache(server.url, dest) { percent = it } }
            while (percent < 49) Thread.sleep(10)
            first.cancel()
            server.letGo()
            first.cancelAndJoin()
            val kept = partOfBook(dest).length().toInt()
            assertTrue("$kept", kept in 1..half)
            assertFalse(dest.exists())
            val seen = mutableListOf<Int>()
            assertTrue(downloadTextbookToCache(server.url, dest) { seen += it })
            assertEquals(listOf(0, kept), server.asked)
            assertTrue(seen.first() >= 40)
            assertArrayEquals(book, dest.readBytes())
            assertFalse(partOfBook(dest).exists())
        }
    }

    @Test
    fun aLostConnectionIsNotAFinishedBook() = runBlocking {
        Server(hangs = false).use { server ->
            val dest = folder.root.resolve("b.pdf")
            assertFalse(downloadTextbookToCache(server.url, dest) {})
            assertFalse(dest.exists())
            assertTrue(downloadTextbookToCache(server.url, dest) {})
            assertArrayEquals(book, dest.readBytes())
        }
    }

    @Test
    fun aServerThatSendsTheWholeBookAgainIsFine() = runBlocking {
        Server(hangs = false, knowsRanges = false).use { server ->
            val dest = folder.root.resolve("c.pdf")
            downloadTextbookToCache(server.url, dest) {}
            assertTrue(downloadTextbookToCache(server.url, dest) {})
            assertArrayEquals(book, dest.readBytes())
        }
    }
}
