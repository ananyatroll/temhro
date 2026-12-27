package com.example.ui.components

import androidx.compose.animation.core.animate
import androidx.compose.animation.core.spring
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.TransformOrigin
import androidx.compose.ui.graphics.drawscope.clipRect
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.nestedscroll.NestedScrollConnection
import androidx.compose.ui.input.nestedscroll.NestedScrollSource
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.input.pointer.PointerEventPass
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.Velocity
import androidx.compose.ui.unit.dp
import kotlin.math.abs
import kotlin.math.sign
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.launch

/** What the finger still wants when a page is at its end. The further it is pulled, the harder it gets; let go, it swings back like jelly. */
internal class Bounce(private val scope: CoroutineScope, private val isUpright: Boolean, private val most: Float) : NestedScrollConnection {
    var away by mutableFloatStateOf(0f)
        private set
    private var swing: Job? = null

    /** A page also scrolls by itself, to a field that is typed in. That must stop at the end, so only a finger can pull. */
    var isHeld = false
        set(value) {
            field = value
            if (!value && away != 0f) swingBack(0f)
        }

    private fun swingBack(speed: Float) {
        swing?.cancel()
        swing = scope.launch { animate(away, 0f, speed, spring(0.32f, 260f, 0.5f)) { value, _ -> away = value.coerceIn(-most, most) } }
    }

    private fun Offset.along() = if (isUpright) y else x
    private fun along(way: Float) = if (isUpright) Offset(0f, way) else Offset(way, 0f)

    override fun onPreScroll(available: Offset, source: NestedScrollSource): Offset {
        val way = available.along()
        if (!isHeld || source != NestedScrollSource.UserInput || away == 0f || way == 0f) return Offset.Zero
        swing?.cancel()
        if (sign(way) == sign(away)) return Offset.Zero
        // First back to the edge, and only what is left scrolls the page
        val before = away
        away = if (abs(way) >= abs(away)) 0f else away + way
        return along(away - before)
    }

    override fun onPostScroll(consumed: Offset, available: Offset, source: NestedScrollSource): Offset {
        val way = available.along()
        if (!isHeld || source != NestedScrollSource.UserInput || way == 0f) return Offset.Zero
        swing?.cancel()
        away += way * 0.5f * (1f - abs(away) / most).coerceIn(0f, 1f)
        return along(way)
    }

    override suspend fun onPostFling(consumed: Velocity, available: Velocity): Velocity {
        val speed = if (isUpright) available.y else available.x
        if (away == 0f && abs(speed) < 50f) return Velocity.Zero
        swingBack((speed * 0.35f).coerceIn(-most * 9f, most * 9f)) // a page that runs into its end is pushed on a little and thrown back
        return if (isUpright) Velocity(0f, available.y) else Velocity(available.x, 0f)
    }
}

/** Goes right before what scrolls. It is drawn out like water, and thinner in the other direction, when it is pulled past its end. */
@Composable
fun Modifier.bounces(isUpright: Boolean = true): Modifier {
    val scope = rememberCoroutineScope()
    val most = with(LocalDensity.current) { (if (isUpright) 150.dp else 90.dp).toPx() }
    val bounce = remember(isUpright, most) { Bounce(scope, isUpright, most) }
    return nestedScroll(bounce).pointerInput(bounce) {
        awaitPointerEventScope {
            try {
                while (true) {
                    val isHeld = awaitPointerEvent(PointerEventPass.Initial).changes.any { it.pressed }
                    if (isHeld != bounce.isHeld) bounce.isHeld = isHeld
                }
            } finally {
                bounce.isHeld = false
            }
        }
    }.drawWithContent {
        // Only what is pulled out over the end of the page is cut off, not the shadows at its sides
        if (bounce.away == 0f) drawContent()
        else if (isUpright) clipRect(-size.width, 0f, 2 * size.width, size.height) { this@drawWithContent.drawContent() }
        else clipRect(0f, -size.height, size.width, 2 * size.height) { this@drawWithContent.drawContent() }
    }.graphicsLayer {
        val away = bounce.away
        if (away == 0f) return@graphicsLayer
        val length = if (isUpright) size.height else size.width
        if (length <= 0f) return@graphicsLayer
        val longer = 1f + (away / length * 0.45f).let(::abs).coerceAtMost(0.12f)
        val thinner = 1f - (longer - 1f) * 0.3f
        transformOrigin = if (isUpright) TransformOrigin(0.5f, if (away > 0f) 0f else 1f) else TransformOrigin(if (away > 0f) 0f else 1f, 0.5f)
        if (isUpright) { translationY = away * 0.55f; scaleY = longer; scaleX = thinner } else { translationX = away * 0.55f; scaleX = longer; scaleY = thinner }
    }
}

/** The list of every page: it [bounces]. */
@Composable
fun WaterList(
    modifier: Modifier = Modifier, state: LazyListState = rememberLazyListState(), contentPadding: PaddingValues = PaddingValues(),
    verticalArrangement: Arrangement.Vertical = Arrangement.Top, horizontalAlignment: Alignment.Horizontal = Alignment.Start, content: LazyListScope.() -> Unit
) = LazyColumn(modifier.bounces(), state, contentPadding, verticalArrangement = verticalArrangement, horizontalAlignment = horizontalAlignment, content = content)
