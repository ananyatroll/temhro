package com.example.ui.components

import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.gestures.awaitFirstDown
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.composed
import androidx.compose.ui.draw.scale
import androidx.compose.ui.input.pointer.pointerInput

/** A small give under the finger, so a tap is felt at once. */
fun Modifier.pressBounce(
    pressedScale: Float = 0.97f,
    dampingRatio: Float = Spring.DampingRatioLowBouncy,
    stiffness: Float = Spring.StiffnessMediumLow
): Modifier = composed {
    var isPressed by remember { mutableStateOf(false) }
    val scale by animateFloatAsState(
        targetValue = if (isPressed) pressedScale else 1.0f,
        animationSpec = spring(
            dampingRatio = dampingRatio,
            stiffness = stiffness
        ),
        label = "fluidPressScale"
    )

    this
        .scale(scale)
        .pointerInput(Unit) {
            awaitPointerEventScope {
                while (true) {
                    val down = awaitFirstDown(requireUnconsumed = false)
                    isPressed = true
                    val pointerId = down.id
                    var cancelled = false
                    while (!cancelled) {
                        val event = awaitPointerEvent()
                        val consumed = event.changes.any { it.isConsumed }
                        val released = event.changes.firstOrNull { it.id == pointerId }?.pressed == false
                        val positionChange = event.changes.firstOrNull { it.id == pointerId }?.let {
                            (it.position - it.previousPosition).getDistance()
                        } ?: 0f
                        if (consumed || released || positionChange > 10f) {
                            isPressed = false
                            cancelled = true
                        }
                    }
                }
            }
        }
}
