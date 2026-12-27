package com.example.ui.components

import com.example.ui.theme.tabular
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.animation.core.withInfiniteAnimationFrameMillis
import androidx.compose.foundation.gestures.awaitEachGesture
import androidx.compose.foundation.gestures.awaitFirstDown
import androidx.compose.foundation.gestures.awaitHorizontalTouchSlopOrCancellation
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.gestures.horizontalDrag
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.MotionDurationScale
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.geometry.RoundRect
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.clipPath
import androidx.compose.ui.graphics.drawscope.translate
import androidx.compose.ui.graphics.drawscope.withTransform
import androidx.compose.ui.graphics.lerp
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.FirstBaseline
import androidx.compose.ui.layout.layout
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.semantics.ProgressBarRangeInfo
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.progressBarRangeInfo
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.setProgress
import androidx.compose.ui.semantics.stateDescription
import androidx.compose.ui.semantics.text
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.drawText
import androidx.compose.ui.text.rememberTextMeasurer
import androidx.compose.ui.unit.Constraints
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.util.lerp
import com.example.ui.Effect
import com.example.ui.Effects
import com.example.ui.theme.brandFill
import com.example.ui.theme.isDarkSurface
import kotlin.math.PI
import kotlin.math.abs
import kotlin.math.cos
import kotlin.math.exp
import kotlin.math.roundToInt
import kotlin.math.sin
import kotlinx.coroutines.currentCoroutineContext
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

