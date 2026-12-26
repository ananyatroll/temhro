package com.example.ui.components

import com.example.ui.theme.CONTROL_CORNER
import android.view.HapticFeedbackConstants
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.border
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.PressInteraction
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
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
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import com.example.ui.theme.ControlShape
import com.example.ui.theme.isDarkSurface
import com.example.ui.theme.mutedText
import kotlin.math.roundToInt

/** The three colours of a choice: its face, the edge it stands on, and the words. */
class ChoiceLook(val face: Color, val edge: Color, val ink: Color)

object ChoiceLooks {
    val idle: ChoiceLook
        @Composable get() = if (isDarkSurface) ChoiceLook(Color(0xFF1F2B40), Color(0xFF46556E), MaterialTheme.colorScheme.onSurface)
            else ChoiceLook(Color.White, Color(0xFFCBD5E1), MaterialTheme.colorScheme.onSurface)

    /** Indigo, so that green is free to mean a right answer. */
    val picked: ChoiceLook
        @Composable get() = if (isDarkSurface) ChoiceLook(Color(0xFF312E81), Color(0xFF818CF8), Color(0xFFE0E7FF))
            else ChoiceLook(Color(0xFFE0E7FF), Color(0xFF4F46E5), Color(0xFF3730A3))

    val right = ChoiceLook(Color(0xFF047857), Color(0xFF065F46), Color.White)
    val wrong = ChoiceLook(Color(0xFFDC2626), Color(0xFF991B1B), Color.White)

    val off: ChoiceLook
        @Composable get() = ChoiceLook(Color.Transparent, lineColor, mutedText)
}

private val EDGE = 4.dp

/**
 * A choice that stands on a thick edge like a key. It goes down under the finger and pops up when it is chosen.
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
    val face by animateColorAsState(look.face, tween(120), label = "choiceFace")
    val edge by animateColorAsState(look.edge, tween(120), label = "choiceEdge")

    LaunchedEffect(source) {
        // One after the other, so that even the quickest tap goes all the way down
        source.interactions.collect {
            when (it) {
                is PressInteraction.Press -> down.animateTo(1f, tween(50))
                is PressInteraction.Release, is PressInteraction.Cancel -> down.animateTo(0f, spring(0.45f, 900f))
            }
        }
    }
    val wasSelected = remember { booleanArrayOf(selected) }
    LaunchedEffect(selected) {
        if (selected && !wasSelected[0]) {
            view.performHapticFeedback(HapticFeedbackConstants.KEYBOARD_TAP)
            pop.animateTo(1.035f, tween(80))
            pop.animateTo(1f, spring(0.4f, 700f))
        }
        wasSelected[0] = selected
    }

    Box(
        modifier
            .focusRing()
            .graphicsLayer { scaleX = pop.value; scaleY = pop.value }
            .drawBehind {
                val corner = CornerRadius(CONTROL_CORNER.toPx())
                val top = EDGE.toPx()
                if (look.face != Color.Transparent) drawRoundRect(edge, Offset(0f, top), Size(size.width, size.height - top), corner)
            }
            .selectable(selected, source, null, enabled = enabled, role = role, onClick = onClick)
            .testTag(tag),
        propagateMinConstraints = true
    ) {
        Box(
            Modifier
                .padding(bottom = EDGE)
                .offset { IntOffset(0, (down.value * EDGE.toPx()).roundToInt()) }
                .clip(ControlShape)
                .drawBehind { drawRect(face) }
                .border(2.dp, edge, ControlShape),
            contentAlignment = Alignment.Center,
            propagateMinConstraints = true
        ) {
            CompositionLocalProvider(LocalContentColor provides look.ink) { content() }
        }
    }
}
