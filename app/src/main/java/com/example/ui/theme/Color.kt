package com.example.ui.theme

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

// Primary Emerald Green
val EmeraldPrimary = Color(0xFF10B981)
val EmeraldDark = Color(0xFF059669)
// Filled buttons: white text on EmeraldPrimary is only 2.5:1, on this it is 5.5:1
val EmeraldButton = Color(0xFF047857)
val EmeraldLight = Color(0xFFD1FAE5)

// Secondary Deep Indigo
val IndigoSecondary = Color(0xFF1E1B4B)
val IndigoMedium = Color(0xFF312E81)
val IndigoActive = Color(0xFF4338CA)
val IndigoLight = Color(0xFFEEF2FF)

// Accents Gold
val GoldAccent = Color(0xFFF59E0B)
val GoldDark = Color(0xFFD97706)
val GoldLight = Color(0xFFFEF3C7)

// Background Gradients
val BgOffWhite = Color(0xFFF8FAFC)

// Apple-Grade OLED Dark Mode Palette
val ReaderBgDark = Color(0xFF0A0D14) // Deep Obsidian OLED Black
val CardBgDark = Color(0xFF131926)   // Precision Slate Surface
val HolographicAqua = Color(0xFF38BDF8)  // Electric Cyan
val TextLight = Color(0xFFF8FAFC)        // Crisp High Contrast Text
val TextMuted = Color(0xFF94A3B8)        // Neutral Secondary Text (dark surfaces only)
val TextMutedOnLight = Color(0xFF475569) // Neutral Secondary Text on light surfaces

/** Filled brand surfaces: buttons and headers. Quieter at night, where the full green glares. White on it stays above 4.5:1. */
val brandFill: Color
    @Composable get() = if (isDarkSurface) Color(0xFF2A7560) else EmeraldButton

/** Text on [brandFill]: white with a touch of the same green. */
val onBrand = Color(0xFFF0FDF7)

/** Semester 2 only. */
val secondFill: Color
    @Composable get() = if (isDarkSurface) Color(0xFF55529E) else IndigoActive

val dangerText: Color
    @Composable get() = if (isDarkSurface) Color(0xFFFCA5A5) else Color(0xFFB91C1C)

val focusColor: Color
    @Composable get() = if (isDarkSurface) Color(0xFFFBBF24) else IndigoMedium