/** A glass tube with water in it, as full as the value, and a drop to push the water along. The drop is drawn out while it moves and wobbles when it is let go. */
@Composable
fun LiquidSlider(
    value: Float, onChange: (Float) -> Unit, range: ClosedFloatingPointRange<Float>, label: String, modifier: Modifier = Modifier, steps: Int = 0, valueText: String? = null, onDone: () -> Unit = {}
) {
    val view = LocalView.current
    val scope = rememberCoroutineScope()
    val isDark = isDarkSurface
    val water = brandFill
    val tube = MaterialTheme.colorScheme.onSurface.copy(alpha = if (isDark) 0.12f else 0.09f)
    val length = (range.endInclusive - range.start).coerceAtLeast(0.0001f)
    fun shareOf(value: Float) = ((value - range.start) / length).coerceIn(0f, 1f)
    fun valueAt(share: Float) = range.start + length * (if (steps > 0) (share * (steps + 1)).roundToInt() / (steps + 1f) else share)

    val now by rememberUpdatedState(value)
    val change by rememberUpdatedState(onChange)
    val done by rememberUpdatedState(onDone)
    val place = remember { Animatable(shareOf(value)) }
    val tail = remember { Animatable(shareOf(value)) }
    val press = remember { Animatable(0f) }
    var isHeld by remember { mutableStateOf(false) }
    LaunchedEffect(value, isHeld, range) { if (!isHeld) place.animateTo(shareOf(value), spring(0.55f, 380f)) }
    LaunchedEffect(Unit) { snapshotFlow { place.value }.collectLatest { tail.animateTo(it, spring(0.45f, 260f)) } }
    LaunchedEffect(isHeld) { press.animateTo(if (isHeld) 1f else 0f, spring(0.45f, 420f)) }

    Spacer(
        modifier.fillMaxWidth().height(48.dp)
            .semantics {
                contentDescription = label
                if (valueText != null) stateDescription = valueText
                progressBarRangeInfo = ProgressBarRangeInfo(value.coerceIn(range), range, steps)
                setProgress { goal ->
                    val next = valueAt(shareOf(goal))
                    if (next == now) false else { change(next); done(); true }
                }
            }
            .pointerInput(range, steps) {
                val side = 22.dp.toPx()
                fun moveTo(x: Float) {
                    val share = ((x - side) / (size.width - 2 * side)).coerceIn(0f, 1f)
                    scope.launch { place.snapTo(share) }
                    val next = valueAt(share)
                    if (next != now) {
                        if (steps > 0) Effects.play(view, Effect.Tick)
                        change(next)
                    }
                }
                awaitEachGesture {
                    val down = awaitFirstDown()
                    val drag = awaitHorizontalTouchSlopOrCancellation(down.id) { finger, _ -> finger.consume() }
                    if (drag != null) try {
                        isHeld = true
                        moveTo(drag.position.x)
                        horizontalDrag(drag.id) { it.consume(); moveTo(it.position.x) }
                    } finally {
                        isHeld = false
                        done()
                    } else currentEvent.changes.firstOrNull { it.id == down.id }?.takeIf { !it.pressed && !it.isConsumed }?.let {
                        val next = valueAt(((it.position.x - side) / (size.width - 2 * side)).coerceIn(0f, 1f))
                        if (next != now) { Effects.play(view, Effect.Tick); change(next) }
                        done()
                    }
                }
            }
            .drawBehind {
                val middle = size.height / 2
                val side = 22.dp.toPx()
                val x = side + place.value * (size.width - 2 * side)
                val pull = ((place.value - tail.value) * size.width).coerceIn(-14.dp.toPx(), 14.dp.toPx())
                val half = 11.dp.toPx()
                val glass = Path().apply { addRoundRect(RoundRect(Rect(0f, middle - half, size.width, middle + half), CornerRadius(half))) }
                drawPath(glass, tube)
                clipPath(glass) {
                    val wet = Path().apply {
                        moveTo(0f, middle - half)
                        for (i in 0..12) {
                            val y = i / 12f
                            lineTo(x + pull * sin(PI.toFloat() * y) + 2.dp.toPx() * sin(y * 6f + x * 0.05f), middle - half + 2 * half * y)
                        }
                        lineTo(0f, middle + half)
                        close()
                    }
                    drawPath(wet, Brush.verticalGradient(listOf(lerp(water, Color.White, 0.28f), water), middle - half, middle + half))
                    drawRoundRect(Color.White.copy(alpha = 0.35f), Offset(half, middle - half + 3.dp.toPx()), Size((x - 2 * half).coerceAtLeast(0f), 2.5f.dp.toPx()), CornerRadius(2.dp.toPx()))
                }
                glassRim(glass, 0.8f, isDark)
                // Between where it is and where it was, so it gets long and thin on the way
                val drop = Size(36.dp.toPx() + abs(pull), 28.dp.toPx() - abs(pull) * 0.3f)
                val body = dropPath(drop, 0f, press.value * 3.dp.toPx(), Offset.Zero, 0f, 0f)
                translate(x - pull / 2 - drop.width / 2, middle - drop.height / 2) {
                    translate(0f, 1.5f.dp.toPx()) { drawPath(body, Color.Black.copy(alpha = 0.16f)) }
                    drawPath(body, Brush.verticalGradient(listOf(Color.White, lerp(Color.White, water, 0.22f)), 0f, drop.height))
                    drawPath(body, water, style = Stroke(1.5f.dp.toPx()))
                    drawOval(Color.White, Offset(drop.width * 0.2f, drop.height * 0.14f), Size(drop.width * 0.34f, drop.height * 0.2f))
                }
            }
    )
}

/** Lets a row that scrolls to the side run out to the edge of the page again, in a column that keeps [side] free. A card keeps its own edge. */
@Composable
fun Modifier.toTheEdge(side: Dp = 16.dp): Modifier = if (LocalOnSurface.current) this else layout { measurable, constraints ->
    val more = side.roundToPx()
    val wide = constraints.maxWidth + 2 * more
    val row = measurable.measure(constraints.copy(minWidth = wide, maxWidth = wide))
    layout(constraints.maxWidth, row.height) { row.place(-more, 0) }
}

/** Shoots a little past its goal and swings back, like a drop that lands. */
private fun swing(p: Float): Float = 1f - exp(-6.5f * p) * cos(9.5f * p)

