package com.example.ui.components

import androidx.compose.ui.layout.positionInWindow
import androidx.compose.ui.layout.positionOnScreen
import android.os.SystemClock
import androidx.compose.animation.AnimatedVisibilityScope
import androidx.compose.animation.EnterExitState
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearOutSlowInEasing
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Stable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.geometry.RoundRect
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.ClipOp
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.clipPath
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.LayoutCoordinates
import androidx.compose.ui.layout.boundsInWindow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.util.lerp
import com.example.ui.theme.isDarkSurface
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.launch

/** A popup is a window of its own, and on some phones it starts below the status bar. Only on the screen do both count from the same corner. */
internal fun LayoutCoordinates.boundsOnScreen(): Rect = boundsInWindow().translate(positionOnScreen() - positionInWindow())

/** Where the last pressed button is on the screen, so that what it opens can pour out of it. */
object TappedCard {
    private var at = 0L
    var bounds: Rect? = null
        set(value) { field = value; at = SystemClock.uptimeMillis() }

    fun press(place: LayoutCoordinates?) { if (place != null && place.isAttached) bounds = place.boundsOnScreen() }

    /** Nothing when it was long ago: then what opens now was not opened by that button. */
    fun recent(): Rect? = bounds?.takeIf { SystemClock.uptimeMillis() - at < 1_500 && it.width > 0f && it.height > 0f }
}

/** Closes the popup around it: it runs back into its button first, and then the given thing happens. Outside a popup it happens at once. */
val LocalClose = staticCompositionLocalOf<(() -> Unit) -> Unit> { { it() } }

@Composable
fun closing(then: () -> Unit): () -> Unit { val close = LocalClose.current; return { close(then) } }

/** Water on its way from one place to another: its front arrives first, its end is pulled after it, and then it wobbles. */
@Stable
class Pouring {
    private val front = Animatable(0f)
    private val end = Animatable(0f)
    private val calm = Animatable(0f)

    /** What lies on the water can be read when there is room for it. */
    val words: Float get() = ((end.value - 0.35f) / 0.5f).coerceIn(0f, 1f)

    suspend fun open() = coroutineScope {
        launch { front.animateTo(1f, spring(0.66f, 420f)) }
        launch { end.animateTo(1f, spring(0.7f, 210f)) }
        launch { calm.snapTo(0f); calm.animateTo(1f, tween(1_000, easing = LinearOutSlowInEasing)) }
    }

    suspend fun close() = coroutineScope {
        launch { calm.snapTo(0.35f) }
        launch { end.animateTo(0f, tween(200, easing = FastOutSlowInEasing)) }
        launch { front.animateTo(0f, tween(260, easing = FastOutSlowInEasing)) }
    }

    fun path(from: Rect, to: Rect, corner: Float, wave: Float): Path {
        if (front.value == 1f && end.value == 1f && calm.value == 1f) return Path().apply { addRoundRect(RoundRect(to, CornerRadius(corner))) }
        val left = 1f - calm.value
        return pourPath(from, to, front.value, end.value, corner, wave * left * left, calm.value * 14f)
    }
}

/** The edge of water that flows from one place to another. [front] and [end] say how far its two sides have come; both are 1 when it is there. */
internal fun pourPath(from: Rect, to: Rect, front: Float, end: Float, corner: Float, wave: Float, phase: Float): Path {
    val goesUp = to.center.y < from.center.y
    val top = lerp(from.top, to.top, if (goesUp) front else end)
    val bottom = lerp(from.bottom, to.bottom, if (goesUp) end else front)
    val middle = (front + end) / 2
    val width = lerp(from.width, to.width, middle).coerceAtLeast(1f)
    val height = (bottom - top).coerceAtLeast(1f)
    val radius = minOf(lerp(minOf(from.width, from.height) / 2, corner, middle.coerceIn(0f, 1f)), width / 2, height / 2).coerceAtLeast(0f)
    val flatX = width / 2 - radius
    val flatY = height / 2 - radius
    val bend = radius * PI.toFloat() / 2
    val length = (4 * bend + 4 * flatX + 4 * flatY).coerceAtLeast(1f)
    val points = 240
    val roll = wave.coerceIn(-radius * 0.09f, radius * 0.09f) // a small drop has small waves
    val path = Path()
    for (i in 0 until points) {
        var left = length * i / points
        var side = 0
        var straight = flatY
        while (side < 3 && left > 2 * straight + bend) { left -= 2 * straight + bend; side++; straight = if (side % 2 == 0) flatY else flatX }
        val along = minOf(left, 2 * straight)
        val angle = PI.toFloat() / 2 * (side + if (bend > 0f) ((left - along) / bend).coerceAtMost(1f) else 0f)
        val step = along - straight
        val base = when (side) { 0 -> Offset(flatX, step); 1 -> Offset(-step, flatY); 2 -> Offset(-flatX, -step); else -> Offset(step, -flatY) }
        val nx = cos(angle)
        val ny = sin(angle)
        val u = (base.x + nx * radius) / width + 0.5f
        val v = (base.y + ny * radius) / height + 0.5f
        // Where the front is, it is already as wide as it will be; at the end it is still as narrow as the button
        val ahead = if (goesUp) 1f - v else v
        val come = lerp(end, front, ahead * ahead * (3f - 2f * ahead))
        val turn = 2 * PI.toFloat() * i / points
        val out = roll * (sin(4 * turn + phase) + 0.5f * sin(7 * turn - 1.3f * phase))
        val x = lerp(lerp(from.left, to.left, come), lerp(from.right, to.right, come), u) + nx * out
        val y = top + v * height + ny * out
        if (i == 0) path.moveTo(x, y) else path.lineTo(x, y)
    }
    path.close()
    return path
}

