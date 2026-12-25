package com.example.ui.components

import com.example.ui.theme.LabelShape
import com.example.ui.theme.CardShape
import com.example.ui.theme.ControlShape
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.composed
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.ui.theme.isDarkSurface

/** A grey placeholder with a light band moving across it, shown while the real content loads. */
fun Modifier.skeleton(
    shape: Shape = LabelShape,
    dark: Boolean? = null
): Modifier = composed {
    val onDark = dark ?: isDarkSurface
    val color = if (onDark) Color(0xFF3A4861) else Color(0xFFD5DDE8)
    val transition = rememberInfiniteTransition(label = "skeleton")
    val strength by transition.animateFloat(0.5f, 1f, infiniteRepeatable(tween(800), RepeatMode.Reverse), label = "skeletonStrength")
    // Read while drawing only, so the animation never recomposes the screen
    clip(shape).drawBehind { drawRect(color, alpha = strength) }
}

private fun Modifier.loadingLabel() = semantics { contentDescription = "Loading" }

@Composable
private fun SkeletonLine(fraction: Float, height: Dp = 12.dp, dark: Boolean? = null) {
    Spacer(Modifier.fillMaxWidth(fraction).height(height).skeleton(dark = dark))
}

/** Same shape as a subject card on the dashboard. */
@Composable
fun SubjectCardSkeleton(modifier: Modifier = Modifier) {
    Spacer(modifier.fillMaxWidth().aspectRatio(0.85f).loadingLabel().skeleton(CardShape))
}

/** Rows with an icon and two lines: subject lists and lesson lists. */
@Composable
fun ListSkeleton(rows: Int, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier.fillMaxWidth().loadingLabel().testTag("list_skeleton"),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        repeat(rows) {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                Spacer(Modifier.size(44.dp).skeleton(ControlShape))
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    SkeletonLine(0.75f, 14.dp)
                    SkeletonLine(0.45f)
                }
            }
        }
    }
}

/** Same layout as a question: heading, question text and four answers. */
@Composable
fun QuestionSkeleton(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier.fillMaxWidth().padding(16.dp).loadingLabel().testTag("question_skeleton"),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        SkeletonLine(0.35f)
        SkeletonLine(0.55f, 18.dp)
        Spacer(Modifier.height(16.dp))
        SkeletonLine(1f, 16.dp)
        SkeletonLine(0.9f, 16.dp)
        SkeletonLine(0.6f, 16.dp)
        Spacer(Modifier.height(16.dp))
        repeat(4) {
            Spacer(Modifier.fillMaxWidth().height(56.dp).skeleton(ControlShape))
        }
    }
}

/** Lines of text, for a textbook page or a scanned document that is still being read. */
@Composable
fun TextSkeleton(lines: Int, modifier: Modifier = Modifier, dark: Boolean? = null) {
    Column(
        modifier = modifier.fillMaxWidth().loadingLabel(),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        SkeletonLine(0.6f, 20.dp, dark)
        repeat(lines) { SkeletonLine(if (it % 4 == 3) 0.7f else 1f, dark = dark) }
    }
}
