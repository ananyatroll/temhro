package com.example.ui.components

import androidx.compose.ui.graphics.CompositingStrategy
import android.os.SystemClock
import androidx.compose.foundation.BorderStroke
import androidx.compose.animation.scaleOut
import androidx.compose.animation.scaleIn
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
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.slideOutVertically
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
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
import com.example.ui.theme.ControlShape
import com.example.ui.theme.TextLight
import kotlinx.coroutines.delay

/** How things flow: they start quickly, slow down softly, and never pass the place where they stop. */
private fun <T> flow() = spring<T>(Spring.DampingRatioNoBouncy, 420f)

/** A new page flows in from the right and grows to its size. */
@Composable
fun Modifier.pageEnters(): Modifier {
    val shown = remember { Animatable(0f) }
    remember { lastPageOpened = SystemClock.uptimeMillis() }
    LaunchedEffect(Unit) { shown.animateTo(1f, flow()) }
    return graphicsLayer {
        translationX = (1f - shown.value) * size.width * 0.24f
        scaleX = 0.95f + 0.05f * shown.value
        scaleY = scaleX
        alpha = (shown.value * 1.6f).coerceIn(0f, 1f)
        compositingStrategy = CompositingStrategy.ModulateAlpha // no second copy of the whole page while it moves
    }
}

/** Going back: the page that was covered comes in from the left. While a whole page [hides] it, it is not drawn at all. */
@Composable
fun Modifier.returnsFromLeft(isCovered: Boolean, hides: Boolean = false): Modifier {
    val shift = remember { Animatable(0f) }
    var wasCovered by remember { mutableStateOf(false) }
    var isHidden by remember { mutableStateOf(false) }
    LaunchedEffect(hides) {
        if (hides) delay(600) // until the page on top has come in
        isHidden = hides
    }
    LaunchedEffect(isCovered) {
        if (wasCovered && !isCovered) {
            shift.snapTo(-0.12f)
            shift.animateTo(0f, flow())
        }
        wasCovered = isCovered
    }
    return graphicsLayer {
        translationX = shift.value * size.width
        alpha = if (isHidden && hides) 0f else 1f
    }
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

/** Steps inside a page: the next one comes from the right, the one before from the left. */
@Composable
fun <T> StepSlider(step: T, position: (T) -> Int, modifier: Modifier = Modifier, content: @Composable (T) -> Unit) {
    AnimatedContent(
        targetState = step,
        contentKey = position,
        transitionSpec = {
            val direction = if (position(targetState) >= position(initialState)) 1 else -1
            (slideInHorizontally(flow()) { direction * it / 4 } + fadeIn(tween(180)) + scaleIn(flow(), 0.96f)) togetherWith (slideOutHorizontally(flow()) { -direction * it / 4 } + fadeOut(tween(110)) + scaleOut(flow(), 0.96f))
        },
        label = "step", modifier = modifier
    ) { content(it) }
}

/** Opens like a blind, from the top down, and pushes what is below it aside. */
@Composable
fun Reveal(isOpen: Boolean, modifier: Modifier = Modifier, content: @Composable () -> Unit) {
    AnimatedVisibility(isOpen, modifier, enter = expandVertically(spring(0.8f, 420f)) + fadeIn(tween(160)), exit = shrinkVertically(flow()) + fadeOut(tween(100))) { content() }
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
        Surface(shape = ControlShape, color = PopupBgDark, contentColor = TextLight, modifier = Modifier.padding(16.dp).fillMaxWidth().testTag("undo_bar")) {
            Row(Modifier.heightIn(min = 56.dp).padding(start = 16.dp, end = 8.dp), verticalAlignment = Alignment.CenterVertically) {
                Text(
                    t(last?.messageKey ?: "undo_deleted"), style = MaterialTheme.typography.bodyLarge,
                    modifier = Modifier.weight(1f).semantics { liveRegion = LiveRegionMode.Polite }
                )
                TextButton(onClick = onUndo, shape = ControlShape, border = BorderStroke(1.dp, Color(0xFF6EE7B7)), modifier = Modifier.heightIn(min = 48.dp).testTag("undo")) {
                    Text(t("btn_undo"), style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold), color = Color(0xFF6EE7B7))
                }
            }
        }
    }
}
