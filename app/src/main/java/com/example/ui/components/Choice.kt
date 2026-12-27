package com.example.ui.components

import com.example.ui.Effects
import com.example.ui.Effect
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.interaction.MutableInteractionSource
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.dp
import com.example.ui.theme.isDarkSurface
import com.example.ui.theme.mutedText

/** The colours of a choice: its face, the line around it, the words, and the watercolour that is washed over the glass. */
data class ChoiceLook(val face: Color, val edge: Color, val ink: Color, val wash: Color = Color.Unspecified) {
    /** Solid or painted: this runs over what was there before. Clear glass appears where the other runs off. */
    val covers get() = wash != Color.Unspecified || face.alpha == 1f
}

object ChoiceLooks {
    val idle: ChoiceLook
        @Composable get() = if (isDarkSurface) ChoiceLook(Color(0xFF1A2436).copy(alpha = 0.76f), Color.White.copy(alpha = 0.22f), MaterialTheme.colorScheme.onSurface)
            else ChoiceLook(Color.White.copy(alpha = 0.76f), Color(0xFF15233F).copy(alpha = 0.16f), MaterialTheme.colorScheme.onSurface)

    /** Ink, so that green and red are free to mean right and wrong. */
    val picked: ChoiceLook
        @Composable get() = if (isDarkSurface) ChoiceLook(Color(0xFFF1F5F9), Color(0xFFF1F5F9), Color(0xFF0B1120))
            else ChoiceLook(Color(0xFF15233F), Color(0xFF15233F), Color.White)

    val right: ChoiceLook
        @Composable get() = painted(Color(0xFF10B981), Color(0xFF065F46), Color(0xFFA7F3D0))
    val wrong: ChoiceLook
        @Composable get() = painted(Color(0xFFF43F5E), Color(0xFF9F1239), Color(0xFFFECDD3))

    /** An answer that is chosen while nobody says yet if it is right. */
    val marked: ChoiceLook
        @Composable get() = painted(Color(0xFF6366F1), Color(0xFF312E81), Color(0xFFE0E7FF))

    /** Watercolour on glass. The words have the same colour, dark or light enough to read. */
    @Composable
    private fun painted(color: Color, dark: Color, light: Color) = ChoiceLook(idle.face, color.copy(alpha = 0.85f), if (isDarkSurface) light else dark, color)

    val off: ChoiceLook
        @Composable get() = ChoiceLook(Color.Transparent, lineColor, mutedText)
}

/**
 * A choice: clear glass until it is picked, then solid. It is water under the finger.
 * All the movement is drawing only, so nothing around it is laid out again.
 */
@Composable
fun ChoiceButton(
    selected: Boolean, tag: String, onClick: () -> Unit, modifier: Modifier = Modifier, look: ChoiceLook = if (selected) ChoiceLooks.picked else ChoiceLooks.idle,
    enabled: Boolean = true, role: Role = Role.RadioButton, content: @Composable () -> Unit
) {
    val source = remember { MutableInteractionSource() }
    val pop = remember { Animatable(1f) }
    val view = LocalView.current
    val fill = rememberFill(look, source)
    val ink by animateColorAsState(fill.shown.ink, tween(160), label = "choiceInk")
    val edge by animateColorAsState(fill.shown.edge, tween(160), label = "choiceEdge")

    val wasSelected = remember { booleanArrayOf(selected) }
    LaunchedEffect(selected) {
        if (selected && !wasSelected[0]) {
            Effects.play(view, Effect.Tap)
            pop.animateTo(1.03f, tween(80))
            pop.animateTo(1f, spring(0.4f, 700f))
        }
        wasSelected[0] = selected
    }

    Box(
        modifier.focusRing().graphicsLayer { scaleX = pop.value; scaleY = pop.value }
            .water(source, look.face, edge, line = if (selected && fill.shown == look) 2.dp else 1.dp, ink = ink, light = if (look.face.alpha < 1f && !fill.isMoving) 1f else 0f) { body ->
                // The new colour runs over the old one from the finger, or runs off again
                with(fill) { each { drawPath(body, it.face); if (it.wash != Color.Unspecified) watercolour(body, it.wash) } }
            }
            .selectable(selected, source, null, enabled = enabled, role = role, onClick = onClick).testTag(tag).wordsOn(fill),
        contentAlignment = Alignment.Center, propagateMinConstraints = true
    ) { CompositionLocalProvider(LocalContentColor provides ink) { content() } }
}