/** One line of letters. A new letter rises like a drop and wobbles, and the one it replaces melts away. */
@Composable
fun LiquidText(text: String, style: TextStyle, modifier: Modifier = Modifier, color: Color = Color.Unspecified) {
    val measurer = rememberTextMeasurer(cacheSize = 32)
    val ink = if (color != Color.Unspecified) color else if (style.color != Color.Unspecified) style.color else LocalContentColor.current
    fun line(words: String) = measurer.measure(words, style, softWrap = false, maxLines = 1, constraints = Constraints())
    val before = remember { arrayOf("", text) } // the words that go, and those that are here
    if (before[1] != text) { before[0] = before[1]; before[1] = text }
    val flow = remember { Animatable(1f) }
    val drawn = remember { arrayOf(text) }
    LaunchedEffect(text) {
        if (drawn[0] == text) return@LaunchedEffect
        flow.snapTo(0f)
        drawn[0] = text
        flow.animateTo(1f, tween(620, easing = LinearEasing))
    }
    val whole = remember(text, style, measurer) { line(text) }
    Spacer(
        modifier.semantics { this.text = AnnotatedString(text) }
            .layout { measurable, _ ->
                val size = whole.size
                val body = measurable.measure(Constraints.fixed(size.width, size.height))
                layout(size.width, size.height, mapOf(FirstBaseline to whole.firstBaseline.roundToInt())) { body.place(0, 0) }
            }
            .drawBehind {
                // Until the new words start to flow, the old ones stand still
                val p = if (drawn[0] != text) 0f else flow.value
                if (p >= 1f) { drawText(whole, ink); return@drawBehind }
                val old = before[0]
                val oldLine = line(old)
                for (i in 0 until maxOf(old.length, text.length)) {
                    val goes = old.getOrNull(i)
                    val comes = text.getOrNull(i)
                    val oldX = if (goes != null) oldLine.getHorizontalPosition(i, true) else 0f
                    val newX = if (comes != null) whole.getHorizontalPosition(i, true) else 0f
                    if (goes == comes) {
                        translate(lerp(oldX, newX, swing(p))) { drawText(line("$comes"), ink) }
                        continue
                    }
                    val late = (i.coerceAtMost(8)) * 0.03f
                    val own = ((p - late) / (1f - late)).coerceIn(0f, 1f)
                    if (goes != null && own < 0.4f) {
                        val letter = line("$goes")
                        withTransform({ translate(oldX, own * size.height); scale(1f - own, 1f + own * 1.6f, Offset(letter.size.width / 2f, size.height)) }) { drawText(letter, ink, alpha = 1f - own / 0.4f) }
                    }
                    if (comes != null && own > 0f) {
                        val letter = line("$comes")
                        val at = swing(own)
                        withTransform({
                            translate(newX, (1f - at) * size.height * 0.55f)
                            scale((2f - at).coerceIn(0.6f, 1.5f), at.coerceIn(0.2f, 1.5f), Offset(letter.size.width / 2f, size.height * 0.8f))
                        }) { drawText(letter, ink, alpha = (own * 5f).coerceAtMost(1f)) }
                    }
                }
            }
    )
}

/** Something that is being downloaded runs in like water. A pause makes it still. */
@Composable
fun FillingTank(percent: Int, isMoving: Boolean, text: String, modifier: Modifier = Modifier) =
    WaterTank(percent / 100f, isMoving, 24.dp, modifier.height(128.dp), isFilling = true) { ink, _ ->
        Text(
            text, color = ink, textAlign = TextAlign.Center,
            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold).tabular, modifier = Modifier.padding(horizontal = 16.dp)
        )
    }

