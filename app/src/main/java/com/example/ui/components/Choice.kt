package com.example.ui.components

import androidx.compose.runtime.setValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.geometry.isSpecified
import androidx.compose.ui.geometry.isFinite
import androidx.compose.ui.geometry.Offset
import androidx.compose.animation.core.FastOutSlowInEasing
import android.view.HapticFeedbackConstants
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.border
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.PressInteraction
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.selection.selectable
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.dp
import com.example.ui.theme.ControlShape
import com.example.ui.theme.isDarkSurface
import com.example.ui.theme.mutedText

/** The three colours of a choice: its face, the line around it, and the words. */
class ChoiceLook(val face: Color, val edge: Color, val ink: Color)

object ChoiceLooks {
    val idle: ChoiceLook
        @Composable get() = if (isDarkSurface) ChoiceLook(Color(0xFF1A2436).copy(alpha = 0.76f), Color.White.copy(alpha = 0.22f), MaterialTheme.colorScheme.onSurface)
            else ChoiceLook(Color.White.copy(alpha = 0.76f), Color(0xFF15233F).copy(alpha = 0.16f), MaterialTheme.colorScheme.onSurface)

    /** Ink, so that green and red are free to mean right and wrong. */
    val picked: ChoiceLook
        @Composable get() = if (isDarkSurface) ChoiceLook(Color(0xFFF1F5F9), Color(0xFFF1F5F9), Color(0xFF0B1120))
            else ChoiceLook(Color(0xFF15233F), Color(0xFF15233F), Color.White)

    val right = ChoiceLook(Color(0xFF047857), Color(0xFF065F46), Color.White)
    val wrong = ChoiceLook(Color(0xFFDC2626), Color(0xFF991B1B), Color.White)

    val off: ChoiceLook
        @Composable get() = ChoiceLook(Color.Transparent, lineColor, mutedText)
}

/**
 * A choice: clear glass until it is picked, then solid. It gives a little under the finger.
 * All the movement is drawing only, so nothing around it is laid out again.
 */
@Composable
fun ChoiceButton(
    selected: Boolean, tag: String, onClick: () -> Unit, modifier: Modifier = Modifier, look: ChoiceLook = if (selected) ChoiceLooks.picked else ChoiceLooks.idle,
    enabled: Boolean = true, role: Role = Role.RadioButton, content: @Composable () -> Unit
) {
    val source = remember { MutableInteractionSource() }
    val down = remember { Animatable(0f) }
    val pop = remember { Animatable(1f) }
    val view = LocalView.current
    val ink by animateColorAsState(look.ink, tween(160), label = "choiceInk")
    val edge by animateColorAsState(look.edge, tween(160), label = "choiceEdge")
    // The new colour runs over the old one from the finger, or runs off again
    val finger = remember { arrayOf(Offset.Unspecified) }
    val path = remember { Path() }
    var settled by remember { mutableStateOf(look.face) }
    val flow = remember { Animatable(1f) }
    LaunchedEffect(look.face) {
        if (settled == look.face) return@LaunchedEffect
        flow.snapTo(0f)
        flow.animateTo(1f, tween(360, easing = FastOutSlowInEasing))
        settled = look.face
    }

    LaunchedEffect(source) {
        // One after the other, so that even the quickest tap goes all the way down
        source.interactions.collect {
            when (it) {
                is PressInteraction.Press -> { finger[0] = it.pressPosition; down.animateTo(1f, tween(50)) }
                is PressInteraction.Release, is PressInteraction.Cancel -> down.animateTo(0f, spring(0.4f, 600f))
            }
        }
    }
    val wasSelected = remember { booleanArrayOf(selected) }
    LaunchedEffect(selected) {
        if (selected && !wasSelected[0]) {
            view.performHapticFeedback(HapticFeedbackConstants.KEYBOARD_TAP)
            pop.animateTo(1.03f, tween(80))
            pop.animateTo(1f, spring(0.4f, 700f))
        }
        wasSelected[0] = selected
    }

    Box(
        modifier.focusRing().graphicsLayer { scaleX = pop.value + down.value * 0.01f; scaleY = pop.value - down.value * 0.06f }.clip(ControlShape)
            .drawBehind {
                val before = settled
                if (before == look.face) { drawRect(look.face); return@drawBehind }
                val from = finger[0].takeIf { it.isSpecified && it.isFinite } ?: Offset(size.width / 2, size.height / 2)
                val runsOn = look.face.alpha == 1f
                drawRect(if (runsOn) before else look.face)
                drawPath(liquidPath(path, from, size, if (runsOn) flow.value else 1f - flow.value), if (runsOn) look.face else before)
            }
            .border(if (selected) 2.dp else 1.dp, edge, ControlShape)
            .selectable(selected, source, null, enabled = enabled, role = role, onClick = onClick).testTag(tag),
        contentAlignment = Alignment.Center, propagateMinConstraints = true
    ) { CompositionLocalProvider(LocalContentColor provides ink) { content() } }
}
