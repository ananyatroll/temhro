package com.example.ui.tools.scan

import android.app.Application
import android.content.Context
import android.graphics.Bitmap
import android.net.Uri
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.AndroidViewModel
import java.io.ByteArrayOutputStream
import java.io.File
import java.util.UUID
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import kotlinx.coroutines.withContext

/** A photo and what was done to it. The photo itself is never changed. */
data class ScanPage(val photo: File, val corners: Corners, val look: Look, val quarters: Int = 0, val id: String = UUID.randomUUID().toString())

private const val PREVIEW_SIDE = 1400
private const val FULL_SIDE = 3264
private const val MAX_PHOTO_BYTES = 60_000_000L

/** What is being scanned right now. The photos only live in the cache until the scan is saved or left. */
class ScanWork(app: Application) : AndroidViewModel(app) {
    private val folder = File(app.cacheDir, "scan")
    // Two photos at once would not fit in the memory of a small phone
    private val oneAtATime = Mutex()
    val pages = mutableStateListOf<ScanPage>()
    var isCard by mutableStateOf(false)

    init { clear() }

    fun start(card: Boolean) { clear(); isCard = card }

    fun clear() {
        pages.clear()
        folder.deleteRecursively()
        folder.mkdirs()
    }

    override fun onCleared() = clear()

    fun newPhoto() = File(folder.apply { mkdirs() }, "${UUID.randomUUID()}.jpg")

    /** The page of a photo with its corners found, or null when it is no picture. [seen] is what the camera found just before. */
    suspend fun pageOf(photo: File, seen: Corners? = null): Pair<ScanPage, Boolean>? = work {
        val small = loadPhoto(photo, PREVIEW_SIDE) ?: return@work null
        val found = findPaper(small, isCard) ?: seen
        small.recycle()
        ScanPage(photo, found ?: Corners.Inset, if (isCard) Look.Photo else Look.Clean) to (found != null)
    }

    /** Takes a copy, because the permission for a picked photo ends with this screen. */
    suspend fun copyOf(uri: Uri): File? = withContext(Dispatchers.IO) {
        val photo = newPhoto()
        val isWhole = runCatching {
            getApplication<Application>().contentResolver.openInputStream(uri)!!.use { from ->
                photo.outputStream().use { to ->
                    val piece = ByteArray(65_536)
                    var total = 0L
                    while (true) {
                        val read = from.read(piece)
                        if (read < 0) break
                        total += read
                        check(total <= MAX_PHOTO_BYTES)
                        to.write(piece, 0, read)
                    }
                }
            }
        }.isSuccess
        photo.takeIf { isWhole } ?: null.also { photo.delete() }
    }

    fun remove(page: ScanPage) {
        pages.remove(page)
        page.photo.delete()
    }

    suspend fun photo(page: ScanPage): Bitmap? = work { loadPhoto(page.photo, PREVIEW_SIDE) }

    suspend fun preview(page: ScanPage): Bitmap? = work { finished(page, PREVIEW_SIDE) }

    private fun finished(page: ScanPage, side: Int): Bitmap? {
        val photo = loadPhoto(page.photo, side) ?: return null
        val sheet = straighten(photo, page.corners, isCard)
        photo.recycle()
        dress(sheet, page.look)
        return turned(sheet, page.quarters)
    }

    /** Null when the phone has no room or the pages are damaged. */
    suspend fun save(name: String): File? = work {
        val sides = pages.map { page ->
            val sheet = finished(page, FULL_SIDE) ?: return@work null
            val out = ByteArrayOutputStream()
            sheet.compress(Bitmap.CompressFormat.JPEG, 85, out)
            Triple(out.toByteArray(), sheet.width, sheet.height).also { sheet.recycle() }
        }
        if (sides.isEmpty()) return@work null
        val paper = if (isCard) listOf(cardPage(sides)) else sides.map { (jpeg, width, height) -> sheetPage(jpeg, width, height) }
        Scans.add(getApplication(), name) { out -> writePdf(paper, out) }
    }

    private suspend fun <T> work(job: suspend () -> T?): T? = oneAtATime.withLock {
        withContext(Dispatchers.Default) {
            try { job() } catch (e: OutOfMemoryError) { null } catch (e: java.io.IOException) { null }
        }
    }
}

/** The scans that were saved. They stay on this phone: they are left out of backups and nothing sends them anywhere. */
object Scans {
    fun folder(context: Context) = File(context.filesDir, "scans").apply { mkdirs() }

    fun all(context: Context): List<File> = folder(context).listFiles { file -> file.extension == "pdf" }.orEmpty().sortedByDescending { it.lastModified() }

    /** A name that every phone and every app can store. */
    fun cleanName(name: String) = name.map { if (it in "\\/:*?\"<>|" || it.isISOControl()) ' ' else it }.joinToString("").replace(Regex("\\s+"), " ").trim(' ', '.').take(60).trim()

    fun freeName(context: Context, name: String, except: File? = null): File {
        val clean = cleanName(name).ifEmpty { "Scan" }
        return generateSequence(1) { it + 1 }.map { File(folder(context), if (it == 1) "$clean.pdf" else "$clean ($it).pdf") }.first { it == except || !it.exists() }
    }

    fun add(context: Context, name: String, write: (java.io.OutputStream) -> Unit): File? {
        val part = File(folder(context), "unfinished.part")
        val isWhole = runCatching { part.outputStream().buffered().use(write) }.isSuccess
        val file = freeName(context, name)
        return file.takeIf { isWhole && part.renameTo(it) } ?: null.also { part.delete() }
    }

    fun rename(context: Context, file: File, name: String): File {
        val goal = freeName(context, name, except = file)
        return if (goal == file || file.renameTo(goal)) goal else file
    }
}
