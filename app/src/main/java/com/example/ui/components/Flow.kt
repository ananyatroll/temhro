package com.example.ui.components

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.runtime.Stable
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.geometry.isFinite
import androidx.compose.ui.geometry.isSpecified
import androidx.compose.ui.graphics.ClipOp
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.Paint
import androidx.compose.ui.graphics.isSpecified
import androidx.compose.ui.graphics.withSaveLayer
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.spring
import androidx.compose.foundation.interaction.InteractionSource
import androidx.compose.foundation.interaction.PressInteraction
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.progressSemantics
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshotFlow
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.runtime.withFrameNanos
import androidx.compose.material3.MaterialTheme
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.geometry.RoundRect
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.clipPath
import androidx.compose.ui.graphics.drawscope.translate
import androidx.compose.ui.graphics.lerp
import androidx.compose.ui.unit.dp
import com.example.ui.theme.brandFill
import com.example.ui.theme.isDarkSurface
import kotlin.math.abs
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

/** The end in front hurries and the end behind is held back, so what lies between is drawn out. Both swing a little when they land. */
internal val frontSpring = spring<Float>(0.62f, 420f)
internal val backSpring = spring<Float>(0.66f, 170f)

/** Water on its way from [back] to [front]: round at both ends and thinner in the middle the longer it gets, never by more than [most]. */
internal fun flowPath(back: Rect, front: Rect, corner: Float, most: Float): Path {
    val all = Rect(minOf(back.left, front.left), minOf(back.top, front.top), maxOf(back.right, front.right), maxOf(back.bottom, front.bottom))
    val way = front.center - back.center
    val isLevel = abs(way.x) >= abs(way.y)
    val long = if (isLevel) all.width else all.height
    val wide = if (isLevel) all.height else all.width
    val rest = if (isLevel) maxOf(back.width, front.width) else maxOf(back.height, front.height)
    val waist = if (rest <= 0f) 0f else ((long / rest - 1f) * 0.55f).coerceIn(0f, 1f) * minOf(most, wide * 0.42f)
    val r = minOf(corner, long / 2, wide / 2)
    return Path().apply {
        if (waist < 0.5f) { addRoundRect(RoundRect(all, CornerRadius(r))); return@apply }
        fun x(a: Float, b: Float) = if (isLevel) all.left + a else all.left + b
        fun y(a: Float, b: Float) = if (isLevel) all.top + b else all.top + a
        fun line(a: Float, b: Float, c: Float, d: Float, e: Float, f: Float) = cubicTo(x(a, b), y(a, b), x(c, d), y(c, d), x(e, f), y(e, f))
        val half = long / 2
        val bend = (half - r) * 0.5f
        val k = r * 0.45f
        moveTo(x(r, 0f), y(r, 0f))
        line(r + bend, 0f, half - bend, waist, half, waist)
        line(half + bend, waist, long - r - bend, 0f, long - r, 0f)
        line(long - k, 0f, long, k, long, r)
        lineTo(x(long, wide - r), y(long, wide - r))
        line(long, wide - k, long - k, wide, long - r, wide)
        line(long - r - bend, wide, half + bend, wide - waist, half, wide - waist)
        line(half - bend, wide - waist, r + bend, wide, r, wide)
        line(k, wide, 0f, wide - k, 0f, wide - r)
        lineTo(x(0f, r), y(0f, r))
        line(0f, k, k, 0f, r, 0f)
        close()
    }
}

/** Choices that stand apart: the water first runs out of the old one, and only then wells up in the new one. */
internal class Turns(private val scope: CoroutineScope) {
    var isRunningOut = false
        private set

    fun runsOut() {
        isRunningOut = true
        scope.launch { withFrameNanos { }; isRunningOut = false } // the new one is chosen in the same frame
    }
}

private val LocalTurns = staticCompositionLocalOf<Turns?> { null }

@Composable
fun TakingTurns(content: @Composable () -> Unit) {
    val scope = rememberCoroutineScope()
    CompositionLocalProvider(LocalTurns provides remember { Turns(scope) }, content = content)
}

/** What a choice is filled with while it changes. */
@Stable
internal class Fill(first: ChoiceLook) {
    var old by mutableStateOf(first)
    var new by mutableStateOf(first)
    val flow = Animatable(1f)
    val path = Path()
    var finger = Offset.Unspecified

    /** Nothing is seen of the new look yet, or no more of the old one. */
    val shown get() = if (flow.value > 0f) new else old
    val isMoving get() = old != new

    private fun DrawScope.drop(): Path {
        val from = finger.takeIf { it.isSpecified && it.isFinite } ?: Offset(size.width / 2, size.height / 2)
        return liquidPath(path, from, size, if (new.covers) flow.value else 1f - flow.value)
    }

    fun DrawScope.each(draw: DrawScope.(ChoiceLook) -> Unit) {
        if (!isMoving) return draw(new)
        if (flow.value == 0f) return draw(old)
        val drop = drop()
        clipPath(drop, ClipOp.Difference) { draw(if (new.covers) old else new) }
        clipPath(drop) { draw(if (new.covers) new else old) }
    }
}

