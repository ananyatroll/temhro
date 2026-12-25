package com.example.ui.components

import com.example.ui.theme.LabelShape
import com.example.ui.theme.CardShape
import com.example.ui.theme.ControlShape
import androidx.compose.animation.core.LinearEasing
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
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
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
    val base = if (onDark) Color(0xFF1E293B) else Color(0xFFE2E8F0)
    val light = if (onDark) Color(0xFF334155) else Color(0xFFF8FAFC)
    val transition = rememberInfiniteTransition(label = "skeleton")
    val position by transition.animateFloat(
        initialValue = -1f,
        targetValue = 2f,
        animationSpec = infiniteRepeatable(tween(1300, easing = LinearEasing), RepeatMode.Restart),
        label = "skeletonPosition"
    )
    // Read while drawing only, so the animation never recomposes the screen
    clip(shape).drawBehind {
        val start = position * size.width
        drawRect(
            Brush.linearGradient(
                colors = listOf(base, light, base),
                start = Offset(start, 0f),
                end = Offset(start + size.width * 0.8f, size.height * 0.4f)
            )
        )
    }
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

/** Same layout as a question: heading, question text and four answers. Always on the dark reader. */
@Composable
fun QuestionSkeleton(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier.fillMaxWidth().padding(16.dp).loadingLabel().testTag("question_skeleton"),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        SkeletonLine(0.35f, dark = true)
        SkeletonLine(0.55f, 18.dp, dark = true)
        Spacer(Modifier.height(16.dp))
        SkeletonLine(1f, 16.dp, dark = true)
        SkeletonLine(0.9f, 16.dp, dark = true)
        SkeletonLine(0.6f, 16.dp, dark = true)
        Spacer(Modifier.height(12.dp))
        repeat(4) {
            Spacer(Modifier.fillMaxWidth().height(56.dp).skeleton(ControlShape, dark = true))
        }
    }
}

/** Lines of text, for a textbook page or a scanned document that is still being read. */
@Composable
fun TextSkeleton(lines: Int, modifier: Modifier = Modifier, dark: Boolean? = null) {
    Column(
        modifier = modifier.fillMaxWidth().loadingLabel(),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        SkeletonLine(0.6f, 20.dp, dark)
        repeat(lines) { SkeletonLine(if (it % 4 == 3) 0.7f else 1f, dark = dark) }
    }
}
