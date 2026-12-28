package com.example.ui.components

import androidx.compose.ui.layout.positionOnScreen
import com.example.ui.theme.CONTROL_CORNER
import androidx.compose.ui.layout.onPlaced
import androidx.compose.ui.graphics.drawscope.clipPath
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.material3.LocalContentColor
import androidx.compose.foundation.layout.Box
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.EnterExitState
import android.os.SystemClock
import androidx.compose.animation.core.Spring
import com.example.ui.theme.PopupBgDark
import androidx.compose.animation.core.spring
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.LiveRegionMode
import androidx.compose.ui.semantics.liveRegion
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.ui.UndoOffer
import com.example.ui.theme.TextLight
import kotlinx.coroutines.delay

/** How things flow: they start quickly, slow down softly, and never pass the place where they stop. */
private fun <T> flow() = spring<T>(Spring.DampingRatioNoBouncy, 420f)

/** A new page pours out of the button that opened it, and without one it comes in with the tide. */
@Composable
fun Modifier.pageEnters(): Modifier {
    val shown = remember { Animatable(0f) }
    val button = remember { lastPageOpened = SystemClock.uptimeMillis(); TappedCard.recent() }
    var place by remember { mutableStateOf(Offset.Zero) }
    LaunchedEffect(Unit) { shown.animateTo(1f, tween(560, easing = FastOutSlowInEasing)) }
    return onPlaced { if (shown.value < 1f) place = it.positionOnScreen() }.drawWithContent {
        val come = shown.value
        if (come >= 1f) { drawContent(); return@drawWithContent }
        if (come <= 0f) return@drawWithContent
        val wet = if (button != null) wavePath(button.center - place, size, come, 14.dp.toPx()) else tidePath(size, come, true, 28.dp.toPx())
        clipPath(wet) { this@drawWithContent.drawContent() }
        foam(wet, 1f - come)
    }
}

/** Going back: the page that was covered comes in with the tide from the left. While a whole page [hides] it, it is not drawn at all. */
@Composable
fun Modifier.returnsFromLeft(isCovered: Boolean, hides: Boolean = false): Modifier {
    val back = remember { Animatable(1f) }
    var wasCovered by remember { mutableStateOf(false) }
    var isHidden by remember { mutableStateOf(false) }
    LaunchedEffect(hides) {
        if (hides) delay(600) // until the page on top has come in
        isHidden = hides
    }
    LaunchedEffect(isCovered) {
        if (wasCovered && !isCovered) {
            back.snapTo(0f)
            back.animateTo(1f, tween(460, easing = FastOutSlowInEasing))
        }
        wasCovered = isCovered
    }
    return graphicsLayer { alpha = if (isHidden && hides) 0f else 1f }.tide({ back.value }, { false }, isNew = true)
}

private var lastPageOpened = 0L

/** The cards that are there when a page opens settle into their places. Those that come later, while scrolling, just stand there. */
@Composable
fun Modifier.floatsIn(): Modifier {
    val away = remember { Animatable(if (SystemClock.uptimeMillis() - lastPageOpened < 350) 1f else 0f) }
    LaunchedEffect(Unit) { if (away.value > 0f) away.animateTo(0f, flow()) }
    return graphicsLayer {
        translationY = away.value * 28.dp.toPx()
        scaleX = 1f - 0.05f * away.value
        scaleY = scaleX
    }
}

/** Steps inside a page: the next one comes in with a tide from the right, the one before from the left. */
@Composable
fun <T> StepSlider(step: T, position: (T) -> Int, modifier: Modifier = Modifier, content: @Composable (T) -> Unit) {
    val goesOn = remember { booleanArrayOf(true) }
    AnimatedContent(
        targetState = step,
        contentKey = position,
        transitionSpec = {
            goesOn[0] = position(targetState) >= position(initialState)
            // The tide does it all; these only keep the old step until it is covered
            fadeIn(tween(STEP), 0.99f) togetherWith fadeOut(tween(STEP), 0.99f)
        },
        label = "step", modifier = modifier
    ) { shown ->
        val come by transition.animateFloat({ tween(STEP, easing = FastOutSlowInEasing) }, label = "tide") { if (it == EnterExitState.Visible) 1f else 0f }
        val isNew = transition.targetState == EnterExitState.Visible
        Box(
            Modifier.tide({ if (isNew) come else 1f - come }, { goesOn[0] }, isNew)
                .graphicsLayer { translationX = (1f - come) * (if (isNew == goesOn[0]) 40.dp.toPx() else -40.dp.toPx()) },
            propagateMinConstraints = true
        ) { content(shown) }
    }
}