/** The light along the edge of glass. */
internal fun DrawScope.glassRim(path: Path, strength: Float, isDark: Boolean) {
    val bright = Color.White.copy(alpha = (if (isDark) 0.55f else 1f) * strength)
    val faint = if (isDark) Color.White.copy(alpha = 0.10f * strength) else Color(0xFF94A3B8).copy(alpha = 0.35f * strength)
    drawPath(path, Brush.linearGradient(0f to bright, 0.3f to faint, 0.7f to faint, 1f to bright, start = Offset.Zero, end = Offset(size.width, size.height)), style = Stroke(1.5f.dp.toPx()))
}

/** Colour in water, like a brush leaves it: thin in the middle, uneven, and darker where it dries at the edge. */
internal fun DrawScope.watercolour(path: Path, color: Color, strength: Float = 1f) {
    drawPath(path, color.copy(alpha = 0.20f * strength))
    clipPath(path) {
        val wide = size.maxDimension
        for ((x, y, r) in listOf(Triple(0.08f, 0.9f, 0.42f), Triple(0.62f, 0.05f, 0.36f), Triple(0.97f, 0.8f, 0.34f))) {
            val at = Offset(size.width * x, size.height * y)
            drawCircle(Brush.radialGradient(0f to color.copy(alpha = 0.24f * strength), 0.7f to color.copy(alpha = 0.10f * strength), 1f to Color.Transparent, center = at, radius = wide * r), wide * r, at)
        }
        drawPath(path, color.copy(alpha = 0.16f * strength), style = Stroke(12.dp.toPx()))
        drawPath(path, color.copy(alpha = 0.22f * strength), style = Stroke(5.dp.toPx()))
    }
}

/** A message that comes together out of one drop and runs together again. It takes the place of a background with round corners. */
@Composable
fun AnimatedVisibilityScope.poured(color: Color, corner: Dp, wash: Color = Color.Unspecified): Modifier {
    val isDark = isDarkSurface
    val come by transition.animateFloat({ if (targetState == EnterExitState.Visible) spring(0.56f, 260f) else tween(200) }, label = "poured") { if (it == EnterExitState.Visible) 1f else 0f }
    return Modifier.drawWithContent {
        val all = Rect(Offset.Zero, size)
        val drop = Rect(all.center, minOf(size.width, size.height) * 0.3f)
        val path = if (come == 1f) Path().apply { addRoundRect(RoundRect(all, CornerRadius(minOf(corner.toPx(), size.minDimension / 2)))) }
            else pourPath(drop, all, come, come, minOf(corner.toPx(), size.minDimension / 2), 5.dp.toPx() * (1f - come).coerceIn(-1f, 1f), come * 9f)
        drawPath(path, color)
        if (wash != Color.Unspecified) watercolour(path, wash)
        clipPath(path) { this@drawWithContent.drawContent() }
        glassRim(path, 1f, isDark)
    }.graphicsLayer { alpha = ((come - 0.4f) / 0.5f).coerceIn(0f, 1f) }
}

/** What a tide has covered that comes in from one side. Its edge rolls, and its middle runs ahead. */
internal fun tidePath(size: Size, progress: Float, fromRight: Boolean, height: Float): Path {
    val swell = sin(PI.toFloat() * progress.coerceIn(0f, 1f))
    val far = size.width + 2 * height
    val path = Path()
    val steps = 48
    fun x(i: Int): Float {
        val y = i / steps.toFloat()
        val ahead = progress * far - height + swell * height * (sin(PI.toFloat() * y) * 1.4f + 0.5f * sin(3 * PI.toFloat() * y + progress * 7f))
        return if (fromRight) size.width - ahead else ahead
    }
    val edge = if (fromRight) size.width + height else -height
    path.moveTo(edge, 0f)
    for (i in 0..steps) path.lineTo(x(i), size.height * i / steps)
    path.lineTo(edge, size.height)
    path.close()
    return path
}

/** One page of two that change places: the new one comes in with the tide, and the old one is only seen where the tide is not yet. */
fun Modifier.tide(progress: () -> Float, fromRight: () -> Boolean, isNew: Boolean): Modifier = drawWithContent {
    val come = progress()
    if (come >= 1f) { if (isNew) drawContent(); return@drawWithContent }
    if (come <= 0f) { if (!isNew) drawContent(); return@drawWithContent }
    val covered = tidePath(size, come, fromRight(), 28.dp.toPx())
    clipPath(covered, if (isNew) ClipOp.Intersect else ClipOp.Difference) { this@drawWithContent.drawContent() }
    if (isNew) foam(covered, 1f - come)
}

/** The bright line where the water ends. */
internal fun DrawScope.foam(path: Path, strength: Float) {
    drawPath(path, Color(0xFF10B981).copy(alpha = 0.14f * strength), style = Stroke(16.dp.toPx()))
    drawPath(path, Color.White.copy(alpha = 0.55f * strength), style = Stroke(2.dp.toPx()))
}

/** What unrolls from the top down ends in a wave while it moves. */
internal fun Modifier.wavyEnd(progress: () -> Float): Modifier = drawWithContent {
    val come = progress()
    if (come >= 1f) { drawContent(); return@drawWithContent }
    val height = 10.dp.toPx()
    val path = Path().apply {
        moveTo(-size.width, -height)
        val steps = 40
        for (i in 0..steps) {
            val x = i / steps.toFloat()
            lineTo(size.width * x, come * (size.height + height) + height * (1f - come) * sin(x * 3 * PI.toFloat() + come * 8f))
        }
        lineTo(size.width * 2, -height)
        close()
    }
    clipPath(path) { this@drawWithContent.drawContent() }
}
