package com.example.ui.components

import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.WindowInsetsSides
import androidx.compose.foundation.layout.displayCutout
import androidx.compose.foundation.layout.only
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.union
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.runtime.Composable
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.dp
import com.example.ui.theme.CardBgDark
import com.example.ui.theme.PopupBgDark
import com.example.ui.theme.isDarkSurface

// Three depths: the page with its liquid shapes, a card of glass, and above both a popup or menu.
// The page itself is MaterialTheme.colorScheme.background.

val cardColor: Color
    @Composable get() = glassFill(isDarkSurface)

val popupColor: Color
    @Composable get() = if (isDarkSurface) PopupBgDark else Color.White

/** True inside a card or a popup, where a control needs no surface of its own. */
val LocalOnSurface = compositionLocalOf { false }

/** The fill of fields and choices: a surface on the bare page, only an outline on a card. */
val controlColor: Color
    @Composable get() = if (LocalOnSurface.current) Color.Transparent else cardColor

/** Quiet lines: the edge of a card, an empty track. */
val lineColor: Color
    @Composable get() = if (isDarkSurface) Color(0xFF3A4861) else Color(0xFFE2E8F0)

/** The outline of what can be pressed or filled in, at least 3:1 on every surface. */
val controlLine: Color
    @Composable get() = if (isDarkSurface) Color(0xFF8391A7) else Color(0xFF7E8CA0)

val cardBorder: BorderStroke
    @Composable get() = BorderStroke(1.dp, lineColor)

/** Every page: it comes in from the right, with the shapes behind its glass. */
@Composable
fun Modifier.studyPage(): Modifier = pageEnters().background(androidx.compose.material3.MaterialTheme.colorScheme.background).behindGlass().keepsTaps()

/** For a page that is a window of its own: nothing lies under the clock, the battery or the camera hole. The other pages get this room from the main window. */
@Composable
fun Modifier.belowClock(): Modifier = windowInsetsPadding(WindowInsets.statusBars.union(WindowInsets.displayCutout).only(WindowInsetsSides.Top + WindowInsetsSides.Horizontal))

/** A tap on an empty spot stays on this page and does not press something on the page under it. */
fun Modifier.keepsTaps(): Modifier = pointerInput(Unit) { detectTapGestures { } }

/** Two small shadows instead of one big one: a tight one where the card rests, and a soft one around it, in the card's own colour family. */
@Composable
fun Modifier.softShadow(shape: Shape, tint: Color = if (isDarkSurface) Color(0xFF02110C) else Color(0xFF065F46)): Modifier =
    shadow(2.dp, shape, clip = false, ambientColor = tint, spotColor = tint).shadow(10.dp, shape, clip = false, ambientColor = tint.copy(alpha = 0.5f), spotColor = tint.copy(alpha = 0.5f))
