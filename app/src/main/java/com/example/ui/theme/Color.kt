package com.example.ui.theme

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

// Primary Emerald Green
val EmeraldPrimary = Color(0xFF10B981)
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
val GoldLight = Color(0xFFFEF3C7)

val PageBgLight = Color(0xFFF1F5F9)

// Dark mode: one blue slate family, lighter the closer it is
val ReaderBgDark = Color(0xFF0B1120)
val CardBgDark = Color(0xFF1A2436)
val PopupBgDark = Color(0xFF2A374D)
val HolographicAqua = Color(0xFF38BDF8)
val TextLight = Color(0xFFF8FAFC)        
val TextMuted = Color(0xFF94A3B8)        // Neutral Secondary Text (dark surfaces only)
val TextMutedOnLight = Color(0xFF475569) // Neutral Secondary Text on light surfaces

/** Filled brand surfaces: buttons and headers. Quieter at night, where the full green glares. White on it stays above 4.5:1. */
val brandFill: Color
    @Composable get() = if (isDarkSurface) Color(0xFF2A7560) else EmeraldButton

/** Text on [brandFill]: white with a touch of the same green. */
val onBrand = Color(0xFFF0FDF7)

val dangerText: Color
    @Composable get() = if (isDarkSurface) Color(0xFFFCA5A5) else Color(0xFFB91C1C)

/** Behind a chosen option or a right answer. */
val chosenFill: Color
    @Composable get() = if (isDarkSurface) Color(0xFF1C4A3F) else EmeraldLight

/** Behind a wrong answer. */
val wrongFill: Color
    @Composable get() = if (isDarkSurface) Color(0xFF5A2430) else Color(0xFFFEE2E2)

/** The tile behind an icon or a number: always a little in front of what it lies on. */
val tileFill: Color
    @Composable get() = if (isDarkSurface) Color.White.copy(alpha = 0.09f) else IndigoLight

val focusColor: Color
    @Composable get() = if (isDarkSurface) Color(0xFFFBBF24) else IndigoMedium
