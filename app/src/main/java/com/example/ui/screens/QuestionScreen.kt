package com.example.ui.screens

import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import com.example.ui.components.DangerDialog
import com.example.ui.components.StepSlider
import com.example.ui.components.Crumb
import com.example.ui.components.Reveal
import com.example.ui.theme.onBrand
import androidx.activity.compose.BackHandler
import androidx.compose.runtime.saveable.rememberSaveable
import com.example.ui.components.IconAction
import com.example.ui.components.GlassDialog
import com.example.ui.components.IconTile
import com.example.ui.components.PrimaryButton
import com.example.ui.components.GlassButton
import com.example.ui.components.SwapIcon
import androidx.compose.foundation.layout.offset
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import com.example.ui.theme.ControlShape
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.BookmarkBorder
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.PauseCircle
import androidx.compose.material.icons.filled.PlayCircle
import androidx.compose.material.icons.filled.Quiz
import androidx.compose.material.icons.filled.Timer
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.remember
import androidx.compose.runtime.withFrameNanos
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.data.ExamQuestion
import com.example.data.StudySubject
import com.example.ui.components.glassBorder
import com.example.ui.components.glassColor
import com.example.ui.components.glassPage
import com.example.ui.StudyViewModel
import com.example.ui.TranslationManager
import com.example.ui.components.CompletionParticleEffect
import com.example.ui.components.EmptyStudyPage
import com.example.ui.components.StudyCard
import com.example.ui.components.TopBar
import com.example.ui.components.lineColor
import com.example.ui.components.personal
import com.example.ui.components.withoutCourseCode
import com.example.ui.theme.EmeraldPrimary
import com.example.ui.theme.accentText
import com.example.ui.theme.isDarkSurface
import com.example.ui.theme.mutedText

/** Practice without a clock, or a timed exam. */
@Composable
fun PracticeExamModeSelectionModal(
    subject: StudySubject,
    currentLang: String,
    onDismiss: () -> Unit,
    onPracticeSelect: () -> Unit,
    onExamSelect: () -> Unit
) {
    fun t(key: String) = TranslationManager.get(key, currentLang)
    GlassDialog(onDismiss = onDismiss) {
        Row {
            Column(Modifier.weight(1f)) {
                Text(t("mode_title"), style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Black), modifier = Modifier.semantics { heading() })
                Text(subject.name.withoutCourseCode, style = MaterialTheme.typography.bodyLarge, color = mutedText)
            }
            IconAction(Icons.Default.Close, t("btn_cancel_back"), modifier = Modifier.offset(x = 12.dp, y = (-12).dp), tint = mutedText, onClick = onDismiss)
        }
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            ModeCard(t("mode_practice"), t("mode_practice_desc"), Icons.Default.MenuBook, "practice_mode_select_button", onPracticeSelect)
            ModeCard(t("mode_exam"), t("mode_exam_desc"), Icons.Default.Timer, "exam_mode_select_button", onExamSelect)
        }
    }
}

@Composable
private fun ModeCard(title: String, text: String, icon: ImageVector, tag: String, onClick: () -> Unit) {
    Surface(
        onClick = onClick,
        shape = ControlShape,
        color = glassColor,
        border = glassBorder,
        modifier = Modifier.fillMaxWidth().testTag(tag)
    ) {
        Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            IconTile(icon)
            Column(Modifier.weight(1f)) {
                Text(title, style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold), color = MaterialTheme.colorScheme.onSurface)
                Text(text, style = MaterialTheme.typography.bodyMedium, color = mutedText)
            }
        }
    }
}

