package com.example.ui.components

import com.example.ui.Effects
import com.example.ui.Effect
import androidx.compose.ui.platform.LocalView
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.IndicationNodeFactory
import androidx.compose.foundation.indication
import androidx.compose.foundation.interaction.InteractionSource
import androidx.compose.foundation.interaction.PressInteraction
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.LocalRippleConfiguration
import androidx.compose.material3.RippleConfiguration
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.ContentDrawScope
import androidx.compose.ui.graphics.drawscope.clipRect
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.takeOrElse
import androidx.compose.ui.node.CompositionLocalConsumerModifierNode
import androidx.compose.ui.node.DelegatableNode
import androidx.compose.ui.node.DrawModifierNode
import androidx.compose.ui.node.currentValueOf
import com.example.ui.theme.ControlShape
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.hypot
import kotlin.math.sin
import kotlinx.coroutines.Job
import kotlinx.coroutines.launch

/** A drop that has spread from [from] over everything of this [size] when [progress] is 1. Its edge rolls while it moves. */
fun liquidPath(path: Path, from: Offset, size: Size, progress: Float): Path {
    val farthest = hypot(maxOf(from.x, size.width - from.x), maxOf(from.y, size.height - from.y))
    val radius = progress * farthest * 1.25f
    path.reset()
    val points = 72
    for (i in 0 until points) {
        val angle = 2 * PI.toFloat() * i / points
        val r = radius * (1f + 0.10f * sin(3 * angle + progress * 5f) + 0.06f * sin(5 * angle - progress * 7f))
        val x = from.x + r * cos(angle)
        val y = from.y + r * sin(angle)
        if (i == 0) path.moveTo(x, y) else path.lineTo(x, y)
    }
    path.close()
    return path
}

/** What everything pressable shows under the finger: a drop spreads from the touch and dries up again. Only drawing, only while it is pressed. */
data class LiquidIndication(private val color: Color = Color.Unspecified) : IndicationNodeFactory {
    override fun create(interactionSource: InteractionSource): DelegatableNode = LiquidNode(interactionSource, color)
}

private class LiquidNode(private val source: InteractionSource, private val color: Color) : Modifier.Node(), DrawModifierNode, CompositionLocalConsumerModifierNode {
    private val spread = Animatable(0f)
    private val strength = Animatable(0f)
    private val path = Path()
    private var from = Offset.Zero
    private var pressing: Job? = null

    override fun onAttach() {
        coroutineScope.launch {
            source.interactions.collect {
                when (it) {
                    is PressInteraction.Press -> {
                        from = it.pressPosition
                        pressing?.cancel()
                        pressing = coroutineScope.launch {
                            strength.snapTo(1f)
                            spread.snapTo(0.12f)
                            spread.animateTo(1f, tween(380, easing = FastOutSlowInEasing))
                        }
                    }
                    is PressInteraction.Release -> {
                        // Even the quickest tap is seen all the way
                        val spreading = pressing
                        pressing = coroutineScope.launch { spreading?.join(); strength.animateTo(0f, tween(240)) }
                    }
                    is PressInteraction.Cancel -> {
                        pressing?.cancel()
                        pressing = coroutineScope.launch { strength.animateTo(0f, tween(120)) }
                    }
                }
            }
        }
    }

    override fun ContentDrawScope.draw() {
        drawContent()
        val seen = strength.value
        if (seen <= 0f) return
        val ink = color.takeOrElse { currentValueOf(LocalContentColor) }
        val at = if (from.x.isFinite() && from.y.isFinite()) from else Offset(size.width / 2, size.height / 2)
        clipRect { drawPath(liquidPath(path, at, size, spread.value), ink.copy(alpha = 0.16f * seen)) }
    }
}

/** For the buttons of Material, which would draw a ripple of their own. */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WithoutRipple(content: @Composable () -> Unit) = CompositionLocalProvider(LocalRippleConfiguration provides null, content = content)

/** The inside of such a button may hold others again. */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WithRipple(content: @Composable () -> Unit) = CompositionLocalProvider(LocalRippleConfiguration provides RippleConfiguration(), content = content)

/** The button is pressed flat like a drop, wobbles back, and the liquid runs over it. */
@Composable
fun Modifier.liquidButton(source: InteractionSource, ink: Color = Color.Unspecified): Modifier {
    val squeeze = remember { Animatable(0f) }
    val view = LocalView.current
    LaunchedEffect(source) {
        var moving: Job? = null
        source.interactions.collect {
            val before = moving
            when (it) {
                is PressInteraction.Press -> { Effects.play(view, Effect.Tap); before?.cancel(); moving = launch { squeeze.animateTo(1f, tween(90)) } }
                is PressInteraction.Release, is PressInteraction.Cancel -> moving = launch { before?.join(); squeeze.animateTo(0f, spring(0.38f, 420f)) }
            }
        }
    }
    return graphicsLayer { scaleX = 1f + 0.012f * squeeze.value; scaleY = 1f - 0.07f * squeeze.value }.clip(ControlShape).indication(source, LiquidIndication(ink))
}
