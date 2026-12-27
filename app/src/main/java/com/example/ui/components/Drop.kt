package com.example.ui.components

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearOutSlowInEasing
import androidx.compose.animation.core.VectorConverter
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.IndicationNodeFactory
import androidx.compose.foundation.LocalIndication
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.awaitEachGesture
import androidx.compose.foundation.gestures.awaitFirstDown
import androidx.compose.foundation.interaction.InteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.Stable
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Outline
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.drawscope.clipPath
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.PointerEventPass
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.layout
import androidx.compose.ui.node.DelegatableNode
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.unit.Constraints
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import com.example.ui.Effect
import com.example.ui.Effects
import com.example.ui.theme.isDarkSurface
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch

/** Room around the button that the water may flow into. */
private val spill = 16.dp

/**
 * The edge of a drop that rests as a circle or a pill of this [size], [margin] away from the top left.
 * [swell] pushes the whole edge out, [pull] draws it out to one side, and [wave] is the height of the waves that run along it.
 */
internal fun dropPath(size: Size, margin: Float, swell: Float, pull: Offset, wave: Float, phase: Float): Path {
    val radius = minOf(size.width, size.height) / 2
    val flatX = size.width / 2 - radius
    val flatY = size.height / 2 - radius
    val centre = Offset(margin + size.width / 2, margin + size.height / 2)
    val path = Path()
    val bend = radius * PI.toFloat() / 2 // the length of one round corner
    val length = 4 * bend + 4 * flatX + 4 * flatY
    val points = 120
    for (i in 0 until points) {
        // Evenly along the edge: from the right end down its side, round a corner, along the bottom, and so on
        val way = length * i / points
        var left = way
        var corner = 0
        var straight = flatY
        while (left > 2 * straight + bend) { left -= 2 * straight + bend; corner++; straight = if (corner % 2 == 0) flatY else flatX }
        val along = minOf(left, 2 * straight)
        val angle = PI.toFloat() / 2 * (corner + (left - along) / bend)
        val nx = cos(angle)
        val ny = sin(angle)
        val step = along - straight
        val base = when (corner) { 0 -> Offset(flatX, step); 1 -> Offset(-step, flatY); 2 -> Offset(-flatX, -step); else -> Offset(step, -flatY) }
        val toFinger = nx * pull.x + ny * pull.y
        val turn = 2 * PI.toFloat() * i / points
        // It is drawn out on the side of the finger and gets thinner on the other, as if there were only so much water
        val out = swell + (if (toFinger > 0) toFinger else toFinger * 0.35f) + wave * (sin(3 * turn + phase) + 0.5f * sin(5 * turn - 1.4f * phase))
        val x = centre.x + base.x + nx * (radius + out)
        val y = centre.y + base.y + ny * (radius + out)
        if (i == 0) path.moveTo(x, y) else path.lineTo(x, y)
    }
    path.close()
    return path
}

private class DropShape(private val swell: Float, private val pull: Offset, private val wave: Float, private val phase: Float) : Shape {
    override fun createOutline(size: Size, layoutDirection: LayoutDirection, density: Density): Outline {
        val margin = with(density) { spill.toPx() }
        return Outline.Generic(dropPath(Size(size.width - 2 * margin, size.height - 2 * margin), margin, swell, pull, wave, phase))
    }
}

@Stable
private class Water(private val scope: CoroutineScope, private val density: Density) {
    val press = Animatable(0f)
    val pull = Animatable(Offset.Zero, Offset.VectorConverter)
    private val calm = Animatable(1f) // 0 right after a splash
    val spread = Animatable(0f)
    var touched = Offset.Zero

    fun shape(): Shape = with(density) {
        val left = 1f - calm.value
        DropShape(press.value * 3.dp.toPx(), pull.value, left * left * 2.2f.dp.toPx(), calm.value * 16f)
    }

    /** The finger draws the drop after it, always a little less than it moves itself. */
    fun follow(finger: Offset, size: Size) {
        val away = finger - Offset(size.width / 2, size.height / 2)
        val distance = away.getDistance()
        val most = with(density) { 11.dp.toPx() }
        val goal = if (distance == 0f) Offset.Zero else away / distance * (most * distance / (distance + minOf(size.width, size.height) / 2))
        scope.launch { pull.animateTo(goal, spring(0.7f, 700f)) }
    }

    fun splash() { scope.launch { calm.snapTo(0f); calm.animateTo(1f, tween(1_000, easing = LinearOutSlowInEasing)) } }