@Composable
fun QuestionsArena(
    subject: StudySubject,
    question: ExamQuestion?,
    index: Int,
    totalQuestions: Int,
    correctSoFar: Int,
    mode: String,
    timerSeconds: Int,
    isTimerActive: Boolean,
    selectedAnswers: Map<String, String>,
    revealedAnswers: Set<String>,
    viewModel: StudyViewModel,
    onTimerToggle: () -> Unit,
    onSelectOption: (String, String) -> Unit,
    onRevealAnswer: (String) -> Unit,
    onPrevious: () -> Unit,
    onNext: () -> Unit,
    onSubmit: () -> Unit,
    onExit: () -> Unit
) {
    val lang by viewModel.currentLanguage.collectAsState()
    val name by viewModel.studentName.collectAsState()
    val savedQuestions by viewModel.savedQuestionsSet.collectAsState()
    fun t(key: String) = TranslationManager.get(key, lang)

    val isExam = mode == "exam"
    val look = packageLook(subject.packageId)
    val chosen = selectedAnswers[question?.id]
    val isRevealed = !isExam && question != null && question.id in revealedAnswers

    // Leaving a running exam throws the answers away, so it asks first
    var asksToLeave by rememberSaveable { mutableStateOf(false) }
    fun leave() { if (isExam && selectedAnswers.isNotEmpty()) asksToLeave = true else onExit() }
    BackHandler(onBack = ::leave)
    if (asksToLeave) DangerDialog(t("exam_leave_title"), t("exam_leave_note"), t("exam_leave"), t("exam_stay"), onDanger = { asksToLeave = false; onExit() }) { asksToLeave = false }

    Column(Modifier.fillMaxSize().glassPage()) {
        TopBar(
            title = subject.name.withoutCourseCode,
            subtitle = when {
                question == null -> null
                !isExam && correctSoFar > 0 -> personal(t("questions_correct"), name).replace("{done}", "$correctSoFar")
                else -> t(if (isExam) "mode_exam" else "mode_practice")
            },
            packageId = subject.packageId,
            courseName = subject.name,
            progress = if (totalQuestions > 0) (index + 1f) / totalQuestions else null,
            onBack = ::leave,
            crumbs = listOf(Crumb(packageCrumb(subject.packageId, ::t), ::leave)),
            backLabel = t("btn_back")
        ) {
            if (isExam) {
                TextButton(onClick = onTimerToggle, colors = ButtonDefaults.textButtonColors(contentColor = onBrand)) {
                    SwapIcon(if (isTimerActive) Icons.Default.PauseCircle else Icons.Default.PlayCircle, t("timer_pause"), Color.White)
                    Text(
                        "%d:%02d".format(timerSeconds / 60, timerSeconds % 60),
                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Black),
                        modifier = Modifier.padding(start = 8.dp)
                    )
                }
            }
            // Some subjects have hundreds of questions, so a student can stop at any time
            if (index < totalQuestions - 1 && selectedAnswers.isNotEmpty()) {
                TextButton(
                    onClick = onSubmit,
                    colors = ButtonDefaults.textButtonColors(contentColor = onBrand),
                    modifier = Modifier.testTag("question_finish")
                ) { Text(t("btn_finish"), fontWeight = FontWeight.Bold) }
            }
            if (question != null) {
                val isSaved = question.id in savedQuestions
                IconAction(if (isSaved) Icons.Default.Bookmark else Icons.Default.BookmarkBorder, t(if (isSaved) "btn_unsave" else "btn_save")) { viewModel.toggleSaveQuestion(question.id) }
            }
        }

        if (question == null) {
            EmptyStudyPage(t("questions_empty"), Icons.Default.Quiz, Modifier.weight(1f), t("browse_courses"), onExit)
            return@Column
        }

        StepSlider(index to question, { it.first }, Modifier.weight(1f)) { (index, question) ->
            val chosen = selectedAnswers[question.id]
            val isRevealed = !isExam && question.id in revealedAnswers
            val scroll = rememberScrollState()
            LaunchedEffect(isRevealed) {
                if (isRevealed) {
                    withFrameNanos { } // wait until the explanation has its place
                    scroll.animateScrollTo(scroll.maxValue)
                }
            }
            Column(
                Modifier.fillMaxSize().verticalScroll(scroll).padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Text(
                    t("question_position").replace("{n}", "${index + 1}").replace("{total}", "$totalQuestions"),
                    style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                    color = mutedText
                )
                Text(
                    question.questionText,
                    // A long text in big letters would push the answers off the screen
                    style = if (question.questionText.length > 180) MaterialTheme.typography.bodyLarge
                        else MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
                    color = MaterialTheme.colorScheme.onSurface,
                    modifier = Modifier.padding(bottom = 8.dp)
                )
                Column(Modifier.selectableGroup(), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    listOf("A" to question.optionA, "B" to question.optionB, "C" to question.optionC, "D" to question.optionD)
                        .filter { it.second.isNotBlank() }
                        .forEach { (letter, text) ->
                            AnswerRow(
                                letter = letter,
                                text = text,
                                selected = chosen == letter,
                                result = if (isRevealed) letter.equals(question.correctOption, ignoreCase = true) else null,
                                color = look.color
                            ) { if (!isRevealed) onSelectOption(question.id, letter) }
                        }
                }
                // Opens like a blind, from the top down
                Reveal(isRevealed) {
                    val isRight = chosen.equals(question.correctOption, ignoreCase = true)
                    StudyCard(borderColor = if (isRight) EmeraldPrimary else lineColor) {
                        Text(
                            if (isRight) personal(t("answer_right"), name) else t("answer_is").replace("{answer}", question.correctOption),
                            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Black),
                            color = accentText
                        )
                        if (question.explanation.isNotBlank()) {
                            Text(
                                question.explanation,
                                style = MaterialTheme.typography.bodyLarge,
                                color = MaterialTheme.colorScheme.onSurface,
                                modifier = Modifier.padding(top = 8.dp)
                            )
                        }
                    }
                }
            }
        }

        Row(Modifier.fillMaxWidth().padding(16.dp), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            if (index > 0) {
                GlassButton(t("btn_previous"), null, "question_previous", Modifier.weight(1f), onClick = onPrevious)
            }
            val isLast = index == totalQuestions - 1
            val mustCheck = !isExam && !isRevealed && chosen != null
            PrimaryButton(
                t(if (mustCheck) "btn_check_answer" else if (isLast) "btn_see_result" else if (chosen == null) "btn_skip" else "btn_next"),
                null, if (mustCheck) "reveal_answer_button" else if (isLast) "submit_exam_button" else "question_next", Modifier.weight(1f)
            ) { if (mustCheck) onRevealAnswer(question.id) else if (isLast) onSubmit() else onNext() }
        }
    }
}

