package com.example.ui.components

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathMeasure
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.LiveRegionMode
import androidx.compose.ui.semantics.liveRegion
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.ui.ActivationState
import com.example.ui.TranslationManager
import com.example.ui.theme.EmeraldButton
import com.example.ui.theme.EmeraldPrimary
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

/** A circle that fills with a small bounce, then a tick that draws itself. */
@Composable
fun AnimatedCheck(modifier: Modifier = Modifier, size: Dp = 112.dp) {
    val ring = remember { Animatable(0f) }
    val disc = remember { Animatable(0f) }
    val tick = remember { Animatable(0f) }
    LaunchedEffect(Unit) {
        ring.animateTo(1f, tween(350, easing = FastOutSlowInEasing))
        launch { disc.animateTo(1f, spring(dampingRatio = 0.5f, stiffness = Spring.StiffnessMediumLow)) }
        delay(120)
        tick.animateTo(1f, tween(320, easing = FastOutSlowInEasing))
    }
    val path = remember { Path() }
    val drawn = remember { Path() }
    val measure = remember { PathMeasure() }
    Canvas(modifier.size(size)) {
        val side = this.size.minDimension
        val line = side * 0.06f
        drawCircle(EmeraldPrimary.copy(alpha = 0.18f), radius = side / 2f * disc.value)
        drawArc(
            color = EmeraldPrimary,
            startAngle = -90f,
            sweepAngle = 360f * ring.value,
            useCenter = false,
            topLeft = Offset(side * 0.1f, side * 0.1f),
            size = Size(side * 0.8f, side * 0.8f),
            style = Stroke(line, cap = StrokeCap.Round)
        )
        drawCircle(EmeraldButton, radius = side * 0.4f * disc.value)
        if (tick.value > 0f) {
            path.reset()
            path.moveTo(side * 0.33f, side * 0.51f)
            path.lineTo(side * 0.45f, side * 0.63f)
            path.lineTo(side * 0.68f, side * 0.38f)
            measure.setPath(path, false)
            drawn.reset()
            measure.getSegment(0f, measure.length * tick.value, drawn, true)
            drawPath(drawn, Color.White, style = Stroke(line * 1.3f, cap = StrokeCap.Round, join = StrokeJoin.Round))
        }
    }
}

@Composable
private fun CheckingRing(size: Dp = 112.dp) {
    val transition = rememberInfiniteTransition(label = "checking")
    val angle by transition.animateFloat(
        0f, 360f, infiniteRepeatable(tween(1000, easing = LinearEasing), RepeatMode.Restart), label = "angle"
    )
    Canvas(Modifier.size(size)) {
        val side = this.size.minDimension
        val stroke = Stroke(side * 0.06f, cap = StrokeCap.Round)
        val topLeft = Offset(side * 0.1f, side * 0.1f)
        val arc = Size(side * 0.8f, side * 0.8f)
        drawArc(Color(0xFF334155), 0f, 360f, false, topLeft, arc, style = stroke)
        drawArc(EmeraldPrimary, angle, 90f, false, topLeft, arc, style = stroke)
    }
}

/**
 * The full-screen moment after "Activate": a turning ring while the code is checked,
 * then a tick, confetti and a small receipt. Also used when the free trial starts.
 */
@Composable
fun ActivationOverlay(state: ActivationState?, currentLang: String, onDone: () -> Unit) {
    if (state == null) return
    fun t(key: String) = TranslationManager.get(key, currentLang)
    val checking = state is ActivationState.Checking
    BackHandler { if (!checking) onDone() }

    BoxWithConstraints(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF0F172A))
            .pointerInput(Unit) { detectTapGestures { } } // nothing behind can be pressed
            .testTag("activation_overlay"),
        contentAlignment = Alignment.TopCenter
    ) {
        Column(
            modifier = Modifier
                .widthIn(max = 420.dp)
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                // Same place for the ring and the tick, so one turns into the other without a jump
                .padding(start = 24.dp, end = 24.dp, bottom = 24.dp, top = this@BoxWithConstraints.maxHeight * 0.2f),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            if (checking) {
                CheckingRing()
                OverlayTexts(t("activation_checking"), t("activation_checking_hint"))
            } else {
                SuccessContent(state, ::t, onDone)
            }
        }
    }
}

