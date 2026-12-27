package com.example.ui.theme

import androidx.compose.foundation.LocalOverscrollConfiguration
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.material3.LocalContentColor
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material.ripple.RippleAlpha
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.LocalRippleConfiguration
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.RippleConfiguration
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.luminance

private val DarkColorScheme = darkColorScheme(
    primary = EmeraldPrimary,
    secondary = IndigoActive,
    tertiary = GoldAccent,
    background = ReaderBgDark,
    surface = CardBgDark,
    onPrimary = Color.White,
    onSecondary = Color.White,
    onBackground = TextLight,
    onSurface = TextLight,
    onSurfaceVariant = TextMuted,
    surfaceContainerLow = PopupBgDark,
    surfaceContainer = PopupBgDark,
    surfaceContainerHigh = PopupBgDark,
    surfaceContainerHighest = PopupBgDark,
    error = Color(0xFFFCA5A5)
)

private val LightColorScheme = lightColorScheme(
    primary = EmeraldPrimary,
    secondary = IndigoMedium,
    tertiary = GoldAccent,
    background = PageBgLight,
    surface = Color.White,
    onPrimary = Color.White,
    onSecondary = Color.White,
    onTertiary = Color.Black,
    onBackground = Color(0xFF0F172A),
    onSurface = Color(0xFF0F172A),
    error = Color(0xFFB91C1C)
)

@OptIn(ExperimentalMaterial3Api::class, ExperimentalFoundationApi::class)
@Composable
fun MyApplicationTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    // Disable dynamic colors to ensure our highly stylized custom palette brand is always perfectly presented!
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit,
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography
    ) {
        // Stronger than the default, so a tap and the keyboard's place are easy to see
        val ripple = RippleConfiguration(rippleAlpha = RippleAlpha(draggedAlpha = 0.16f, focusedAlpha = 0.24f, hoveredAlpha = 0.1f, pressedAlpha = 0.18f))
        // Text that lies on the bare page has no surface to take its colour from
        CompositionLocalProvider(LocalRippleConfiguration provides ripple, LocalContentColor provides MaterialTheme.colorScheme.onSurface,
            LocalOverscrollConfiguration provides null, // the pages bounce by themselves
            content = content)
    }
}

val isDarkSurface: Boolean
    @Composable get() = MaterialTheme.colorScheme.background.luminance() < 0.5f

/** Green text that stays readable on the current theme's surfaces. */
val accentText: Color
    @Composable get() = if (isDarkSurface) Color(0xFF5CC9A0) else Color(0xFF065F46)

/** Secondary text that stays readable on the current theme's surfaces. */
val mutedText: Color
    @Composable get() = if (isDarkSurface) TextMuted else TextMutedOnLight
