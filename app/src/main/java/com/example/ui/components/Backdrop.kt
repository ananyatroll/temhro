package com.example.ui.components

import kotlin.concurrent.thread
import android.content.res.Resources
import android.graphics.Bitmap
import android.graphics.BitmapShader
import android.graphics.LinearGradient
import android.graphics.Shader
import android.graphics.Canvas
import android.graphics.Paint
import android.graphics.Path
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.statusBars
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.FilterQuality
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.clipRect
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.layout.positionInWindow
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.IntSize
import com.example.ui.theme.EmeraldPrimary
import com.example.ui.theme.GoldAccent
import com.example.ui.theme.IndigoActive
import com.example.ui.theme.PageBgLight
import com.example.ui.theme.ReaderBgDark
import com.example.ui.theme.isDarkSurface
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.roundToInt
import kotlin.math.sin

/** What lies behind the glass, drawn once: [sharp] for the page, [soft] for what is seen through frosted glass. */
private class Backdrop(val width: Int, val height: Int, val sharp: ImageBitmap, val soft: ImageBitmap)

private val backdrops = arrayOfNulls<Backdrop>(2)

/** Paints both themes beside the start of the app, so that no page has to wait for it. */
fun prepareBackdrops(resources: Resources, isDark: Boolean) = thread(name = "backdrop") {
    val screen = resources.configuration
    val density = resources.displayMetrics.density
    for (dark in listOf(isDark, !isDark)) backdrop((screen.screenWidthDp * density).roundToInt().coerceAtLeast(1), (screen.screenHeightDp * density).roundToInt().coerceAtLeast(1), dark)
}

private fun backdrop(width: Int, height: Int, isDark: Boolean): Backdrop = synchronized(backdrops) {
    val slot = if (isDark) 1 else 0
    backdrops[slot]?.let { if (it.width == width && it.height == height) return@synchronized it }
    val scale = (720f / width).coerceAtMost(1f) // sharp enough for soft shapes, and small in memory
    val sharp = paint((width * scale).roundToInt(), (height * scale).roundToInt(), isDark)
    val soft = blurred(Bitmap.createScaledBitmap(sharp, SOFT_WIDTH, (SOFT_WIDTH * height / width).coerceAtLeast(1), true))
    Backdrop(width, height, sharp.asImageBitmap(), soft.asImageBitmap()).also { backdrops[slot] = it }
}

private const val SOFT_WIDTH = 72

/** A liquid hill: where it lies, how big it is, and how its edge bends. */
private class Hill(val x: Float, val y: Float, val radius: Float, val bend: Float, val color: Color, val light: Float, val dark: Float)

private val hills = listOf(
    Hill(0.98f, 0.11f, 0.42f, 0.4f, EmeraldPrimary, 0.17f, 0.17f),
    Hill(-0.02f, 0.52f, 0.40f, 2.1f, IndigoActive, 0.12f, 0.26f),
    Hill(0.94f, 0.92f, 0.38f, 4.4f, GoldAccent, 0.15f, 0.09f)
)

/** Flat liquid shapes with lines around them, like the hills on a map. No gradients. */
private fun paint(width: Int, height: Int, isDark: Boolean): Bitmap {
    val bitmap = Bitmap.createBitmap(width.coerceAtLeast(1), height.coerceAtLeast(1), Bitmap.Config.ARGB_8888)
    val canvas = Canvas(bitmap)
    canvas.drawColor((if (isDark) ReaderBgDark else PageBgLight).toArgb())
    val paint = Paint(Paint.ANTI_ALIAS_FLAG)
    for (hill in hills) {
        val strength = if (isDark) hill.dark else hill.light
        paint.style = Paint.Style.FILL
        paint.color = hill.color.copy(alpha = strength).toArgb()
        canvas.drawPath(level(hill, 1f, 0f, width, height), paint)
        canvas.drawPath(level(hill, 0.62f, 0.5f, width, height), paint)
        paint.style = Paint.Style.STROKE
        paint.strokeWidth = width / 400f
        for (i in 1..6) {
            paint.color = hill.color.copy(alpha = strength * (1.5f - i * 0.2f)).toArgb()
            canvas.drawPath(level(hill, 1f + i * 0.17f, -i * 0.16f, width, height), paint)
        }
    }
    return bitmap
}