/** A tank of water with rolling waves, [level] full. While it [isFilling], drops fall in from above. The words on it change their colour where they are under water. */
@Composable
fun WaterTank(level: Float, isMoving: Boolean, corner: Dp, modifier: Modifier = Modifier, isFilling: Boolean = false, words: @Composable (ink: Color, isCopy: Boolean) -> Unit) {
    val isDark = isDarkSurface
    val deep = brandFill
    val view = LocalView.current
    val scope = rememberCoroutineScope()
    val height by animateFloatAsState(level.coerceIn(0f, 1f), spring(0.42f, 45f), label = "tank")
    val waves = remember { Animatable(0.25f) }
    var time by remember { mutableFloatStateOf(0f) }
    var stirred by remember { mutableStateOf(0) }
    val touch = remember { arrayOf(0.5f) }
    val splash = remember { Animatable(0f) }
    LaunchedEffect(isMoving, stirred) {
        if (currentCoroutineContext()[MotionDurationScale]?.scaleFactor == 0f) return@LaunchedEffect
        launch { waves.animateTo(1f, tween(260)); waves.animateTo(if (isMoving) 0.55f else 0.25f, tween(2_600)) }
        var last = 0L
        do withInfiniteAnimationFrameMillis { now -> if (last != 0L) time += (now - last).coerceAtMost(64L) / 1000f; last = now } while (isMoving || waves.isRunning || splash.isRunning)
    }
    fun surface(size: Size, density: Float, lead: Float): Path {
        val swell = 9f * density * waves.value
        val top = size.height * (1f - height)
        return Path().apply {
            moveTo(0f, size.height)
            for (i in 0..60) {
                val x = i / 60f
                val roll = sin(x * 5.5f + time * 1.9f + lead) + 0.5f * sin(x * 11f - time * 2.7f + lead * 2)
                val near = exp(-((x - touch[0]) * (x - touch[0])) / 0.012f) * splash.value * 26f * density
                lineTo(size.width * x, top + swell * roll + near)
            }
            lineTo(size.width, size.height)
            close()
        }
    }
    val body = { size: Size, radius: Float -> Path().apply { addRoundRect(RoundRect(Rect(Offset.Zero, size), CornerRadius(radius))) } }
    val glass = glassFill(isDark)
    Box(
        modifier.pointerInput(Unit) {
            detectTapGestures(onPress = {
                touch[0] = it.x / size.width
                Effects.play(view, Effect.Tap)
                stirred++
                scope.launch { splash.animateTo(1f, spring(0.7f, 600f)); splash.animateTo(0f, spring(0.16f, 130f)) }
            })
        }.drawBehind {
            val tank = body(size, corner.toPx())
            drawPath(tank, glass)
            clipPath(tank) {
                if (isFilling && isMoving) for (i in 0 until 3) {
                    val fall = (time * 0.75f + i * 0.37f) % 1f
                    val x = size.width * (0.18f + 0.32f * i)
                    val y = fall * fall * (size.height * (1f - height) + 10.dp.toPx())
                    val r = (3.2f + i % 2).dp.toPx()
                    drawPath(Path().apply {
                        moveTo(x, y - r * 2.6f)
                        cubicTo(x + r * 0.4f, y - r * 1.4f, x + r, y - r * 0.6f, x + r, y)
                        cubicTo(x + r, y + r * 1.3f, x - r, y + r * 1.3f, x - r, y)
                        cubicTo(x - r, y - r * 0.6f, x - r * 0.4f, y - r * 1.4f, x, y - r * 2.6f)
                        close()
                    }, deep)
                }
                drawPath(surface(size, density, 2.1f), deep.copy(alpha = 0.32f))
                val front = surface(size, density, 0f)
                val top = size.height * (1f - height)
                drawPath(front, Brush.verticalGradient(listOf(deep, lerp(deep, Color(0xFF022C22), 0.45f)), top, size.height))
                drawPath(front, Color.White.copy(alpha = 0.4f), style = Stroke(1.5f.dp.toPx()))
                if (isMoving) clipPath(front) {
                    for (i in 0 until 7) {
                        val rise = (time * (0.10f + 0.025f * i) + i * 0.37f) % 1f
                        val at = Offset(size.width * ((i * 0.618f + 0.1f) % 1f) + 6.dp.toPx() * sin(time * 2f + i), size.height - rise * size.height * height)
                        drawCircle(Color.White.copy(alpha = 0.28f * (1f - rise)), (2f + i % 3 * 1.6f).dp.toPx(), at)
                    }
                }
            }
            glassRim(tank, 1f, isDark)
        },
        contentAlignment = Alignment.Center
    ) {
        words(MaterialTheme.colorScheme.onSurface, false)
        Box(
            Modifier.matchParentSize().clearAndSetSemantics { }.drawWithContent {
                val wet = surface(size, density, 0f)
                clipPath(body(size, corner.toPx())) { clipPath(wet) { this@drawWithContent.drawContent() } }
            },
            contentAlignment = Alignment.Center
        ) { words(Color.White, true) }
    }
}
