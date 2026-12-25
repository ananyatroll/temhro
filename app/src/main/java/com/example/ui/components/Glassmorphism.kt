package com.example.ui.components

import androidx.compose.ui.draw.shadow
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawWithCache
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.dp
import com.example.ui.theme.EmeraldPrimary
import com.example.ui.theme.GoldAccent
import com.example.ui.theme.IndigoActive
import com.example.ui.theme.ReaderBgDark
import com.example.ui.theme.isDarkSurface

@Composable
fun GlassBackground(modifier: Modifier = Modifier, isDark: Boolean = true, content: @Composable BoxScope.() -> Unit) {
    Box(modifier = modifier.fillMaxSize().glassPage(isDark), content = content)
}

@Composable
fun Modifier.glassPage(): Modifier = pageEnters().glassPage(isDarkSurface)

/** The page behind the glass. Soft emerald, indigo and gold light gives the cards something to show through. */
fun Modifier.glassPage(isDark: Boolean): Modifier = drawWithCache {
    val base = Brush.verticalGradient(
        if (isDark) listOf(ReaderBgDark, Color(0xFF0F172A), Color(0xFF0F172A))
        else listOf(Color(0xFFF8FAFC), Color(0xFFF1F5F9), Color(0xFFE2E8F0))
    )
    fun light(color: Color, x: Float, y: Float, radius: Float) =
        Brush.radialGradient(listOf(color, Color.Transparent), Offset(size.width * x, size.height * y), (size.width * radius).coerceAtLeast(1f))

    val lights = listOf(
        light(EmeraldPrimary.copy(alpha = if (isDark) 0.16f else 0.18f), 0.95f, 0.18f, 0.8f),
        light(IndigoActive.copy(alpha = if (isDark) 0.24f else 0.14f), 0f, 0.55f, 0.9f),
        light(GoldAccent.copy(alpha = if (isDark) 0.07f else 0.12f), 0.9f, 0.95f, 0.7f)
    )
    onDrawBehind {
        drawRect(base)
        lights.forEach { drawRect(it) }
    }
}

/** See-through card colour. Only for cards on a [glassPage]; dialogs need the solid cardColor. */
val glassColor: Color
    @Composable get() = Color.White.copy(alpha = if (isDarkSurface) 0.08f else 0.7f)

/** Bright on the side the light comes from, faint on the other. */
val glassBorder: BorderStroke
    @Composable get() = BorderStroke(
        1.dp,
        Brush.linearGradient(
            if (isDarkSurface) listOf(Color.White.copy(alpha = 0.34f), Color.White.copy(alpha = 0.08f))
            else listOf(Color.White, Color(0xFFCBD5E1))
        )
    )

/** Two small shadows instead of one big one: a tight one where the card rests, and a soft one around it, in the card's own colour family. */
@Composable
fun Modifier.softShadow(shape: Shape, tint: Color = if (isDarkSurface) Color(0xFF02110C) else Color(0xFF065F46)): Modifier =
    shadow(2.dp, shape, clip = false, ambientColor = tint, spotColor = tint).shadow(10.dp, shape, clip = false, ambientColor = tint.copy(alpha = 0.5f), spotColor = tint.copy(alpha = 0.5f))