/** [result] is null until the answer is checked, then says if this option is the right one. */
@Composable
private fun AnswerRow(letter: String, text: String, selected: Boolean, result: Boolean?, color: Color, onClick: () -> Unit) {
    val dark = isDarkSurface
    val right = result == true
    val wrong = result == false && selected
    val accent = when {
        right -> Color(0xFF047857)
        wrong -> Color(0xFFB91C1C)
        else -> color
    }
    Surface(
        shape = ControlShape,
        color = when {
            right -> if (dark) Color(0xFF0B3B32) else Color(0xFFD1FAE5)
            wrong -> if (dark) Color(0xFF4C1519) else Color(0xFFFEE2E2)
            else -> glassColor
        },
        border = BorderStroke(if (selected || right) 2.dp else 1.dp, if (selected || right) accent else lineColor),
        modifier = Modifier
            .fillMaxWidth()
            .clip(ControlShape)
            .selectable(selected, role = Role.RadioButton, onClick = onClick)
            .testTag("answer_$letter")
    ) {
        Row(
            Modifier.heightIn(min = 60.dp).padding(horizontal = 16.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            val filled = selected || right
            Box(
                Modifier.size(34.dp).clip(CircleShape).background(if (filled) accent else if (dark) Color(0xFF334155) else Color(0xFFE2E8F0)),
                contentAlignment = Alignment.Center
            ) {
                when {
                    right -> Icon(Icons.Default.Check, contentDescription = null, tint = Color.White, modifier = Modifier.size(24.dp))
                    wrong -> Icon(Icons.Default.Close, contentDescription = null, tint = Color.White, modifier = Modifier.size(24.dp))
                    else -> Text(letter, fontWeight = FontWeight.Bold, color = if (filled) Color.White else MaterialTheme.colorScheme.onSurface)
                }
            }
            Text(text, style = MaterialTheme.typography.bodyLarge, color = MaterialTheme.colorScheme.onSurface, modifier = Modifier.weight(1f))
        }
    }
}

@Composable
fun ScoreResultModal(percent: Int, correct: Int, total: Int, name: String = "", currentLang: String = "en", onDismiss: () -> Unit) {
    fun t(key: String) = TranslationManager.get(key, currentLang)
    val shownPercent = remember { Animatable(0f) }
    LaunchedEffect(Unit) { shownPercent.animateTo(percent.toFloat(), tween(1100, easing = FastOutSlowInEasing)) }

    GlassDialog(onDismiss = onDismiss, actions = { PrimaryButton(t("result_done"), null, "result_continue_button", Modifier.fillMaxWidth(), onClick = onDismiss) }) {
        // A success moment, so this one is centred
        Column(Modifier.fillMaxWidth(), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(16.dp)) {
            Box(Modifier.size(128.dp), contentAlignment = Alignment.Center) {
                if (percent >= 60) CompletionParticleEffect(Modifier.matchParentSize())
                CircularProgressIndicator(
                    progress = { shownPercent.value / 100f },
                    modifier = Modifier.fillMaxSize(),
                    color = if (percent >= 50) EmeraldPrimary else Color(0xFFF59E0B),
                    trackColor = lineColor,
                    strokeWidth = 10.dp,
                    strokeCap = StrokeCap.Round
                )
                Text("${shownPercent.value.toInt()}%", style = MaterialTheme.typography.displayLarge)
            }
            Text(
                personal(t(if (percent >= 75) "score_great" else if (percent >= 50) "score_good" else "score_again"), name),
                style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Black), textAlign = TextAlign.Center
            )
            Text(
                t("score_line").replace("{done}", "$correct").replace("{total}", "$total").replace("{points}", "${correct * 10}"),
                style = MaterialTheme.typography.bodyLarge, color = mutedText, textAlign = TextAlign.Center
            )
        }
    }
}
