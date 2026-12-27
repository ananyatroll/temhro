package com.example.ui.tools.scan

import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Matrix
import android.graphics.Paint
import androidx.exifinterface.media.ExifInterface
import java.io.File
import kotlin.math.hypot
import kotlin.math.roundToInt

/** How a page looks after scanning. */
enum class Look { Photo, Clean, Grey, Ink }

/** The size of every bank card, student card and national ID, in millimetres. */
const val CARD_WIDTH = 85.6f
const val CARD_HEIGHT = 54f
private const val A4_SHAPE = 297f / 210f
private const val LONG_SIDE = 2400

/** The photo as it was held, at most [longSide] long, or null when it is no picture. */
fun loadPhoto(file: File, longSide: Int): Bitmap? {
    val size = BitmapFactory.Options().apply { inJustDecodeBounds = true }
    BitmapFactory.decodeFile(file.path, size)
    if (size.outWidth <= 0 || size.outHeight <= 0) return null
    var sample = 1
    while (maxOf(size.outWidth, size.outHeight) / (sample * 2) >= longSide) sample *= 2
    val rough = BitmapFactory.decodeFile(file.path, BitmapFactory.Options().apply { inSampleSize = sample }) ?: return null
    val turned = runCatching { ExifInterface(file).rotationDegrees }.getOrDefault(0)
    val scale = minOf(1f, longSide.toFloat() / maxOf(rough.width, rough.height))
    if (turned == 0 && scale == 1f) return rough
    val change = Matrix().apply { postScale(scale, scale); postRotate(turned.toFloat()) }
    return Bitmap.createBitmap(rough, 0, 0, rough.width, rough.height, change, true).also { if (it !== rough) rough.recycle() }
}

/** The paper in a photo that is already loaded. */
fun findPaper(photo: Bitmap, isCard: Boolean): Corners? {
    val scale = 320f / maxOf(photo.width, photo.height)
    val small = Bitmap.createScaledBitmap(photo, (photo.width * scale).roundToInt().coerceAtLeast(8), (photo.height * scale).roundToInt().coerceAtLeast(8), true)
    val pixels = IntArray(small.width * small.height)
    small.getPixels(pixels, 0, small.width, 0, 0, small.width, small.height)
    return findPaper(ByteArray(pixels.size) { lightOf(pixels[it]).toByte() }, small.width, small.height, isCard)
}

private fun lightOf(color: Int) = (Color.red(color) * 77 + Color.green(color) * 150 + Color.blue(color) * 29) shr 8

/** Cuts the sheet out and pulls it straight, as if the phone had been held exactly above it. */
fun straighten(photo: Bitmap, corners: Corners, isCard: Boolean): Bitmap {
    val spots = corners.spots.map { it.x * photo.width to it.y * photo.height }
    fun side(a: Int, b: Int) = hypot(spots[a].first - spots[b].first, spots[a].second - spots[b].second)
    var width = maxOf(side(0, 1), side(3, 2))
    var height = maxOf(side(1, 2), side(0, 3))
    val shape = if (isCard) CARD_WIDTH / CARD_HEIGHT else A4_SHAPE
    // Seen from an angle a sheet looks a little too short or too narrow
    val isTall = height > width
    val seen = if (isTall) height / width else width / height
    if (isCard || seen in shape * 0.88f..shape * 1.12f) if (isTall) height = width * shape else width = height * shape
    val scale = minOf(1f, LONG_SIDE / maxOf(width, height))
    val out = Bitmap.createBitmap((width * scale).roundToInt().coerceAtLeast(16), (height * scale).roundToInt().coerceAtLeast(16), Bitmap.Config.ARGB_8888)
    val from = FloatArray(8) { if (it % 2 == 0) spots[it / 2].first else spots[it / 2].second }
    val to = floatArrayOf(0f, 0f, out.width.toFloat(), 0f, out.width.toFloat(), out.height.toFloat(), 0f, out.height.toFloat())
    Canvas(out).apply {
        drawColor(Color.WHITE)
        drawBitmap(photo, Matrix().apply { setPolyToPoly(from, 0, to, 0, 4) }, Paint(Paint.FILTER_BITMAP_FLAG or Paint.ANTI_ALIAS_FLAG))
    }
    return out
}

fun turned(picture: Bitmap, quarters: Int): Bitmap =
    if (quarters % 4 == 0) picture else Bitmap.createBitmap(picture, 0, 0, picture.width, picture.height, Matrix().apply { postRotate(90f * quarters) }, true)

