package com.example.ui.components

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.gestures.Orientation
import androidx.compose.foundation.gestures.draggable
import androidx.compose.foundation.gestures.rememberDraggableState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.dp
import kotlin.math.abs
import kotlin.math.sign
import kotlinx.coroutines.launch

/** Pages that lie side by side in a ring: the content goes along with the finger, and far or fast enough it brings the next one. */
@Composable
fun Modifier.turnsSideways(page: Int, pages: Int, onTurn: (Int) -> Unit): Modifier {
    val scope = rememberCoroutineScope()
    val away = remember { Animatable(0f) }
    var width by remember { mutableIntStateOf(1) }
    val now by rememberUpdatedState(page)
    val turn by rememberUpdatedState(onTurn)
    val fast = with(LocalDensity.current) { 500.dp.toPx() }
    if (pages < 2) return this
    return onSizeChanged { width = it.width.coerceAtLeast(1) }
        .draggable(
            rememberDraggableState { way -> scope.launch { away.snapTo(away.value + way) } }, Orientation.Horizontal,
            onDragStopped = { speed ->
                val isFar = abs(away.value) > width * 0.28f && speed * away.value >= -fast
                if (isFar || (abs(speed) > fast && speed * away.value > 0f)) {
                    val side = sign(away.value)
                    away.animateTo(side * width, tween(130), speed)
                    turn((now - side.toInt()).mod(pages))
                    away.snapTo(-side * width)
                }
                away.animateTo(0f, spring(0.62f, 320f))
            }
        )
        .graphicsLayer {
            val share = (abs(away.value) / width).coerceIn(0f, 1f)
            translationX = away.value
            scaleY = 1f - 0.03f * share
            alpha = 1f - 0.35f * share
        }
}
