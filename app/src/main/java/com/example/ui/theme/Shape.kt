package com.example.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.unit.dp

val CONTROL_CORNER = 20.dp

// The only corners in the app: soft, so nothing looks like a box
/** Buttons, fields, choices and small tiles. */
val ControlShape = RoundedCornerShape(CONTROL_CORNER)
/** Cards and popups. */
val CardShape = RoundedCornerShape(28.dp)
/** Short labels. */
val LabelShape = RoundedCornerShape(12.dp)