/** A pane of glass with water in it, for a widget on the home screen of the phone. The water is as high as [share], and [isWarm] water belongs to the streak. */
fun widgetBackdrop(width: Int, height: Int, isDark: Boolean, corner: Float, share: Float = 0f, isWarm: Boolean = false): Bitmap {
    val scale = (600f / maxOf(width, height)).coerceAtMost(1f) // the phone limits how much a widget may hold
    val picture = paint((width * scale).roundToInt(), (height * scale).roundToInt(), isDark)
    val wide = picture.width.toFloat()
    val high = picture.height.toFloat()
    val unit = minOf(wide, high)
    val canvas = Canvas(picture)
    val paint = Paint(Paint.ANTI_ALIAS_FLAG)
    // The words stand on it in the ink of the page, so the water stays light in the light and deep in the dark
    canvas.drawColor(if (isDark) 0x260B1120 else 0x59FFFFFF)
    if (share > 0f) {
        val deep = when { isWarm -> if (isDark) 0xFF4A2C0A else 0xFFFBD38D; else -> if (isDark) 0xFF0B4A3C else 0xFF9ADFC4 }.toInt()
        val shallow = when { isWarm -> if (isDark) 0xFF5C380F else 0xFFFDE5B8; else -> if (isDark) 0xFF0F5747 else 0xFFC3EEDD }.toInt()
        val line = high * (1f - share.coerceIn(0f, 1f) * 0.88f)
        fun water(shift: Float, up: Float) = Path().apply {
            moveTo(0f, high)
            for (i in 0..60) { val x = i / 60f; lineTo(wide * x, line - up + unit * 0.03f * (sin(x * 7f + shift) + 0.4f * sin(x * 13f - shift))) }
            lineTo(wide, high)
            close()
        }
        paint.color = deep
        paint.alpha = 110
        canvas.drawPath(water(3.4f, unit * 0.02f), paint)
        paint.alpha = 255
        paint.shader = LinearGradient(0f, line, 0f, high, shallow, deep, Shader.TileMode.CLAMP)
        val front = water(0.6f, 0f)
        canvas.drawPath(front, paint)
        paint.shader = null
        paint.style = Paint.Style.STROKE
        paint.strokeWidth = unit / 110f
        paint.color = if (isDark) 0x66FFFFFF else 0xD9FFFFFF.toInt()
        canvas.drawPath(front, paint)
        paint.style = Paint.Style.FILL
        for ((x, y, r) in listOf(Triple(0.12f, 0.35f, 0.022f), Triple(0.2f, 0.75f, 0.034f), Triple(0.83f, 0.3f, 0.03f), Triple(0.91f, 0.62f, 0.018f), Triple(0.7f, 0.86f, 0.024f))) {
            paint.color = if (isDark) 0x24FFFFFF else 0x8CFFFFFF.toInt()
            canvas.drawCircle(wide * x, line + (high - line) * y, unit * r, paint)
        }
    }
    paint.color = 0xFF000000.toInt() // what was drawn before must not make the glass thin
    paint.shader = LinearGradient(0f, 0f, 0f, high * 0.4f, if (isDark) 0x1FFFFFFF else 0x73FFFFFF, 0x00FFFFFF, Shader.TileMode.CLAMP)
    canvas.drawRect(0f, 0f, wide, high * 0.4f, paint)

    val round = Bitmap.createBitmap(picture.width, picture.height, Bitmap.Config.ARGB_8888)
    val edge = Canvas(round)
    paint.shader = BitmapShader(picture, Shader.TileMode.CLAMP, Shader.TileMode.CLAMP)
    edge.drawRoundRect(0f, 0f, wide, high, corner * scale, corner * scale, paint)
    // The light along the edge of glass
    val rim = unit / 70f
    val bright = if (isDark) 0x8CFFFFFF.toInt() else 0xFFFFFFFF.toInt()
    val faint = if (isDark) 0x1AFFFFFF else 0x5994A3B8
    paint.style = Paint.Style.STROKE
    paint.strokeWidth = rim
    paint.shader = LinearGradient(0f, 0f, wide, high, intArrayOf(bright, faint, faint, bright), floatArrayOf(0f, 0.3f, 0.7f, 1f), Shader.TileMode.CLAMP)
    edge.drawRoundRect(rim / 2, rim / 2, wide - rim / 2, high - rim / 2, corner * scale - rim / 2, corner * scale - rim / 2, paint)
    return round
}