/** Changes [picture] itself. Shadows go away because each spot is compared with the paper around it. */
fun dress(picture: Bitmap, look: Look) {
    if (look == Look.Photo) return
    val width = picture.width
    val height = picture.height
    val cell = (maxOf(width, height) / 100).coerceAtLeast(8) // the same share of a small preview and of the finished page
    val columns = (width + cell - 1) / cell
    val rows = (height + cell - 1) / cell
    val line = IntArray(width)
    val paper = Array(3) { FloatArray(columns * rows) }

    // The colour of the bare paper in each small square: brighter than nine tenths of it
    val counts = Array(columns) { Array(3) { IntArray(64) } }
    for (row in 0 until rows) {
        counts.forEach { all -> all.forEach { it.fill(0) } }
        val lines = minOf(cell, height - row * cell)
        for (y in row * cell until row * cell + lines) {
            picture.getPixels(line, 0, width, 0, y, width, 1)
            for (x in 0 until width) {
                val square = counts[x / cell]
                square[0][Color.red(line[x]) shr 2]++
                square[1][Color.green(line[x]) shr 2]++
                square[2][Color.blue(line[x]) shr 2]++
            }
        }
        for (column in 0 until columns) {
            val total = lines * minOf(cell, width - column * cell)
            for (part in 0..2) {
                var left = total / 10
                var level = 63
                while (level > 0 && left >= counts[column][part][level]) left -= counts[column][part][level--]
                paper[part][row * columns + column] = level * 4f + 3f
            }
        }
    }
    val light = paper.map { smooth(spread(it, columns, rows), columns, rows) }

    for (y in 0 until height) {
        picture.getPixels(line, 0, width, 0, y, width, 1)
        val downAt = ((y - cell / 2f) / cell).coerceIn(0f, rows - 1f)
        val top = downAt.toInt()
        val bottom = minOf(top + 1, rows - 1)
        val down = downAt - top
        for (x in 0 until width) {
            val acrossAt = ((x - cell / 2f) / cell).coerceIn(0f, columns - 1f)
            val start = acrossAt.toInt()
            val end = minOf(start + 1, columns - 1)
            val across = acrossAt - start
            fun level(part: Int, value: Int): Float {
                val plane = light[part]
                val above = plane[top * columns + start] * (1 - across) + plane[top * columns + end] * across
                val below = plane[bottom * columns + start] * (1 - across) + plane[bottom * columns + end] * across
                return value / (above * (1 - down) + below * down)
            }
            val red = level(0, Color.red(line[x]))
            val green = level(1, Color.green(line[x]))
            val blue = level(2, Color.blue(line[x]))
            line[x] = if (look == Look.Clean) Color.rgb(shade(red, 0.12f, 0.93f), shade(green, 0.12f, 0.93f), shade(blue, 0.12f, 0.93f))
            else {
                val grey = red * 0.3f + green * 0.59f + blue * 0.11f
                val level = if (look == Look.Grey) shade(grey, 0.12f, 0.93f) else shade(grey, 0.55f, 0.8f)
                Color.rgb(level, level, level)
            }
        }
        picture.setPixels(line, 0, width, 0, y, width, 1)
    }
}

/** From [black] to [white] over the whole range. */
private fun shade(level: Float, black: Float, white: Float) = ((level - black) / (white - black) * 255f).roundToInt().coerceIn(0, 255)

/** A square inside a dark photo or a thick line has no paper of its own, so it borrows the light of the squares around it. */
private fun spread(light: FloatArray, columns: Int, rows: Int): FloatArray {
    val out = FloatArray(light.size)
    for (y in 0 until rows) for (x in 0 until columns) {
        var most = 0f
        for (dy in -2..2) for (dx in -2..2) if (y + dy in 0 until rows && x + dx in 0 until columns) most = maxOf(most, light[(y + dy) * columns + x + dx])
        out[y * columns + x] = most
    }
    val usual = out.sorted()[out.size / 2]
    return FloatArray(out.size) { maxOf(out[it], usual * 0.45f, 24f) }
}

private fun smooth(light: FloatArray, columns: Int, rows: Int): FloatArray {
    var now = light
    repeat(2) {
        val next = FloatArray(now.size)
        for (y in 0 until rows) for (x in 0 until columns) {
            var sum = 0f
            var count = 0
            for (dy in -2..2) for (dx in -2..2) if (y + dy in 0 until rows && x + dx in 0 until columns) { sum += now[(y + dy) * columns + x + dx]; count++ }
            next[y * columns + x] = sum / count
        }
        now = next
    }
    return now
}
