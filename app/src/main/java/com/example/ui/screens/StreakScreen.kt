package com.example.ui.screens

import androidx.compose.runtime.saveable.rememberSaveable
import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.graphics.BlendMode
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.CompositingStrategy
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.TransformOrigin
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.StreakPage
import com.example.ui.StudyDays
import com.example.ui.StudyViewModel
import com.example.ui.TranslationManager
import com.example.ui.components.*
import com.example.ui.theme.*
import java.time.DayOfWeek
import java.time.LocalDate
import java.time.format.TextStyle
import java.time.temporal.TemporalAdjusters
import java.util.Locale
import kotlinx.coroutines.delay

private val flameColors = Brush.verticalGradient(listOf(Color(0xFFFBBF24), Color(0xFFF97316), Color(0xFFEA580C)))
private val flameInk: Color @Composable get() = if (isDarkSurface) GoldLight else Color(0xFF9A3412)

/** Comes up by itself on the first visit of a day, and from the flame at the top of the home page. */
@Composable
fun StreakScreen(viewModel: StudyViewModel) {
    val page = viewModel.streakPage.collectAsState().value ?: return
    val days by viewModel.studyDays.collectAsState()
    val lang by viewModel.currentLanguage.collectAsState()
    val name by viewModel.studentName.collectAsState()
    val lastSubject by viewModel.lastStudiedSubjectId.collectAsState()
    fun t(key: String) = TranslationManager.get(key, lang)
    fun close() { viewModel.streakPage.value = null }
    BackHandler(onBack = ::close)

    val isNew = page == StreakPage.NewDay
    val haptics = LocalHapticFeedback.current
    var wasShown by rememberSaveable { mutableStateOf(!isNew) } // turning the phone does not play it again
    val grow = remember { Animatable(if (wasShown) 1f else 0f) }
    var shown by remember { mutableIntStateOf(if (wasShown) days.streak else (days.streak - 1).coerceAtLeast(0)) }
    LaunchedEffect(Unit) {
        if (wasShown) return@LaunchedEffect
        wasShown = true
        grow.animateTo(1f, spring(0.45f, 260f))
        delay(150)
        shown = days.streak
        haptics.performHapticFeedback(HapticFeedbackType.LongPress)
        if (days.isStep) viewModel.triggerCompletionCelebration()
    }

    Column(
        Modifier.fillMaxSize().studyPage().systemBarsPadding().verticalScroll(rememberScrollState()).padding(24.dp).testTag("streak_page"),
        horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(24.dp, Alignment.CenterVertically)
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Flame(Modifier.graphicsLayer { scaleX = grow.value; scaleY = grow.value; transformOrigin = TransformOrigin(0.5f, 1f) })
            AnimatedContent(
                shown, transitionSpec = { (slideInVertically(tween(320)) { it } + fadeIn(tween(320))) togetherWith (slideOutVertically(tween(320)) { -it } + fadeOut(tween(200))) },
                label = "streakNumber"
            ) { Text("$it", style = MaterialTheme.typography.displayLarge.copy(fontSize = 64.sp, lineHeight = 72.sp, fontWeight = FontWeight.ExtraBold).tabular, color = flameInk, modifier = Modifier.testTag("streak_number")) }
            Text(t("streak_label"), style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold), color = MaterialTheme.colorScheme.onSurface)
        }

        val left = days.nextStep - days.streak
        val words = when {
            isNew && days.streak == 1 -> t("streak_start")
            isNew && days.isStep -> t("streak_reached")
            left == 1 -> t("streak_tomorrow")
            else -> t("streak_next").replace("{left}", "$left")
        }
        Text(personal(words, name).replace("{n}", "${days.streak}").replace("{goal}", "${days.nextStep}"), style = MaterialTheme.typography.bodyLarge, color = mutedText, textAlign = TextAlign.Center, modifier = Modifier.widthIn(max = 420.dp))

        StudyCard(Modifier.widthIn(max = 420.dp)) {
            Week(days, lang, isNew, ::t)
            Text(t("streak_longest").replace("{n}", "${days.longest}"), style = MaterialTheme.typography.bodyMedium, color = mutedText, textAlign = TextAlign.Center, modifier = Modifier.fillMaxWidth().padding(top = 16.dp))
        }

        StudyCard(Modifier.widthIn(max = 420.dp)) {
            SectionHeading(t("streak_today"), Modifier.padding(bottom = 8.dp))
            DayGoal(t("streak_goal_note"), days.notesToday, StudyDays.NOTES_GOAL)
            DayGoal(t("streak_goal_questions").replace("{n}", "${StudyDays.QUESTIONS_GOAL}"), days.questionsToday, StudyDays.QUESTIONS_GOAL)
        }

        Column(Modifier.widthIn(max = 420.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            val subject = lastSubject
            PrimaryButton(t("streak_study"), null, "streak_study", Modifier.fillMaxWidth(), isMain = true) { close(); if (subject != null) viewModel.openSubject(subject) }
            if (subject != null) QuietButton(t("streak_later"), "streak_close", Modifier.fillMaxWidth(), onClick = ::close)
        }
    }
}

