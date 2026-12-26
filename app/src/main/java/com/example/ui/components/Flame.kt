package com.example.ui.components

import androidx.compose.ui.graphics.graphicsLayer
import kotlinx.coroutines.delay
import androidx.compose.foundation.Canvas
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.animation.core.withInfiniteAnimationFrameMillis
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.MotionDurationScale
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.DrawScope
import kotlinx.coroutines.currentCoroutineContext
import kotlin.math.PI
import kotlin.math.pow
import kotlin.math.sin
import kotlin.math.sqrt

/** True while another page lies on top, so nothing moves where nobody can see it. */
val LocalIsCovered = compositionLocalOf { false }

private class Tongue(val x: Float, val width: Float, val height: Float, val phase: Float, val colors: List<Color>)

// From the back to the front: red outside, almost white where it is hottest
private val tongues = listOf(
    Tongue(0.27f, 0.42f, 0.62f, 1.7f, listOf(Color(0xFFF97316), Color(0xFFDC2626))),
    Tongue(0.74f, 0.40f, 0.70f, 4.1f, listOf(Color(0xFFF97316), Color(0xFFDC2626))),
    Tongue(0.50f, 0.80f, 0.98f, 0f, listOf(Color(0xFFF97316), Color(0xFFEA580C), Color(0xFFDC2626))),
    Tongue(0.50f, 0.58f, 0.70f, 0.8f, listOf(Color(0xFFFBBF24), Color(0xFFF97316))),
    Tongue(0.50f, 0.36f, 0.44f, 2.3f, listOf(Color(0xFFFEF9C3), Color(0xFFFBBF24)))
)

/**
 * A fire that burns: every tongue bends more towards its tip, and the bend runs upwards as in a real flame.
 * [hasSparks] is for the big one. With animations switched off on the phone it stands still.
 */
@Composable
fun LiveFlame(modifier: Modifier, hasSparks: Boolean = false) {
    var seconds by remember { mutableFloatStateOf(0.4f) }
    val isCovered = LocalIsCovered.current
    LaunchedEffect(isCovered) {
        if (isCovered || currentCoroutineContext()[MotionDurationScale]?.scaleFactor == 0f) return@LaunchedEffect
        var last = -1L
        while (true) {
            // 25 pictures a second are enough for a fire. Between them the phone may rest, so nothing asks for a frame then
            delay(32)
            withInfiniteAnimationFrameMillis { now ->
                if (last >= 0) seconds = (seconds + (now - last).coerceAtMost(100) / 1000f) % 3600f
                last = now
            }
        }
    }
    val path = remember { Path() }
    // In a layer of its own, so that only the fire is drawn again and not what stands beside it
    Canvas(modifier.graphicsLayer()) {
        val time = seconds
        if (hasSparks) drawCircle(Brush.radialGradient(listOf(Color(0xFFF97316).copy(alpha = 0.26f + 0.05f * sin(time * 7f)), Color.Transparent), Offset(size.width / 2, size.height * 0.6f), size.height * 0.7f), size.height * 0.7f, Offset(size.width / 2, size.height * 0.6f))
        tongues.forEach { burn(it, time, path, if (hasSparks) 26 else 14) }
        if (hasSparks) repeat(6) { spark(it, time) }
    }
}

private fun DrawScope.burn(tongue: Tongue, time: Float, path: Path, steps: Int) {
    val t = time + tongue.phase
    val height = size.height * tongue.height * (0.93f + 0.045f * sin(t * 6.3f) + 0.025f * sin(t * 11.7f))
    val half = size.width * tongue.width / 2
    fun middle(v: Float) = size.width * tongue.x + size.width * 0.085f * v.pow(1.4f) * (sin(t * 5.2f - v * 3.6f) + 0.5f * sin(t * 8.9f - v * 6.5f))
    fun side(v: Float, shift: Float) = half * 2.6f * sqrt(v) * (1f - v) * (1f + 0.16f * v * sin(t * 9.4f - v * 8f + shift))
    path.reset()
    path.moveTo(middle(0f), size.height)
    for (i in 1..steps) { val v = step(i, steps); path.lineTo(middle(v) + side(v, 0f), size.height - height * v) }
    for (i in steps - 1 downTo 1) { val v = step(i, steps); path.lineTo(middle(v) - side(v, 2f), size.height - height * v) }
    path.close()
    drawPath(path, Brush.verticalGradient(tongue.colors.asReversed(), startY = size.height - height, endY = size.height))
}

/** More points near the ground, where the flame is round. */
private fun step(i: Int, steps: Int) = (i / steps.toFloat()).let { it * it }

private fun DrawScope.spark(index: Int, time: Float) {
    val life = (time * (0.42f + index * 0.05f) + index * 0.37f) % 1f
    val x = size.width * (0.5f + 0.22f * sin(index * 2.4f) + 0.06f * sin(time * 3f + index))
    drawCircle(
        Color(0xFFFBBF24).copy(alpha = sin(life * PI.toFloat()) * 0.9f), size.width * 0.014f * (1.4f - life),
        Offset(x, size.height * (0.5f - 0.62f * life))
    )
}