@Composable
private fun OverlayTexts(title: String, message: String) {
    Column(
        modifier = Modifier.padding(top = 28.dp).semantics { liveRegion = LiveRegionMode.Polite },
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            title,
            style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.Bold),
            color = Color.White,
            textAlign = TextAlign.Center
        )
        Spacer(Modifier.height(8.dp))
        Text(message, style = MaterialTheme.typography.bodyMedium, color = Color(0xFFCBD5E1), textAlign = TextAlign.Center)
    }
}

@Composable
private fun SuccessContent(state: ActivationState, t: (String) -> String, onDone: () -> Unit) {
    val haptics = LocalHapticFeedback.current
    val details = remember { Animatable(0f) }
    LaunchedEffect(Unit) {
        delay(550)
        haptics.performHapticFeedback(HapticFeedbackType.LongPress)
        details.animateTo(1f, tween(350, easing = FastOutSlowInEasing))
    }
    Box(contentAlignment = Alignment.Center) {
        CompletionParticleEffect(Modifier.matchParentSize(), particleCount = 70)
        AnimatedCheck()
    }
    Box(Modifier.graphicsLayer { alpha = details.value; translationY = (1f - details.value) * 24.dp.toPx() }) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            val unlocked = state as? ActivationState.Unlocked
            if (unlocked != null) {
                OverlayTexts(t("activation_success_title"), t("activation_success_desc"))
                Surface(
                    color = Color(0xFF1E293B),
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier.fillMaxWidth().padding(top = 24.dp)
                ) {
                    Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        unlocked.packageName?.let { ReceiptRow(t("activation_package"), it) }
                        ReceiptRow(t("phone_number_label"), unlocked.phone)
                    }
                }
            } else {
                OverlayTexts(t("trial_started_title"), t("trial_started_desc"))
            }
            Button(
                onClick = onDone,
                colors = ButtonDefaults.buttonColors(containerColor = EmeraldButton, contentColor = Color.White),
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier
                    .padding(top = 28.dp)
                    .fillMaxWidth()
                    .heightIn(min = 52.dp)
                    .testTag("activation_done")
            ) {
                Text(t("activation_start"), style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold))
            }
        }
    }
}

@Composable
private fun ReceiptRow(label: String, value: String) {
    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(16.dp)) {
        Text(label, style = MaterialTheme.typography.bodyMedium, color = Color(0xFF94A3B8), modifier = Modifier.weight(0.45f))
        Text(
            value,
            style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold),
            color = Color.White,
            textAlign = TextAlign.End,
            modifier = Modifier.weight(0.55f)
        )
    }
}

/** A short "done" card that goes away by itself: lesson completed, name saved. */
@Composable
fun SuccessMessage(messageKey: String?, currentLang: String, onShown: () -> Unit) {
    // Keep the last text while the card fades out
    var lastKey by remember { mutableStateOf("") }
    LaunchedEffect(messageKey) {
        if (messageKey != null) {
            lastKey = messageKey
            delay(1800)
            onShown()
        }
    }
    Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        AnimatedVisibility(
            visible = messageKey != null,
            enter = fadeIn() + scaleIn(initialScale = 0.85f),
            exit = fadeOut() + scaleOut(targetScale = 0.95f)
        ) {
            Surface(
                color = Color(0xFF0F172A),
                shape = RoundedCornerShape(20.dp),
                shadowElevation = 12.dp,
                modifier = Modifier.testTag("success_message")
            ) {
                Column(
                    Modifier.padding(horizontal = 32.dp, vertical = 24.dp).semantics { liveRegion = LiveRegionMode.Polite },
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    AnimatedCheck(size = 72.dp)
                    Spacer(Modifier.height(12.dp))
                    Text(
                        TranslationManager.get(messageKey ?: lastKey, currentLang),
                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                        color = Color.White,
                        textAlign = TextAlign.Center
                    )
                }
            }
        }
    }
}