private const val STEP = 480

/** Opens like a blind of water, from the top down, and pushes what is below it aside. */
@Composable
fun Reveal(isOpen: Boolean, modifier: Modifier = Modifier, content: @Composable () -> Unit) {
    AnimatedVisibility(isOpen, modifier, enter = expandVertically(spring(0.8f, 420f), Alignment.Top) + fadeIn(tween(120)), exit = shrinkVertically(flow(), Alignment.Top) + fadeOut(tween(160))) {
        val come by transition.animateFloat({ spring(Spring.DampingRatioNoBouncy, 380f) }, label = "blind") { if (it == EnterExitState.Visible) 1f else 0f }
        Box(Modifier.wavyEnd { come }, propagateMinConstraints = true) { content() }
    }
}

private var hasHopped = false

/** The logo greets once when the app opens, and never again. */
@Composable
fun Modifier.hopsOnOpen(): Modifier {
    val height = remember { Animatable(0f) }
    LaunchedEffect(Unit) {
        if (hasHopped) return@LaunchedEffect
        hasHopped = true
        delay(400)
        height.animateTo(1f, tween(140, easing = FastOutSlowInEasing))
        height.animateTo(0f, spring(0.45f, 600f))
    }
    return graphicsLayer { translationY = -height.value * 8.dp.toPx() }
}

/** A popup ran into this button: it swells from the water and wobbles out. Only drawn, so nothing beside it moves. */
@Composable
fun Modifier.catchesWater(isOut: Boolean): Modifier {
    val swell = remember { Animatable(0f) }
    var wasOut by remember { mutableStateOf(isOut) }
    LaunchedEffect(isOut) {
        if (wasOut && !isOut) swell.animateTo(0f, spring(0.32f, 420f), initialVelocity = 9f)
        wasOut = isOut
    }
    return graphicsLayer { scaleX = 1f + swell.value; scaleY = 1f + swell.value * 0.6f }
}

/** Something was removed. For five seconds it can still come back to its place. */
@Composable
fun UndoBar(offer: UndoOffer?, t: (String) -> String, onUndo: () -> Unit, onExpire: (UndoOffer) -> Unit, modifier: Modifier = Modifier) {
    var last by remember { mutableStateOf(offer) }
    LaunchedEffect(offer) {
        if (offer != null) {
            last = offer
            delay(5000)
            onExpire(offer)
        }
    }
    AnimatedVisibility(offer != null, modifier, enter = slideInVertically(spring(0.7f, 380f)) { it } + fadeIn(), exit = slideOutVertically { it } + fadeOut()) {
        CompositionLocalProvider(LocalContentColor provides TextLight) {
            Row(Modifier.padding(16.dp).fillMaxWidth().testTag("undo_bar").then(poured(PopupBgDark, CONTROL_CORNER)).heightIn(min = 56.dp).padding(start = 16.dp, end = 8.dp), verticalAlignment = Alignment.CenterVertically) {
                Text(
                    t(last?.messageKey ?: "undo_deleted"), style = MaterialTheme.typography.bodyLarge,
                    modifier = Modifier.weight(1f).semantics { liveRegion = LiveRegionMode.Polite }
                )
                WaterButton(onUndo, Modifier.testTag("undo"), face = Color.Transparent, edge = Color(0xFF6EE7B7), ink = Color(0xFF6EE7B7), light = 0f) {
                    Text(t("btn_undo"), style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold), color = Color(0xFF6EE7B7))
                }
            }
        }
    }
}
