package com.example.ui.components

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.background
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.LocalLifecycleOwner
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.repeatOnLifecycle
import com.example.data.StudyDay
import com.example.data.StudySubject
import com.example.data.Trend
import com.example.ui.StudyViewModel
import com.example.ui.theme.*
import kotlinx.coroutines.delay
import java.time.DayOfWeek
import java.time.LocalDate
import java.time.temporal.TemporalAdjusters
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.TrendingDown
import androidx.compose.material.icons.automirrored.filled.TrendingFlat
import androidx.compose.material.icons.automirrored.filled.TrendingUp
import androidx.compose.material3.Icon

val wrongColor: Color @Composable get() = if (isDarkSurface) Color(0xFFF87171) else Color(0xFFDC2626)

/** What was right, wrong and left open, as one ring with [words] in the middle. It fills up when it is first seen. */
@Composable
fun ResultRing(right: Int, wrong: Int, open: Int, words: String, size: Dp, modifier: Modifier = Modifier, line: Dp = 10.dp, style: TextStyle = MaterialTheme.typography.displayLarge, isNew: Boolean = false) {
    val shown = remember { Animatable(if (isNew) 0f else 1f) }
    LaunchedEffect(Unit) { shown.animateTo(1f, tween(1100, easing = FastOutSlowInEasing)) }
    val track = lineColor
    val bad = wrongColor
    Box(modifier.size(size), contentAlignment = Alignment.Center) {
        Canvas(Modifier.fillMaxSize()) {
            val width = line.toPx()
            val box = Size(this.size.width - width, this.size.height - width)
            val at = Offset(width / 2, width / 2)
            drawArc(track, 0f, 360f, false, at, box, style = Stroke(width))
            val all = (right + wrong + open).takeIf { it > 0 } ?: return@Canvas
            val parts = listOf(right to EmeraldPrimary, wrong to bad).filter { it.first > 0 }
            // Between two colours stays a gap, so they are told apart without seeing the colours
            val gap = if (parts.size > 1 || open > 0) 4f else 0f
            var start = -90f
            for ((count, color) in parts) {
                val sweep = 360f * count / all * shown.value
                drawArc(color, start + gap / 2, (sweep - gap).coerceAtLeast(1f), false, at, box, style = Stroke(width, cap = StrokeCap.Butt))
                start += sweep
            }
        }
        OneLineText(words, style.copy(fontWeight = FontWeight.Bold).tabular, Modifier.padding(line + 2.dp))
    }
}

/** One number with its meaning, and the colour it has in the ring. */
@Composable
fun RingFact(color: Color, number: String, label: String, modifier: Modifier = Modifier) {
    Column(modifier, horizontalAlignment = Alignment.CenterHorizontally) {
        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Box(Modifier.size(12.dp).background(color, CircleShape))
            Text(number, style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold).tabular)
        }
        Text(label, style = MaterialTheme.typography.bodyMedium, color = mutedText, textAlign = androidx.compose.ui.text.style.TextAlign.Center)
    }
}

/** An arrow and a word, never the colour alone. */
@Composable
fun TrendMark(trend: Trend?, t: (String) -> String, modifier: Modifier = Modifier, hasWord: Boolean = true) {
    if (trend == null) return
    val (icon, color, word) = when (trend) {
        Trend.Up -> Triple(Icons.AutoMirrored.Filled.TrendingUp, accentText, "trend_up")
        Trend.Down -> Triple(Icons.AutoMirrored.Filled.TrendingDown, dangerText, "trend_down")
        Trend.Steady -> Triple(Icons.AutoMirrored.Filled.TrendingFlat, mutedText, "trend_steady")
    }
    Row(modifier, verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(4.dp)) {
        Icon(icon, contentDescription = if (hasWord) null else t(word), tint = color, modifier = Modifier.size(20.dp))
        if (hasWord) Text(t(word), style = MaterialTheme.typography.titleSmall, color = color)
    }
}

/** From no study at all to a very full day. The widget on the home screen uses the same ones. */
fun mapColors(isDark: Boolean): List<Color> =
    if (isDark) listOf(Color(0x24FFFFFF), Color(0xFF14532D), Color(0xFF15803D), Color(0xFF22C55E), Color(0xFF86EFAC))
    else listOf(Color(0x1F0F172A), Color(0xFFA7F3D0), Color(0xFF34D399), Color(0xFF059669), Color(0xFF064E3B))

/** One square for every day, a column for every week, the newest at the right. The more was studied, the stronger the green. */
@Composable
fun StudyMap(days: Map<Long, StudyDay>, today: Long, label: String, modifier: Modifier = Modifier) {
    val colors = mapColors(isDarkSurface)
    val edge = MaterialTheme.colorScheme.onSurface
    BoxWithConstraints(modifier.fillMaxWidth().testTag("study_map").clearAndSetSemantics { contentDescription = label }) {
        val gap = 4.dp
        val weeks = ((maxWidth + gap) / (16.dp + gap)).toInt().coerceIn(8, 53)
        val square = (maxWidth - gap * (weeks - 1)) / weeks
        val first = LocalDate.ofEpochDay(today).with(TemporalAdjusters.previousOrSame(DayOfWeek.MONDAY)).toEpochDay() - (weeks - 1) * 7
        Canvas(Modifier.fillMaxWidth().height(square * 7 + gap * 6)) {
            val step = (square + gap).toPx()
            val side = Size(square.toPx(), square.toPx())
            val corner = androidx.compose.ui.geometry.CornerRadius(square.toPx() * 0.28f)
            for (day in first..today) {
                val at = Offset(((day - first) / 7) * step, ((day - first) % 7) * step)
                drawRoundRect(colors[days[day]?.level ?: 0], at, side, corner)
                if (day == today) drawRoundRect(edge, at, side, corner, style = Stroke(1.5.dp.toPx()))
            }
        }
    }
}

/** Counts the time a page is really in front of the student: not while the phone is locked or another app is open. */
@Composable
fun StudyClock(viewModel: StudyViewModel, kind: String, subject: StudySubject) {
    val owner = LocalLifecycleOwner.current
    LaunchedEffect(kind, subject.id, owner) {
        owner.lifecycle.repeatOnLifecycle(Lifecycle.State.RESUMED) {
            var since = System.currentTimeMillis()
            fun count() {
                val now = System.currentTimeMillis()
                viewModel.studied(kind, subject, ((now - since) / 1000).toInt().coerceIn(0, 120))
                since = now
            }
            try {
                while (true) { delay(60_000L); count() }
            } finally {
                count()
            }
        }
    }
}
