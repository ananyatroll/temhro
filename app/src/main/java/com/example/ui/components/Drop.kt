package com.example.ui.components

import kotlinx.coroutines.Job
import kotlin.math.exp
import com.example.ui.theme.ControlShape
import androidx.compose.ui.unit.toSize
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.isSpecified
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.geometry.isSpecified
import androidx.compose.ui.geometry.RoundRect
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.runtime.setValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.getValue
import androidx.compose.foundation.shape.CornerBasedShape
import androidx.compose.foundation.interaction.PressInteraction
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.clickable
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
 * With a smaller [corner] it rests as a button with straight sides, and [bulge] raises only the part of the edge near [finger], as far as [reach].
 */
internal fun dropPath(
    size: Size, margin: Float, swell: Float, pull: Offset, wave: Float, phase: Float,
    corner: Float = Float.MAX_VALUE, bulge: Float = 0f, finger: Offset = Offset.Zero, reach: Float = 1f, points: Int = 120
): Path {
    val radius = minOf(size.width / 2, size.height / 2, corner)
    val flatX = size.width / 2 - radius
    val flatY = size.height / 2 - radius
    val centre = Offset(margin + size.width / 2, margin + size.height / 2)
    val path = Path()
    val bend = radius * PI.toFloat() / 2 // the length of one round corner
    val length = 4 * bend + 4 * flatX + 4 * flatY
    for (i in 0 until points) {
        // Evenly along the edge: from the right end down its side, round a corner, along the bottom, and so on
        val way = length * i / points
        var left = way
        var turned = 0
        var straight = flatY
        while (left > 2 * straight + bend) { left -= 2 * straight + bend; turned++; straight = if (turned % 2 == 0) flatY else flatX }
        val along = minOf(left, 2 * straight)
        val angle = PI.toFloat() / 2 * (turned + if (bend > 0f) (left - along) / bend else 0f)
        val nx = cos(angle)
        val ny = sin(angle)
        val step = along - straight
        val base = when (turned) { 0 -> Offset(flatX, step); 1 -> Offset(-step, flatY); 2 -> Offset(-flatX, -step); else -> Offset(step, -flatY) }
        val toFinger = nx * pull.x + ny * pull.y
        val turn = 2 * PI.toFloat() * i / points
        // It is drawn out on the side of the finger and gets thinner on the other, as if there were only so much water
        val near = if (bulge == 0f) 0f else {
            val dx = centre.x + base.x + nx * radius - margin - finger.x
            val dy = centre.y + base.y + ny * radius - margin - finger.y
            bulge * exp(-(dx * dx + dy * dy) / (reach * reach))
        }
        val out = swell + near + (if (toFinger > 0) toFinger else toFinger * 0.35f) + wave * (sin(3 * turn + phase) + 0.5f * sin(5 * turn - 1.4f * phase))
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

/** How the water of one button moves. [most] is how far a finger can draw it out. */
@Stable
internal class Water(private val scope: CoroutineScope, private val density: Density, private val most: Dp = 11.dp) {
    val press = Animatable(0f)
    val pull = Animatable(Offset.Zero, Offset.VectorConverter)
    private val calm = Animatable(1f) // 0 right after a splash
    val spread = Animatable(0f)
    val ink = Animatable(0f)
    var touched = Offset.Zero // where the finger came down
    var finger by mutableStateOf(Offset.Unspecified)
    private var pressing: Job? = null
    private var releasing: Job? = null

    fun shape(): Shape = with(density) {
        val left = 1f - calm.value
        DropShape(press.value * 3.dp.toPx(), pull.value, left * left * 2.2f.dp.toPx(), calm.value * 16f)
    }

    /** The edge of a button of this [size] that rests with round corners, [inset] away from its bounds. */
    fun edge(size: Size, corner: Float, inset: Float): Path = with(density) {
        val left = 1f - calm.value
        if (press.value == 0f && left == 0f && pull.value == Offset.Zero) return Path().apply {
            addRoundRect(RoundRect(inset, inset, size.width - inset, size.height - inset, CornerRadius((corner - inset).coerceAtLeast(0f))))
        }
        val at = if (finger.isSpecified) finger else Offset(size.width / 2, size.height / 2)
        dropPath(
            size, 0f, press.value * 1.5f.dp.toPx() - inset, pull.value, left * left * 1.4f.dp.toPx(), calm.value * 16f,
            corner, press.value * 4.dp.toPx(), at, 40.dp.toPx(), (2 * (size.width + size.height) / 3.dp.toPx()).toInt().coerceIn(96, 300)
        )
    }

    /** The finger draws the drop after it, always a little less than it moves itself. */
    fun follow(finger: Offset, size: Size) {
        this.finger = finger
        val away = finger - Offset(size.width / 2, size.height / 2)
        val distance = away.getDistance()
        val goal = if (distance == 0f) Offset.Zero else away / distance * (with(density) { most.toPx() } * distance / (distance + minOf(size.width, size.height) / 2))
        scope.launch { pull.animateTo(goal, spring(0.7f, 700f)) }
    }

    fun splash() { scope.launch { calm.snapTo(0f); calm.animateTo(1f, tween(1_000, easing = LinearOutSlowInEasing)) } }

    fun down(at: Offset, size: Size, pulls: Boolean = true) {
        releasing?.cancel()
        touched = at
        finger = at
        splash()
        if (pulls) follow(at, size)
        pressing = scope.launch { press.animateTo(1f, tween(110)) }
        scope.launch { ink.snapTo(1f); spread.snapTo(0.1f); spread.animateTo(1f, tween(380, easing = FastOutSlowInEasing)) }
    }

    fun up() {
        val before = pressing
        releasing = scope.launch {
            before?.join() // even the quickest tap is seen all the way
            splash()
            launch { pull.animateTo(Offset.Zero, spring(0.28f, 320f)) }
            launch { press.animateTo(0f, spring(0.3f, 380f)) }
            launch { ink.animateTo(0f, tween(360)) }
        }
    }
}

/** What lies on a drop moves with it already, and must not be a second drop. */
private val LocalInWater = staticCompositionLocalOf { false }

/**
 * The body of a button, of water: it rises under the finger, is drawn after it and wobbles back. It takes the place of a background and a border.
 * It moves only when [source] says that the button is pressed, so a finger that starts to scroll leaves it alone.
 * A [bare] one is seen only while it is touched. [light] is how strongly it shines like glass, [rim] is the light along its edge.
 * [paint] is for a face that is more than one colour.
 */
@Composable
fun Modifier.water(
    source: InteractionSource, face: Color, edge: Color = Color.Unspecified, shape: CornerBasedShape = ControlShape, line: Dp = 1.dp, ink: Color = MaterialTheme.colorScheme.onSurface,
    light: Float = 0f, rim: Float = 0f, bare: Boolean = false, taps: Boolean = false, paint: (DrawScope.(Path) -> Unit)? = null
): Modifier {
    if (LocalInWater.current) return this
    val scope = rememberCoroutineScope()
    val density = LocalDensity.current
    val view = LocalView.current
    val isDark = isDarkSurface
    val water = remember(density) { Water(scope, density, 6.dp) }
    val place = remember { arrayOf(Size.Zero) }
    LaunchedEffect(source, water) {
        source.interactions.collect {
            when (it) {
                is PressInteraction.Press -> {
                    if (taps) Effects.play(view, Effect.Tap)
                    water.down(if (water.finger.isSpecified) water.finger else it.pressPosition, place[0])
                }
                is PressInteraction.Release, is PressInteraction.Cancel -> water.up()
            }
        }
    }
    return pointerInput(water) {
        awaitEachGesture {
            val down = awaitFirstDown(requireUnconsumed = false, pass = PointerEventPass.Initial)
            water.finger = down.position
            while (true) {
                val finger = awaitPointerEvent(PointerEventPass.Initial).changes.firstOrNull { it.id == down.id } ?: break
                if (!finger.pressed) break
                if (water.press.targetValue == 1f) water.follow(finger.position, place[0])
            }
        }
    }.onSizeChanged { place[0] = it.toSize() }.drawBehind {
        val seen = if (bare) water.press.value.coerceIn(0f, 1f) else 1f
        if (seen == 0f) return@drawBehind
        val corner = shape.topStart.toPx(size, this)
        val body = water.edge(size, corner, 0f)
        if (paint != null) paint(body) else drawPath(body, face, alpha = seen)
        if (light > 0f) drawPath(body, Brush.verticalGradient(listOf(Color.White.copy(alpha = (if (isDark) 0.10f else 0.45f) * light * seen), Color.Transparent), endY = minOf(size.height * 0.5f, 72.dp.toPx())))
        val wet = water.ink.value
        if (wet > 0f) clipPath(body) { drawPath(liquidPath(Path(), water.touched, size, water.spread.value), ink.copy(alpha = 0.14f * wet * seen)) }
        if (rim > 0f) {
            val bright = Color.White.copy(alpha = (if (isDark) 0.55f else 1f) * rim * seen)
            val faint = if (isDark) Color.White.copy(alpha = 0.10f * rim * seen) else Color(0xFF94A3B8).copy(alpha = 0.35f * rim * seen)
            drawPath(body, Brush.linearGradient(0f to bright, 0.3f to faint, 0.7f to faint, 1f to bright, start = Offset.Zero, end = Offset(size.width, size.height)), style = Stroke(1.5f.dp.toPx()))
        }
        if (edge.isSpecified) drawPath(water.edge(size, corner, line.toPx() / 2), edge.copy(alpha = edge.alpha * seen), style = Stroke(line.toPx()))
    }.graphicsLayer {
        translationX = water.pull.value.x * 0.6f
        translationY = water.pull.value.y * 0.6f
    }
}

/** The outline that says: this can be pressed. For everything that opens something and is not a filled button. */
@Composable
fun Modifier.waterButton(
    enabled: Boolean = true, face: Color = controlColor, edge: Color = if (enabled) controlLine else lineColor, shape: CornerBasedShape = ControlShape,
    bare: Boolean = false, light: Float = 1f, rim: Float = 0f, ink: Color = MaterialTheme.colorScheme.onSurface, label: String? = null, role: Role = Role.Button, onClick: () -> Unit
): Modifier {
    val source = remember { MutableInteractionSource() }
    return focusRing(shape).water(source, face, edge, shape, ink = ink, light = light, rim = rim, bare = bare).clickable(source, null, enabled, onClickLabel = label, role = role, onClick = onClick)
}

/** A drop that light words and dark words can both be read on. */
internal fun glassUnder(ink: Color): Color = if (ink.luminance() > 0.5f) Color.White.copy(alpha = 0.14f) else Color.White.copy(alpha = 0.76f)

/** Nothing but the words until it is touched: then a drop of glass lies under them. */
@Composable
fun Modifier.bareWater(shape: CornerBasedShape = ControlShape, label: String? = null, role: Role = Role.Button, onClick: () -> Unit): Modifier =
    waterButton(face = glassFill(isDarkSurface), edge = Color.Unspecified, shape = shape, bare = true, rim = 1f, label = label, role = role, onClick = onClick)

/** The drop shows the touch itself, so what lies on it does not have to. */
private object NoIndication : IndicationNodeFactory {
    override fun create(interactionSource: InteractionSource): DelegatableNode = object : Modifier.Node() {}
    override fun equals(other: Any?) = other === this
    override fun hashCode() = 1
}

/**
 * A round button or a pill that floats over a page as a drop of frosted glass. It swells under the finger, is drawn after it and wobbles back.
 * It also trembles when [news] changes, such as the number of the page. With something to slide on it, it must not follow the finger: [pulls].
 */
@Composable
fun Floating(modifier: Modifier = Modifier, enabled: Boolean = true, color: Color = Color.Unspecified, ink: Color = MaterialTheme.colorScheme.onSurface, news: Any? = null, pulls: Boolean = true, content: @Composable () -> Unit) {
    val scope = rememberCoroutineScope()
    val density = LocalDensity.current
    val view = LocalView.current
    val water = remember(density) { Water(scope, density) }
    val first = remember { news }
    LaunchedEffect(news) { if (news != first) water.splash() }
    val isDark = isDarkSurface
    val shade = if (isDark) Color(0xFF02110C) else Color(0xFF065F46)
    val isGlass = color == Color.Unspecified
    Box(
        modifier.pointerInput(enabled, water, pulls) {
            if (!enabled) return@pointerInput
            awaitEachGesture {
                val down = awaitFirstDown(requireUnconsumed = false, pass = PointerEventPass.Initial)
                val size = Size(size.width.toFloat(), size.height.toFloat())
                Effects.play(view, Effect.Tap)
                water.down(down.position, size, pulls)
                try {
                    while (true) {
                        val finger = awaitPointerEvent(PointerEventPass.Initial).changes.firstOrNull { it.id == down.id } ?: break
                        if (!finger.pressed) break
                        if (pulls) water.follow(finger.position, size)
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
                    val seen = water.ink.value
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
            WithoutRipple { CompositionLocalProvider(LocalContentColor provides ink, LocalIndication provides NoIndication, LocalInWater provides true, content = content) }
        }
    }
}

/** For what is drawn, which looks again at the water by itself in every frame. */
private class LiveShape(private val water: Water) : Shape {
    override fun createOutline(size: Size, layoutDirection: LayoutDirection, density: Density) = water.shape().createOutline(size, layoutDirection, density)
}
