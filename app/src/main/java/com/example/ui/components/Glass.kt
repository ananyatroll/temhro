package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.statusBars
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawWithCache
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.drawOutline
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.dp
import com.example.ui.theme.CardShape
import com.example.ui.theme.EmeraldPrimary
import com.example.ui.theme.GoldAccent
import com.example.ui.theme.IndigoActive
import com.example.ui.theme.isDarkSurface

/** What lies behind the glass, on every page. It stands still while the glass scrolls over it. */
@Composable
fun Modifier.behindGlass(isDark: Boolean = isDarkSurface, strength: Float = 0.85f): Modifier { // softer than this is dull, stronger makes small text hard to read
    // Up behind the clock too, so the page has no seam there
    val top = WindowInsets.statusBars.getTop(LocalDensity.current).toFloat()
    return drawWithCache {
        fun light(color: Color, x: Float, y: Float, radius: Float) =
            Brush.radialGradient(listOf(color, Color.Transparent), Offset(size.width * x, size.height * y), (size.width * radius).coerceAtLeast(1f))
        val lights = listOf(
            light(EmeraldPrimary.copy(alpha = (if (isDark) 0.38f else 0.42f) * strength), 0.95f, 0.12f, 0.75f),
            light(IndigoActive.copy(alpha = (if (isDark) 0.46f else 0.3f) * strength), 0f, 0.48f, 0.8f),
            light(GoldAccent.copy(alpha = (if (isDark) 0.16f else 0.3f) * strength), 1f, 0.88f, 0.65f)
        )
        onDrawBehind { lights.forEach { drawRect(it, Offset(0f, -top), Size(size.width, size.height + top)) } }
    }
}

/** The body of a glass pane: clear enough to see the colours behind it, milky enough to read on. */
fun glassFill(isDark: Boolean): Color = if (isDark) Color(0xFF1A2436).copy(alpha = 0.7f) else Color.White.copy(alpha = 0.74f)

/** Glass: see-through, light from above in its upper part, and a rim that catches light at two corners. */
@Composable
fun Modifier.glass(shape: Shape, isDark: Boolean = isDarkSurface): Modifier = clip(shape).background(glassFill(isDark)).glassLight(shape, isDark = isDark)

/** Only the light on the glass, for something that has its own colour, such as a green button. */
@Composable
fun Modifier.glassLight(shape: Shape, strength: Float = 1f, isDark: Boolean = isDarkSurface, hasRim: Boolean = true): Modifier =
    drawWithCache {
        val outline = shape.createOutline(size, layoutDirection, this)
        val glow = Color.White.copy(alpha = (if (isDark) 0.10f else 0.45f) * strength)
        val sheen = Brush.verticalGradient(listOf(glow, Color.Transparent), endY = minOf(size.height * 0.5f, 72.dp.toPx()))
        val bright = Color.White.copy(alpha = (if (isDark) 0.55f else 1f) * strength)
        val faint = if (isDark) Color.White.copy(alpha = 0.10f * strength) else Color(0xFF94A3B8).copy(alpha = 0.35f * strength)
        val rim = Brush.linearGradient(0f to bright, 0.3f to faint, 0.7f to faint, 1f to bright, start = Offset.Zero, end = Offset(size.width, size.height))
        onDrawWithContent {
            drawOutline(outline, sheen)
            drawContent()
            if (hasRim) drawOutline(outline, rim, style = Stroke(1.5.dp.toPx()))
        }
    }

/** A pane of glass with something on it. [border] is for a card that means something: chosen, done, first. */
@Composable
fun GlassCard(modifier: Modifier = Modifier, onClick: (() -> Unit)? = null, border: BorderStroke? = null, content: @Composable () -> Unit) {
    val ink = MaterialTheme.colorScheme.onSurface
    val pane = @Composable {
        CompositionLocalProvider(LocalOnSurface provides true) {
            Box(Modifier.glassLight(CardShape, hasRim = border == null), propagateMinConstraints = true) { content() }
        }
    }
    if (onClick == null) Surface(modifier.floatsIn(), CardShape, cardColor, ink, border = border, content = pane)
    else Surface(onClick, modifier.floatsIn().pressBounce(), shape = CardShape, color = cardColor, contentColor = ink, border = border, content = pane)
}