@Composable
internal fun rememberFill(look: ChoiceLook, source: InteractionSource): Fill {
    val turns = LocalTurns.current
    val fill = remember { Fill(look) }
    val before = remember { arrayOf(look) }
    LaunchedEffect(source) { source.interactions.collect { if (it is PressInteraction.Press) fill.finger = it.pressPosition } }
    SideEffect {
        if (before[0].covers && !look.covers) turns?.runsOut()
        before[0] = look
    }
    LaunchedEffect(look) {
        if (fill.new == look) return@LaunchedEffect
        if (!look.covers && !fill.new.covers) { fill.old = look; fill.new = look; return@LaunchedEffect }
        // Called back halfway it runs the same way back
        val done = if (fill.isMoving && fill.old == look) 1f - fill.flow.value else 0f
        fill.old = fill.new
        fill.new = look
        fill.flow.snapTo(done)
        val waits = if (look.covers && turns?.isRunningOut == true) RUNS_OUT - 60 else 0
        fill.flow.animateTo(1f, if (look.covers) tween(400, waits, FastOutSlowInEasing) else tween(RUNS_OUT, easing = FastOutSlowInEasing))
        fill.old = look
    }
    return fill
}

private const val RUNS_OUT = 300

/** Words in the colour of what is under them, also while the edge of the water runs through them. Only for words and icons of one colour. */
internal fun Modifier.wordsOn(fill: Fill): Modifier = drawWithContent {
    if (!fill.isMoving || fill.old.wash.isSpecified || fill.new.wash.isSpecified) return@drawWithContent drawContent()
    val paint = Paint()
    with(fill) {
        each { look ->
            paint.colorFilter = ColorFilter.tint(look.ink)
            drawContext.canvas.withSaveLayer(Rect(Offset.Zero, size), paint) { this@drawWithContent.drawContent() }
        }
    }
}

/** On or off. The drop runs to the other side and the water comes along with it. The row it stands in is what is pressed. */
@Composable
fun LiquidSwitch(isOn: Boolean, modifier: Modifier = Modifier) {
    val goal = if (isOn) 1f else 0f
    val place = remember { Animatable(goal) }
    val tail = remember { Animatable(goal) }
    LaunchedEffect(goal) { place.animateTo(goal, frontSpring) }
    LaunchedEffect(goal) { tail.animateTo(goal, backSpring) }
    val isDark = isDarkSurface
    val water = brandFill
    val ink = MaterialTheme.colorScheme.onSurface
    Spacer(modifier.size(56.dp, 32.dp).drawBehind {
        val tube = Path().apply { addRoundRect(RoundRect(Rect(Offset.Zero, size), CornerRadius(size.height / 2))) }
        drawPath(tube, ink.copy(alpha = if (isDark) 0.2f else 0.14f))
        val inset = 4.dp.toPx()
        val drop = size.height - 2 * inset
        val run = size.width - 2 * inset - drop
        fun at(share: Float) = Rect(Offset(inset + run * share.coerceIn(-0.08f, 1.08f), inset), Size(drop, drop))
        val wet = place.value.coerceIn(0f, 1f)
        clipPath(tube) { if (wet > 0f) drawPath(Path().apply { addRoundRect(RoundRect(Rect(0f, 0f, at(wet).right + inset, size.height), CornerRadius(size.height / 2))) }, water) }
        glassRim(tube, 0.8f, isDark)
        val body = flowPath(at(tail.value), at(place.value), drop / 2, 0f)
        translate(0f, 1.dp.toPx()) { drawPath(body, Color.Black.copy(alpha = 0.2f)) }
        drawPath(body, Brush.verticalGradient(listOf(Color.White, lerp(Color.White, water, 0.22f)), inset, inset + drop))
        if (wet < 1f) drawPath(body, ink.copy(alpha = 0.35f * (1f - wet)), style = Stroke(1.dp.toPx()))
    })
}

/** How far something is. The water runs on to the new place with a drop at its head that sinks back when it is there. */
@Composable
fun LiquidBar(share: Float, color: Color, track: Color, modifier: Modifier = Modifier) {
    val goal = if (share.isNaN()) 0f else share.coerceIn(0f, 1f)
    val head = remember { Animatable(goal) }
    val tail = remember { Animatable(goal) }
    LaunchedEffect(goal) { head.animateTo(goal, spring(0.7f, 140f)) }
    LaunchedEffect(Unit) { snapshotFlow { head.value }.collectLatest { tail.animateTo(it, backSpring) } }
    Spacer(modifier.progressSemantics(goal).drawBehind {
        val high = size.height
        drawRoundRect(track, cornerRadius = CornerRadius(high / 2))
        val end = (size.width * head.value).coerceAtMost(size.width)
        if (end <= 0f) return@drawBehind
        drawRoundRect(color, size = Size(end.coerceAtLeast(minOf(high, size.width)), high), cornerRadius = CornerRadius(high / 2))
        val swell = (abs(head.value - tail.value) * size.width / 24.dp.toPx()).coerceIn(0f, 1f)
        val drop = high / 2 + swell * 3.dp.toPx()
        if (swell > 0.01f) drawOval(color, Offset((end - high / 2 - drop * (1f + swell)).coerceAtLeast(0f), high / 2 - drop), Size(2 * drop * (1f + swell * 0.5f), 2 * drop))
    })
}
