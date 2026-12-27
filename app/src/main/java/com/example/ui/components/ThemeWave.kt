package com.example.ui.components

import kotlin.math.abs
import kotlin.math.exp
import kotlin.math.pow
import com.example.ui.theme.isDarkSurface
import androidx.compose.ui.geometry.Rect
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.animation.core.CubicBezierEasing
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.ClipOp
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.clipPath
import androidx.compose.ui.graphics.layer.drawLayer
import androidx.compose.ui.graphics.rememberGraphicsLayer
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.CompletableDeferred
import kotlinx.coroutines.launch
import kotlinx.coroutines.withTimeoutOrNull
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.hypot
import kotlin.math.sin

/** Runs a change of colours as water: the dark runs down over the page like ink, and the light rises from below like a glass that is filled. Without a [ThemeWave] around it, the change just happens. */
val LocalThemeWave = staticCompositionLocalOf<(() -> Unit) -> Unit> { { change -> change() } }

private enum class WavePhase { Still, TakingPicture, Rolling }

@Composable
fun ThemeWave(content: @Composable () -> Unit) {
    val scope = rememberCoroutineScope()
    val layer = rememberGraphicsLayer()
    var takesPicture by remember { mutableStateOf(false) }
    var before by remember { mutableStateOf<ImageBitmap?>(null) }
    val wave = remember { Animatable(0f) }
    val isDark by rememberUpdatedState(isDarkSurface)
    val pictureDrawn = remember { arrayOfNulls<CompletableDeferred<Unit>>(1) }
    val phase = remember { arrayOf(WavePhase.Still) }

    val run: (() -> Unit) -> Unit = remember {
        { change ->
            if (phase[0] == WavePhase.Rolling) {
                // A second tap during the wave: the new colours come at once
                before = null
                change()
            } else if (phase[0] == WavePhase.Still) {
                phase[0] = WavePhase.TakingPicture
                scope.launch {
                    try {
                        val picture = try {
                            val drawn = CompletableDeferred<Unit>()
                            pictureDrawn[0] = drawn
                            takesPicture = true
                            withTimeoutOrNull(400) {
                                drawn.await()
                                layer.toImageBitmap()
                            }
                        } catch (e: CancellationException) {
                            throw e
                        } catch (e: Exception) {
                            null // the phone cannot take the picture, so there is no wave
                        }
                        takesPicture = false
                        wave.snapTo(0f)
                        before = picture
                        phase[0] = WavePhase.Rolling
                        change()
                        if (picture != null) wave.animateTo(1f, tween(1_150, easing = CubicBezierEasing(0.45f, 0.05f, 0.4f, 1f)))
                    } finally {
                        takesPicture = false
                        before = null
                        phase[0] = WavePhase.Still
                    }
                }
            }
        }
    }

    CompositionLocalProvider(LocalThemeWave provides run) {
        Box(
            Modifier
                .fillMaxSize()
                .drawWithContent {
                    if (takesPicture) {
                        layer.record { this@drawWithContent.drawContent() }
                        drawLayer(layer)
                        pictureDrawn[0]?.complete(Unit)
                    } else drawContent()
                    before?.let { old ->
                        val come = wave.value
                        val water = if (isDark) inkPath(size, come) else fillPath(size, come)
                        clipPath(water, ClipOp.Difference) { drawImage(old) }
                        foam(water, sin(PI.toFloat() * come).coerceAtLeast(0f))
                    }
                }
        ) { content() }
    }
}

/** Ink that runs down a pane from the top. It hangs in long drops, some of them fall ahead, and at 1 it has covered everything. */
internal fun inkPath(size: Size, progress: Float): Path {
    val hang = sin(PI.toFloat() * progress.coerceIn(0f, 1f))
    val long = size.height * 0.30f * hang
    val line = progress * (size.height * 1.08f) - size.height * 0.04f
    fun edge(x: Float): Float {
        var y = line + size.height * 0.012f * hang * sin(x * 9f + progress * 6f)
        for ((at, wide, reach) in drips) { val d = (x - at) / wide; y += long * reach * exp(-abs(d).pow(2.4f)) }
        return y
    }
    return Path().apply {
        moveTo(0f, -1f)
        for (i in 0..150) lineTo(size.width * i / 150f, edge(i / 150f))
        lineTo(size.width, -1f)
        close()
        for ((n, drip) in drips.withIndex()) if (n % 2 == 0) {
            val r = size.width * drip.second * 0.42f * hang
            val y = edge(drip.first) + long * (0.12f + 0.55f * progress) * (0.6f + drip.third)
            addOval(Rect(size.width * drip.first - r, y - r * 1.35f, size.width * drip.first + r, y + r))
        }
    }
}

/** Where a drip hangs, how wide it is and how far it runs, all as shares. */
private val drips = listOf(Triple(0.08f, 0.05f, 0.55f), Triple(0.24f, 0.07f, 0.25f), Triple(0.39f, 0.055f, 0.95f), Triple(0.56f, 0.075f, 0.4f), Triple(0.71f, 0.05f, 0.75f), Triple(0.90f, 0.07f, 0.35f))

/** Water that rises from the bottom with rolling waves, and bubbles that hurry ahead. */
internal fun fillPath(size: Size, progress: Float): Path {
    val stir = sin(PI.toFloat() * progress.coerceIn(0f, 1f))
    val high = size.height * 0.035f * stir
    val line = size.height * (1.04f - 1.08f * progress)
    return Path().apply {
        moveTo(0f, size.height + 1f)
        for (i in 0..100) {
            val x = i / 100f
            lineTo(size.width * x, line + high * (sin(x * 7f + progress * 11f) + 0.5f * sin(x * 15f - progress * 8f)))
        }
        lineTo(size.width, size.height + 1f)
        close()
        for ((n, drip) in drips.withIndex()) {
            val r = size.width * drip.second * (0.25f + 0.35f * drip.third) * stir
            val at = Offset(size.width * (drip.first + 0.02f * sin(progress * 14f + n)), line - high * 1.6f - r - size.height * 0.22f * drip.third * stir)
            addOval(Rect(at, r))
        }
    }
}

/** A circle with a rolling edge that has covered the whole page when [progress] is 1. */
internal fun wavePath(center: Offset, size: Size, progress: Float, height: Float): Path {
    val farthest = hypot(maxOf(center.x, size.width - center.x), maxOf(center.y, size.height - center.y))
    val radius = progress * (farthest + height * 2)
    val swell = height * (radius / (height * 8)).coerceAtMost(1f)
    return Path().apply {
        val points = 180
        for (i in 0 until points) {
            val angle = 2 * PI.toFloat() * i / points
            val r = radius + swell * sin(angle * 12 + progress * 9f)
            val x = center.x + r * cos(angle)
            val y = center.y + r * sin(angle)
            if (i == 0) moveTo(x, y) else lineTo(x, y)
        }
        close()
    }
}