private fun level(hill: Hill, size: Float, turn: Float, width: Int, height: Int) = Path().apply {
    val steps = 120
    for (i in 0 until steps) {
        val angle = i * 2f * PI.toFloat() / steps
        val radius = hill.radius * size * width * (1f + 0.17f * sin(2 * angle + hill.bend + turn) + 0.10f * sin(3 * angle - hill.bend * 1.7f + turn) + 0.04f * sin(5 * angle + hill.bend))
        val x = hill.x * width + radius * cos(angle)
        val y = hill.y * height + radius * sin(angle)
        if (i == 0) moveTo(x, y) else lineTo(x, y)
    }
    close()
}

/** Works on every phone, unlike the blur of the system, and is done once. */
private fun blurred(bitmap: Bitmap): Bitmap {
    val width = bitmap.width
    val height = bitmap.height
    var from = IntArray(width * height).also { bitmap.getPixels(it, 0, width, 0, 0, width, height) }
    var to = IntArray(width * height)
    repeat(2) {
        for (isAcross in listOf(true, false)) {
            for (y in 0 until height) for (x in 0 until width) {
                var red = 0; var green = 0; var blue = 0
                for (d in -BLUR..BLUR) {
                    val pixel = if (isAcross) from[y * width + (x + d).coerceIn(0, width - 1)] else from[(y + d).coerceIn(0, height - 1) * width + x]
                    red += pixel shr 16 and 255; green += pixel shr 8 and 255; blue += pixel and 255
                }
                val count = BLUR * 2 + 1
                to[y * width + x] = (255 shl 24) or (red / count shl 16) or (green / count shl 8) or (blue / count)
            }
            from = to.also { to = from }
        }
    }
    return Bitmap.createBitmap(from, width, height, Bitmap.Config.ARGB_8888)
}

private const val BLUR = 3

@Composable
private fun rememberBackdrop(isDark: Boolean): Backdrop {
    val screen = LocalConfiguration.current
    val density = LocalDensity.current.density
    val width = (screen.screenWidthDp * density).roundToInt().coerceAtLeast(1)
    val height = (screen.screenHeightDp * density).roundToInt().coerceAtLeast(1)
    return remember(width, height, isDark) { backdrop(width, height, isDark) }
}

private fun DrawScope.lay(image: ImageBitmap, at: Offset, width: Float, height: Float, alpha: Float) = drawImage(
    image, dstOffset = IntOffset(at.x.roundToInt(), at.y.roundToInt()), dstSize = IntSize(width.roundToInt(), height.roundToInt()), alpha = alpha, filterQuality = FilterQuality.Low
)

/** The page behind the glass. It stands still while the glass scrolls over it. [isCalm] is for pages with much to read. */
@Composable
fun Modifier.behindGlass(isDark: Boolean = isDarkSurface, strength: Float = 1f, isCalm: Boolean = false): Modifier {
    val backdrop = rememberBackdrop(isDark)
    // Up behind the clock too, so the page has no seam there
    val top = WindowInsets.statusBars.getTop(LocalDensity.current).toFloat()
    return drawBehind {
        lay(if (isCalm) backdrop.soft else backdrop.sharp, Offset(0f, -top), size.width, maxOf(size.height + top, backdrop.height.toFloat() * size.width / backdrop.width), strength)
    }
}

/** What frosted glass lets through: the soft picture of just the place it lies on. Only for what does not scroll, because it is drawn again whenever it moves. */
@Composable
fun Modifier.frosted(isDark: Boolean = isDarkSurface, strength: Float = 1f): Modifier {
    val backdrop = rememberBackdrop(isDark)
    val view = LocalView.current
    var place by remember { mutableStateOf(Offset.Zero) }
    return onGloballyPositioned { place = it.positionInWindow() }.drawBehind {
        // The size Android gives leaves out its own bars, and glass can lie down there too
        clipRect { lay(backdrop.soft, -place, backdrop.width.toFloat(), maxOf(backdrop.height, view.rootView.height).toFloat(), strength) }
    }
}
