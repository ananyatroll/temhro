package com.example.ui.tools

import android.content.Context
import android.content.Intent
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.graphics.Canvas
import android.graphics.ColorMatrix
import android.graphics.ColorMatrixColorFilter
import android.graphics.Matrix
import android.graphics.Paint
import android.media.ExifInterface
import android.net.Uri
import androidx.core.content.FileProvider
import com.google.mlkit.vision.common.InputImage
import com.google.mlkit.vision.text.TextRecognition
import com.google.mlkit.vision.text.latin.TextRecognizerOptions
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.tasks.await
import kotlinx.coroutines.withContext
import java.io.ByteArrayOutputStream
import java.io.File
import java.io.OutputStream
import java.util.Locale
import java.util.UUID

/** One picture of a PDF page. */
class JpegPage(val jpeg: ByteArray, val width: Int, val height: Int)

object PhotoTools {
    // Enough to read small print on A4, small enough for a cheap phone's memory
    private const val LONGEST_SIDE = 1800

    private fun folder(context: Context) = File(context.cacheDir, "photos").apply { mkdirs() }

    fun newPhotoFile(context: Context): File = File(folder(context), "${UUID.randomUUID()}.jpg")

    fun uriFor(context: Context, file: File): Uri = FileProvider.getUriForFile(context, context.packageName + ".provider", file)

    /** Copies a chosen picture into the app, upright and not larger than needed. Null when it is not a readable picture. */
    suspend fun import(context: Context, uri: Uri): File? = withContext(Dispatchers.IO) {
        val file = newPhotoFile(context)
        runCatching {
            context.contentResolver.openInputStream(uri)!!.use { input -> file.outputStream().use(input::copyTo) }
            makeUpright(file)
        }.getOrNull() ?: run { file.delete(); null }
    }

    /** Cameras often save a picture sideways with a note on how to turn it. This turns it for real. */
    suspend fun makeUpright(file: File): File? = withContext(Dispatchers.IO) {
        val degrees = runCatching {
            when (ExifInterface(file.path).getAttributeInt(ExifInterface.TAG_ORIENTATION, ExifInterface.ORIENTATION_NORMAL)) {
                ExifInterface.ORIENTATION_ROTATE_90 -> 90f
                ExifInterface.ORIENTATION_ROTATE_180 -> 180f
                ExifInterface.ORIENTATION_ROTATE_270 -> 270f
                else -> 0f
            }
        }.getOrDefault(0f)
        val picture = load(file) ?: return@withContext null
        val scale = (LONGEST_SIDE.toFloat() / maxOf(picture.width, picture.height)).coerceAtMost(1f)
        val matrix = Matrix().apply { postScale(scale, scale); postRotate(degrees) }
        val upright = Bitmap.createBitmap(picture, 0, 0, picture.width, picture.height, matrix, true)
        file.outputStream().use { upright.compress(Bitmap.CompressFormat.JPEG, 88, it) }
        file
    }

    fun load(file: File, longestSide: Int = LONGEST_SIDE): Bitmap? {
        val bounds = BitmapFactory.Options().apply { inJustDecodeBounds = true }
        BitmapFactory.decodeFile(file.path, bounds)
        if (bounds.outWidth <= 0 || bounds.outHeight <= 0) return null
        var sample = 1
        while (maxOf(bounds.outWidth, bounds.outHeight) / (sample * 2) >= longestSide) sample *= 2
        return BitmapFactory.decodeFile(file.path, BitmapFactory.Options().apply { inSampleSize = sample })
    }

    /** Whiter paper and darker ink. */
    fun clearer(picture: Bitmap): Bitmap {
        val result = Bitmap.createBitmap(picture.width, picture.height, Bitmap.Config.ARGB_8888)
        val contrast = ColorMatrix(
            floatArrayOf(1.7f, 0f, 0f, 0f, -48f, 0f, 1.7f, 0f, 0f, -48f, 0f, 0f, 1.7f, 0f, -48f, 0f, 0f, 0f, 1f, 0f)
        )
        Canvas(result).drawBitmap(picture, 0f, 0f, Paint(Paint.FILTER_BITMAP_FLAG).apply { colorFilter = ColorMatrixColorFilter(contrast) })
        return result
    }

