package com.example.ui.components

import android.content.Context
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.VectorConverter
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.awaitEachGesture
import androidx.compose.foundation.gestures.awaitFirstDown
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.gestures.waitForUpOrCancellation
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.saveable.rememberSaveableStateHolder
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.graphics.CompositingStrategy
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.PointerEventPass
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.boundsInWindow
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import com.example.R
import kotlin.math.roundToInt
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

private val countingCourses = listOf(
    "math", "calculus", "algebra", "aptitude", "quantitative", "physics", "chemistry", "economics", "econometric", "statistic", "stata",
    "accounting", "financ", "cost", "operation research", "operations research", "investment", "insurance", "electrical", "mechanical"
)

/** Courses with something to work out get the calculator beside their notes, cards and questions. */
fun needsCalculator(courseName: String): Boolean = courseName.lowercase().let { name -> countingCourses.any { it in name } }

/** The calculator, one tap away on top of a page. The bubble can be put anywhere, rests at the nearest side and is half clear while nobody needs it. */
@Composable
fun MathBubble(label: String, modifier: Modifier = Modifier, content: @Composable (onClose: () -> Unit) -> Unit) {
    val context = LocalContext.current
    val store = remember { context.getSharedPreferences("calculator", Context.MODE_PRIVATE) }
    val scope = rememberCoroutineScope()
    val kept = rememberSaveableStateHolder()
    var isOpen by rememberSaveable { mutableStateOf(false) }
    var isTouched by remember { mutableStateOf(false) }
    var isAwake by remember { mutableStateOf(true) }
    var bounds by remember { mutableStateOf<Rect?>(null) }
    LaunchedEffect(isTouched, isOpen) { isAwake = true; if (!isTouched && !isOpen) { delay(2_000); isAwake = false } }
    val clear by animateFloatAsState(if (isAwake) 1f else 0.55f, tween(400), label = "bubble")

    BoxWithConstraints(modifier.fillMaxSize()) {
        val density = LocalDensity.current
        val room = with(density) { Offset((maxWidth - SIZE - GAP * 2).toPx().coerceAtLeast(1f), (maxHeight - SIZE - GAP * 2).toPx().coerceAtLeast(1f)) }
        fun home() = Offset(if (store.getBoolean("bubble_left", false)) 0f else room.x, room.y * store.getFloat("bubble_height", 0.72f))
        val place = remember(room) { Animatable(home(), Offset.VectorConverter) }
        Box(
            Modifier.offset { IntOffset((GAP.toPx() + place.value.x).roundToInt(), (GAP.toPx() + place.value.y).roundToInt()) }
                .onGloballyPositioned { bounds = it.boundsInWindow() }
                .tourSpot("math_bubble")
                .pointerInput(Unit) {
                    awaitEachGesture {
                        awaitFirstDown(requireUnconsumed = false, pass = PointerEventPass.Initial)
                        isTouched = true
                        waitForUpOrCancellation(PointerEventPass.Final)
                        isTouched = false
                    }
                }
                .pointerInput(room) {
                    fun rest() {
                        isTouched = false
                        val left = place.value.x < room.x / 2
                        val height = place.value.y.coerceIn(0f, room.y)
                        store.edit().putBoolean("bubble_left", left).putFloat("bubble_height", height / room.y).apply()
                        scope.launch { place.animateTo(Offset(if (left) 0f else room.x, height), spring(0.55f, 260f)) }
                    }
                    detectDragGestures(onDragStart = { isTouched = true }, onDragEnd = ::rest, onDragCancel = ::rest) { finger, move ->
                        finger.consume()
                        isTouched = true
                        scope.launch { place.snapTo(Offset((place.value.x + move.x).coerceIn(0f, room.x), (place.value.y + move.y).coerceIn(0f, room.y))) }
                    }
                }
                // Each part gets clearer by itself, so nothing outside the box is cut off
                .graphicsLayer { alpha = clear; compositingStrategy = CompositingStrategy.ModulateAlpha }
        ) {
            Floating {
                Box(
                    Modifier.size(SIZE).clip(CircleShape).clickable(role = Role.Button, onClickLabel = label) { TappedCard.bounds = bounds; isOpen = true }.testTag("math_bubble"),
                    contentAlignment = Alignment.Center
                ) { Image(painterResource(R.drawable.img_app_icon), contentDescription = label, modifier = Modifier.size(SIZE - 16.dp).clip(CircleShape)) }
            }
        }
    }
    // What was typed is still there when it is opened again
    if (isOpen) PopupCard(onDismiss = { isOpen = false }, growsFrom = remember { bounds }) {
        kept.SaveableStateProvider("calculator") { content(closing { isOpen = false }) }
    }
}

private val SIZE = 56.dp
private val GAP = 8.dp
