package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.StudyDay
import com.example.data.StudyResult
import com.example.data.trendOf
import com.example.ui.StudyDays
import com.example.ui.StudyViewModel
import com.example.ui.TranslationManager
import com.example.ui.components.*
import com.example.ui.theme.*
import java.time.Instant
import java.time.ZoneId

private fun dayOf(at: Long) = Instant.ofEpochMilli(at).atZone(ZoneId.systemDefault()).toLocalDate().toEpochDay()

/** "45 min" or "1 h 20 min". */
fun timeText(minutes: Int, t: (String) -> String): String =
    if (minutes < 60) t("minutes_n").replace("{n}", "$minutes") else t("hours_minutes").replace("{h}", "${minutes / 60}").replace("{m}", "${minutes % 60}")

/** The study map with what its colours mean. */
@Composable
fun StudyMapCard(days: Map<Long, StudyDay>, t: (String) -> String, modifier: Modifier = Modifier, onOpen: (() -> Unit)? = null) {
    val today = StudyDays.today()
    val week = (today - 6..today).mapNotNull { days[it] }
    val studied = days.count { (day, what) -> day > today - 365 && what.level > 0 }
    StudyCard(modifier) {
        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            SectionHeading(t("map_title"))
            StudyMap(days, today, t("map_days").replace("{n}", "$studied"))
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                Text(t("map_days").replace("{n}", "$studied"), style = MaterialTheme.typography.bodyMedium, color = mutedText, modifier = Modifier.weight(1f))
                Text(t("map_less"), style = MaterialTheme.typography.bodySmall, color = mutedText)
                mapColors(isDarkSurface).forEach { Box(Modifier.size(12.dp).background(it, RoundedCornerShape(3.dp))) }
                Text(t("map_more"), style = MaterialTheme.typography.bodySmall, color = mutedText)
            }
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                WeekFact(timeText(week.sumOf { it.minutes }, t), t("history_time"), Modifier.weight(1.2f))
                WeekFact("${week.sumOf { it.questions }}", t("history_questions"), Modifier.weight(1f))
                WeekFact("${week.sumOf { it.cards }}", t("history_cards"), Modifier.weight(1f))
            }
            Text(t("history_week"), style = MaterialTheme.typography.bodySmall, color = mutedText)
            if (onOpen != null) OutlineButton(t("history_open"), Icons.Default.History, "profile_history", Modifier.fillMaxWidth(), onClick = onOpen)
        }
    }
}

@Composable
private fun WeekFact(number: String, label: String, modifier: Modifier) {
    Column(modifier) {
        Text(number, style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold).tabular)
        Text(label, style = MaterialTheme.typography.bodyMedium, color = mutedText)
    }
}

/** Everything the student did, the newest first. An exam or a practice opens again with its answers. */
@Composable
fun HistoryScreen(viewModel: StudyViewModel, onBack: () -> Unit) {
    val lang by viewModel.currentLanguage.collectAsState()
    val name by viewModel.studentName.collectAsState()
    val results by viewModel.results.collectAsState()
    val days by viewModel.studyMap.collectAsState()
    var kind by rememberSaveable { mutableStateOf("") }
    fun t(key: String) = TranslationManager.get(key, lang)
    val dayName = rememberDayName(lang)
    val today = StudyDays.today()
    val shown = remember(results, kind) { results.filter { kind.isEmpty() || it.kind == kind }.sortedByDescending { it.at } }

    Column(Modifier.fillMaxSize().studyPage().testTag("history_screen")) {
        TopBar(t("history_title"), onBack, t("btn_back"), subtitle = personal(t("history_hint"), name))
        WaterList(contentPadding = PaddingValues(vertical = 16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            item { StudyMapCard(days, ::t, Modifier.padding(horizontal = 16.dp)) }
            item {
                ChipRow(Modifier.padding(top = 8.dp)) {
                    ChoiceChip(t("history_all"), kind.isEmpty(), "history_all") { kind = "" }
                    for ((id, label) in listOf("exam" to "opt_exams_only", "practice" to "mode_practice", "notes" to "opt_syllabus_notes", "cards" to "opt_flashcards")) ChoiceChip(t(label), kind == id, "history_$id") { kind = id }
                }
            }
            if (kind == "exam" && shown.size > 1) item {
                StudyCard(Modifier.padding(horizontal = 16.dp)) {
                    Row(Modifier.padding(bottom = 8.dp), verticalAlignment = Alignment.CenterVertically) {
                        SectionHeading(t("scores_line"), Modifier.weight(1f))
                        TrendMark(trendOf(shown.asReversed().map { it.percent }), ::t)
                    }
                    ResultLine(shown.take(12).asReversed().map { it.percent.toFloat() }, t("scores_line"))
                }
            }
            if (shown.isEmpty()) item { EmptyStudyPage(t("history_empty"), Icons.Default.History) }
            items(shown, key = { it.id }) { result ->
                val day = dayOf(result.at)
                HistoryRow(result, if (today - day in 0..1) dayText(day - today, ::t) else dayName(day), ::t, Modifier.animateItem().padding(horizontal = 16.dp), if (viewModel.hasAnswers(result)) ({ viewModel.reopen(result) }) else null)
            }
        }
    }
}

@Composable
private fun HistoryRow(result: StudyResult, day: String, t: (String) -> String, modifier: Modifier, onOpen: (() -> Unit)?) {
    val hasPercent = result.kind == "exam" || result.kind == "practice"
    GlassCard(modifier.fillMaxWidth().testTag("history_row"), onClick = onOpen) {
        Row(Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            if (hasPercent) ResultRing(result.right, result.wrong, result.open, "${result.percent}%", 60.dp, line = 6.dp, style = MaterialTheme.typography.titleMedium)
            else Box(Modifier.size(60.dp), contentAlignment = Alignment.Center) { IconTile(if (result.kind == "notes") Icons.Default.MenuBook else Icons.Default.Layers) }
            Column(Modifier.weight(1f)) {
                Text(result.subject, style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.SemiBold))
                val what = when (result.kind) {
                    "notes" -> t("history_read").replace("{n}", "${result.total}")
                    "cards" -> t("history_turned").replace("{n}", "${result.total}").replace("{known}", "${result.right}")
                    else -> t("history_right").replace("{kind}", t(if (result.kind == "exam") "mode_exam" else "mode_practice")).replace("{n}", "${result.right}").replace("{total}", "${result.total}")
                }
                Text(what, style = MaterialTheme.typography.bodyMedium)
                Text(if (result.seconds >= 60) "$day, ${timeText(result.seconds / 60, t)}" else day, style = MaterialTheme.typography.bodyMedium, color = mutedText)
            }
        }
    }
}
