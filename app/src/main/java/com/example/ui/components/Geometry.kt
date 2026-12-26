package com.example.ui.components

import kotlinx.coroutines.launch
import kotlinx.coroutines.delay
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.foundation.gestures.awaitEachGesture
import androidx.compose.animation.core.tween
import androidx.compose.animation.core.FastOutLinearInEasing
import androidx.compose.animation.core.LinearOutSlowInEasing
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.MotionDurationScale
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.currentCoroutineContext
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.foundation.gestures.awaitFirstDown
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.composed
import androidx.compose.ui.draw.scale
import androidx.compose.ui.input.pointer.pointerInput

/** A small give under the finger, so a tap is felt at once. A finger that only starts to scroll moves nothing. */
fun Modifier.pressBounce(
    pressedScale: Float = 0.97f,
    dampingRatio: Float = Spring.DampingRatioLowBouncy,
    stiffness: Float = Spring.StiffnessMediumLow
): Modifier = composed {
    val scope = rememberCoroutineScope()
    val scale = remember { Animatable(1f) }
    // Read only while drawing, so that nothing is composed again during the movement
    graphicsLayer { scaleX = scale.value; scaleY = scale.value }
        .pointerInput(pressedScale) {
            awaitEachGesture {
                val down = awaitFirstDown(requireUnconsumed = false)
                val pressing = scope.launch {
                    delay(SCROLL_OR_TAP)
                    scale.animateTo(pressedScale, tween(90))
                }
                var isTap = false
                while (true) {
                    val event = awaitPointerEvent()
                    val finger = event.changes.firstOrNull { it.id == down.id } ?: break
                    if (!finger.pressed) { isTap = true; break }
                    if (finger.isConsumed || (finger.position - down.position).getDistance() > viewConfiguration.touchSlop) { pressing.cancel(); break }
                }
                scope.launch {
                    if (isTap) pressing.join() else if (scale.value == 1f) return@launch
                    scale.animateTo(1f, spring(dampingRatio, stiffness))
                }
            }
        }
}

private const val SCROLL_OR_TAP = 40L

/** Two small hops, a rest, and again: this is what to press next. Still for people who turned animations off. */
@Composable
fun Modifier.hopping(isHopping: Boolean): Modifier {
    val height = remember { Animatable(0f) }
    LaunchedEffect(isHopping) {
        if (!isHopping || currentCoroutineContext()[MotionDurationScale]?.scaleFactor == 0f) { height.snapTo(0f); return@LaunchedEffect }
        while (true) {
            delay(1400)
            for (top in listOf(8f, 4f)) {
                height.animateTo(top, tween(150, easing = LinearOutSlowInEasing))
                height.animateTo(0f, tween(150, easing = FastOutLinearInEasing))
            }
        }
    }
    return graphicsLayer { translationY = -height.value.dp.toPx() }
}