    fun down(at: Offset, size: Size) {
        touched = at
        splash()
        follow(at, size)
        scope.launch { press.animateTo(1f, spring(0.5f, 700f)) }
        scope.launch { spread.snapTo(0.1f); spread.animateTo(1f, tween(380, easing = FastOutSlowInEasing)) }
    }

    fun up() {
        splash()
        scope.launch { pull.animateTo(Offset.Zero, spring(0.28f, 320f)) }
        scope.launch { press.animateTo(0f, spring(0.3f, 380f)) }
    }
}

/** The drop shows the touch itself, so what lies on it does not have to. */
private object NoIndication : IndicationNodeFactory {
    override fun create(interactionSource: InteractionSource): DelegatableNode = object : Modifier.Node() {}
    override fun equals(other: Any?) = other === this
    override fun hashCode() = 1
}

/**
 * A round button or a pill that floats over a page as a drop of frosted glass. It swells under the finger, is drawn after it and wobbles back.
 * It also trembles when [news] changes, such as the number of the page.
 */
@Composable
fun Floating(modifier: Modifier = Modifier, enabled: Boolean = true, color: Color = Color.Unspecified, ink: Color = MaterialTheme.colorScheme.onSurface, news: Any? = null, content: @Composable () -> Unit) {
    val scope = rememberCoroutineScope()
    val density = androidx.compose.ui.platform.LocalDensity.current
    val view = LocalView.current
    val water = remember(density) { Water(scope, density) }
    val first = remember { news }
    LaunchedEffect(news) { if (news != first) water.splash() }
    val isDark = isDarkSurface
    val shade = if (isDark) Color(0xFF02110C) else Color(0xFF065F46)
    val isGlass = color == Color.Unspecified
    Box(
        modifier.pointerInput(enabled, water) {
            if (!enabled) return@pointerInput
            awaitEachGesture {
                val down = awaitFirstDown(requireUnconsumed = false, pass = PointerEventPass.Initial)
                val size = Size(size.width.toFloat(), size.height.toFloat())
                Effects.play(view, Effect.Tap)
                water.down(down.position, size)
                try {
                    while (true) {
                        val finger = awaitPointerEvent(PointerEventPass.Initial).changes.firstOrNull { it.id == down.id } ?: break
                        if (!finger.pressed) break
                        water.follow(finger.position, size)
                    }
                } finally {
                    water.up()
                }
            }
        },
        contentAlignment = Alignment.Center
    ) {
        Box(
            Modifier.matchParentSize().layout { measurable, constraints ->
                val more = spill.roundToPx()
                val body = measurable.measure(Constraints.fixed(constraints.maxWidth + 2 * more, constraints.maxHeight + 2 * more))
                layout(constraints.maxWidth, constraints.maxHeight) { body.place(-more, -more) }
            }.graphicsLayer {
                shape = water.shape()
                shadowElevation = 8.dp.toPx()
                ambientShadowColor = shade
                spotShadowColor = shade
            }.drawWithContent {
                // Before Android 13 a layer cannot cut out a shape like this one by itself
                clipPath((water.shape().createOutline(size, layoutDirection, this) as Outline.Generic).path) { this@drawWithContent.drawContent() }
            }.background(if (isGlass) MaterialTheme.colorScheme.background else color).then(if (isGlass) Modifier.frosted() else Modifier)
                .drawBehind {
                    val seen = water.press.value.coerceIn(0f, 1f)
                    if (seen > 0f) drawPath(liquidPath(Path(), water.touched + Offset(spill.toPx(), spill.toPx()), size, water.spread.value), ink.copy(alpha = 0.12f * seen))
                }.glassLight(remember(water) { LiveShape(water) }, if (isGlass) 1f else 0.4f)
        )
        Box(
            Modifier.graphicsLayer {
                translationX = water.pull.value.x * 0.6f
                translationY = water.pull.value.y * 0.6f
            },
            contentAlignment = Alignment.Center
        ) {
            WithoutRipple { CompositionLocalProvider(LocalContentColor provides ink, LocalIndication provides NoIndication, content = content) }
        }
    }
}

/** For what is drawn, which looks again at the water by itself in every frame. */
private class LiveShape(private val water: Water) : Shape {
    override fun createOutline(size: Size, layoutDirection: LayoutDirection, density: Density) = water.shape().createOutline(size, layoutDirection, density)
}
