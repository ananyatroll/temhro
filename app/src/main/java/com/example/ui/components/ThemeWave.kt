package com.example.ui.components

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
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
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.clipPath
import androidx.compose.ui.graphics.layer.drawLayer
import androidx.compose.ui.graphics.rememberGraphicsLayer
import androidx.compose.ui.input.pointer.PointerEventPass
import androidx.compose.ui.input.pointer.PointerEventType
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.unit.dp
import com.example.ui.theme.EmeraldPrimary
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.CompletableDeferred
import kotlinx.coroutines.launch
import kotlinx.coroutines.withTimeoutOrNull
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.hypot
import kotlin.math.sin

/** Runs a change of colours so that the new ones roll out from the finger in a wave. Without a [ThemeWave] around it, the change just happens. */
val LocalThemeWave = staticCompositionLocalOf<(() -> Unit) -> Unit> { { change -> change() } }

private enum class WavePhase { Still, TakingPicture, Rolling }

@Composable
fun ThemeWave(content: @Composable () -> Unit) {
    val scope = rememberCoroutineScope()
    val layer = rememberGraphicsLayer()
    var takesPicture by remember { mutableStateOf(false) }
    var before by remember { mutableStateOf<ImageBitmap?>(null) }
    val wave = remember { Animatable(0f) }
    val finger = remember { arrayOf(Offset.Zero) }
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
                        tourWaveStart?.let { finger[0] = it }
                        change()
                        if (picture != null) wave.animateTo(1f, tween(700, easing = FastOutSlowInEasing))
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
                .pointerInput(Unit) {
                    awaitPointerEventScope {
                        while (true) {
                            val event = awaitPointerEvent(PointerEventPass.Initial)
                            if (event.type == PointerEventType.Press) finger[0] = event.changes.first().position
                        }
                    }
                }
                .drawWithContent {
                    if (takesPicture) {
                        layer.record { this@drawWithContent.drawContent() }
                        drawLayer(layer)
                        pictureDrawn[0]?.complete(Unit)
                    } else drawContent()
                    before?.let { old ->
                        val edge = wavePath(finger[0], size, wave.value, 14.dp.toPx())
                        clipPath(edge, ClipOp.Difference) { drawImage(old) }
                        val fade = 1f - wave.value
                        drawPath(edge, EmeraldPrimary.copy(alpha = 0.25f * fade), style = Stroke(28.dp.toPx()))
                        drawPath(edge, EmeraldPrimary.copy(alpha = 0.8f * fade), style = Stroke(3.dp.toPx()))
                    }
                }
        ) { content() }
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