    suspend fun makePdf(photos: List<File>, makeClearer: Boolean, output: OutputStream) = withContext(Dispatchers.IO) {
        val pages = photos.map { file ->
            val picture = checkNotNull(load(file)) { "Photo is gone" }
            val shown = if (makeClearer) clearer(picture) else picture
            val jpeg = ByteArrayOutputStream().also { shown.compress(Bitmap.CompressFormat.JPEG, 82, it) }.toByteArray()
            JpegPage(jpeg, shown.width, shown.height)
        }
        output.use { writePdf(pages, it) }
    }

    /**
     * Writes the pictures as A4 pages. Android's own PdfDocument stores photos uncompressed,
     * which makes files too large to send over mobile data.
     */
    fun writePdf(pages: List<JpegPage>, output: OutputStream) {
        val starts = mutableListOf<Int>()
        var position = 0
        fun write(bytes: ByteArray) { output.write(bytes); position += bytes.size }
        fun write(text: String) = write(text.toByteArray(Charsets.ISO_8859_1))
        fun startObject() { starts += position; write("${starts.size} 0 obj\n") }

        write("%PDF-1.4\n")
        startObject()
        write("<< /Type /Catalog /Pages 2 0 R >>\nendobj\n")
        startObject()
        write("<< /Type /Pages /Count ${pages.size} /Kids [${pages.indices.joinToString(" ") { "${3 + it * 3} 0 R" }}] >>\nendobj\n")
        pages.forEachIndexed { index, page ->
            val number = 3 + index * 3
            val lying = page.width > page.height
            val paperWidth = if (lying) 842.0 else 595.0
            val paperHeight = if (lying) 595.0 else 842.0
            val scale = minOf(paperWidth / page.width, paperHeight / page.height)
            val width = page.width * scale
            val height = page.height * scale
            val drawing = String.format(
                Locale.US, "q %.2f 0 0 %.2f %.2f %.2f cm /Photo Do Q", width, height, (paperWidth - width) / 2, (paperHeight - height) / 2
            )
            startObject()
            write(
                "<< /Type /Page /Parent 2 0 R /MediaBox [0 0 ${paperWidth.toInt()} ${paperHeight.toInt()}] " +
                    "/Resources << /XObject << /Photo ${number + 2} 0 R >> >> /Contents ${number + 1} 0 R >>\nendobj\n"
            )
            startObject()
            write("<< /Length ${drawing.length} >>\nstream\n$drawing\nendstream\nendobj\n")
            startObject()
            write(
                "<< /Type /XObject /Subtype /Image /Width ${page.width} /Height ${page.height} /ColorSpace /DeviceRGB " +
                    "/BitsPerComponent 8 /Filter /DCTDecode /Length ${page.jpeg.size} >>\nstream\n"
            )
            write(page.jpeg)
            write("\nendstream\nendobj\n")
        }
        val table = position
        write("xref\n0 ${starts.size + 1}\n0000000000 65535 f \n")
        starts.forEach { write(String.format(Locale.US, "%010d 00000 n \n", it)) }
        write("trailer\n<< /Size ${starts.size + 1} /Root 1 0 R >>\nstartxref\n$table\n%%EOF\n")
        output.flush()
    }

    /** The printed words in the picture. Latin letters only. Throws when the reader is not on the phone yet. */
    suspend fun readText(file: File): String {
        val picture = withContext(Dispatchers.IO) { checkNotNull(load(file)) }
        val reader = TextRecognition.getClient(TextRecognizerOptions.DEFAULT_OPTIONS)
        return try {
            reader.process(InputImage.fromBitmap(picture, 0)).await().text.trim()
        } finally {
            reader.close()
        }
    }

    fun share(context: Context, file: File, type: String) {
        val send = Intent(Intent.ACTION_SEND).setType(type)
            .putExtra(Intent.EXTRA_STREAM, uriFor(context, file))
            .addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
        context.startActivity(Intent.createChooser(send, null))
    }

    fun shareText(context: Context, text: String) {
        context.startActivity(Intent.createChooser(Intent(Intent.ACTION_SEND).setType("text/plain").putExtra(Intent.EXTRA_TEXT, text), null))
    }
}