/** The flame breathes a little. With animations switched off on the phone it stands still. */
@Composable
private fun Flame(modifier: Modifier) {
    val breath by rememberInfiniteTransition(label = "flame").animateFloat(0.97f, 1.04f, infiniteRepeatable(tween(900), RepeatMode.Reverse), label = "flameBreath")
    Icon(
        Icons.Default.LocalFireDepartment, contentDescription = null, tint = Color.White,
        modifier = modifier.size(144.dp).graphicsLayer {
            scaleY = breath; scaleX = 2f - breath; transformOrigin = TransformOrigin(0.5f, 1f)
            compositingStrategy = CompositingStrategy.Offscreen
        }.drawWithContent { drawContent(); drawRect(flameColors, blendMode = BlendMode.SrcIn) }
    )
}

@Composable
private fun Week(days: StudyDays, lang: String, isNew: Boolean, t: (String) -> String) {
    val monday = LocalDate.ofEpochDay(days.today).with(TemporalAdjusters.previousOrSame(DayOfWeek.MONDAY))
    val pop = remember { Animatable(if (isNew) 0f else 1f) }
    LaunchedEffect(Unit) { if (isNew) { delay(700); pop.animateTo(1f, spring(0.4f, 400f)) } }
    Row(Modifier.fillMaxWidth()) {
        (0L..6L).forEach { n ->
            val date = monday.plusDays(n)
            val day = date.toEpochDay()
            val isOpened = day in days.opened
            val isToday = day == days.today
            val label = date.dayOfWeek.getDisplayName(TextStyle.SHORT, Locale.forLanguageTag(lang)).take(3)
            Column(
                Modifier.weight(1f).semantics(mergeDescendants = true) { contentDescription = "$label, ${t(if (isOpened) "streak_day_done" else "streak_day_open")}" },
                horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(label, style = MaterialTheme.typography.labelMedium.copy(fontWeight = if (isToday) FontWeight.Bold else FontWeight.Medium), color = if (isToday) flameInk else mutedText, maxLines = 1)
                Box(
                    Modifier.graphicsLayer { if (isToday) { scaleX = pop.value; scaleY = pop.value } }.size(32.dp).clip(CircleShape)
                        .then(if (isOpened) Modifier.background(flameColors) else Modifier.border(2.dp, lineColor, CircleShape)),
                    contentAlignment = Alignment.Center
                ) { if (isOpened) Icon(Icons.Default.Check, contentDescription = null, tint = Color(0xFF431407), modifier = Modifier.size(20.dp)) }
            }
        }
    }
}

@Composable
private fun DayGoal(label: String, done: Int, goal: Int) {
    Column(Modifier.padding(vertical = 8.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(label, style = MaterialTheme.typography.bodyLarge, modifier = Modifier.weight(1f))
            Text("${done.coerceAtMost(goal)}/$goal", style = MaterialTheme.typography.titleSmall.tabular, color = if (done >= goal) accentText else mutedText)
        }
        LinearProgressIndicator(
            progress = { (done.toFloat() / goal).coerceIn(0f, 1f) }, color = EmeraldPrimary, trackColor = lineColor, strokeCap = StrokeCap.Round, drawStopIndicator = {},
            modifier = Modifier.fillMaxWidth().height(8.dp)
        )
    }
}
