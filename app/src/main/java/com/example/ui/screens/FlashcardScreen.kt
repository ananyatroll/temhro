package com.example.ui.screens

import com.example.ui.components.StepSlider
import com.example.ui.components.Crumb
import com.example.ui.theme.onBrand
import com.example.ui.components.IconAction
import com.example.ui.components.PrimaryButton
import com.example.ui.components.GlassButton
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.BookmarkBorder
import com.example.ui.theme.accentText
import com.example.ui.theme.CardShape
import androidx.activity.compose.BackHandler
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.Layers
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Shuffle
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
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.ads.AdsManager
import com.example.data.Flashcard
import com.example.data.StudySubject
import com.example.ui.components.glassBorder
import com.example.ui.components.glassColor
import com.example.ui.components.glassPage
import com.example.ui.StudyViewModel
import com.example.ui.TranslationManager
import com.example.ui.components.ChipRow
import com.example.ui.components.CourseIcon
import com.example.ui.components.EmptyStudyPage
import com.example.ui.components.ListSkeleton
import com.example.ui.components.ChoiceChip
import com.example.ui.components.TopBar
import com.example.ui.components.cardColor
import com.example.ui.components.personal
import com.example.ui.components.withoutCourseCode
import com.example.ui.theme.mutedText

private val unitPattern = Regex("""(?:Unit|Chapter)\s+\d+(?:\s*:\s*[^,)\]]+)?""", RegexOption.IGNORE_CASE)
private val unitNumberPattern = Regex("""(?:Unit|Chapter)\s+(\d+)""", RegexOption.IGNORE_CASE)

/** The card's unit, e.g. "Unit 3: Cells", or null when the card names none. */
internal fun unitOf(card: Flashcard): String? {
    val raw = card.unit.trim().takeIf { it.isNotEmpty() && !it.startsWith("All", ignoreCase = true) }
        ?: (unitPattern.find(card.front) ?: unitPattern.find(card.back))?.value?.trim()
    // Some units end in " - Card 12", which would give every card its own unit
    return raw?.replace(Regex("""\s*[-,]?\s*Card \d+.*$"""), "")
}

private fun unitKey(unit: String): String = unitNumberPattern.find(unit)?.groupValues?.get(1) ?: unit.lowercase()

@Composable
fun FlashcardScreen(viewModel: StudyViewModel) {
    val subjects by viewModel.subjects.collectAsState()
    val openId by viewModel.showFlashcardSubjectDetailId.collectAsState()
    val active by viewModel.activeSubject.collectAsState()
    val open = subjects.firstOrNull { it.id == (openId ?: active?.id) }?.takeUnless(viewModel::isSubjectLocked)
    if (open != null) FlashcardDeck(open, viewModel) else FlashcardSubjects(subjects, viewModel)
}

@Composable
private fun FlashcardSubjects(subjects: List<StudySubject>, viewModel: StudyViewModel) {
    val lang by viewModel.currentLanguage.collectAsState()
    val name by viewModel.studentName.collectAsState()
    val known by viewModel.cardMasteredSet.collectAsState()
    val totals by viewModel.flashcardTotals.collectAsState()
    val isLoading by viewModel.isLibraryLoading.collectAsState()
    val packageId = viewModel.userProgress.collectAsState().value.activePackageId ?: "euee"
    val context = LocalContext.current
    fun t(key: String) = TranslationManager.get(key, lang)
    fun goHome() {
        val activity = AdsManager.findActivity(context)
        if (activity != null) AdsManager.showInterstitialIfAllowed(activity) { viewModel.currentTab.value = "home" }
        else viewModel.currentTab.value = "home"
    }
    BackHandler { goHome() }

    Column(Modifier.fillMaxSize().glassPage()) {
        TopBar(
            title = t("flashcards_title"),
            subtitle = personal(t("cards_known"), name).replace("{done}", "${known.size}"),
            packageId = packageId,
            icon = Icons.Default.Layers,
            onBack = ::goHome,
            backLabel = t("btn_back")
        )
        when {
            subjects.isEmpty() && isLoading -> ListSkeleton(rows = 6, modifier = Modifier.padding(16.dp))
            subjects.isEmpty() -> EmptyStudyPage(t("cards_empty"), Icons.Default.Layers, action = t("browse_courses"), onAction = ::goHome)
            else -> LazyColumn(contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                items(subjects.sortedBy(viewModel::isSubjectLocked), key = { it.id }) { subject ->
                    val count = totals?.let { it[subject.id] ?: 0 }
                    val locked = viewModel.isSubjectLocked(subject)
                    Surface(
                        onClick = {
                            if (viewModel.checkFreeTrialAccess(subject)) {
                                viewModel.activeSubject.value = subject
                                viewModel.showFlashcardSubjectDetailId.value = subject.id
                                viewModel.selectedGradeFilter.value = "All"
                                viewModel.selectedFlashcardUnit.value = "All"
                                viewModel.currentFlashcardIndex.value = 0
                                viewModel.isFlashcardFlipped.value = false
                            }
                        },
                        enabled = count != 0,
                        shape = CardShape,
                        color = glassColor,
                        border = glassBorder
                    ) {
                        Row(Modifier.fillMaxWidth().padding(16.dp), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                            CourseIcon(subject.name, size = 48.dp, isLocked = locked)
                            Column(Modifier.weight(1f)) {
                                Text(
                                    subject.name.withoutCourseCode,
                                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                if (count != null) {
                                    Text(
                                        if (count == 0) t("status_coming_soon") else t("cards_count").replace("{total}", "$count"),
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = mutedText
                                    )
                                }
                            }
                            if (count != 0) {
                                Icon(
                                    if (locked) Icons.Default.Lock else Icons.AutoMirrored.Filled.KeyboardArrowRight,
                                    contentDescription = if (locked) t("badge_premium_locked") else null,
                                    tint = mutedText
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun FlashcardDeck(subject: StudySubject, viewModel: StudyViewModel) {
    val lang by viewModel.currentLanguage.collectAsState()
    val name by viewModel.studentName.collectAsState()
    val allCards by viewModel.subjectFlashcards.collectAsState()
    val grade by viewModel.selectedGradeFilter.collectAsState()
    val unit by viewModel.selectedFlashcardUnit.collectAsState()
    val index by viewModel.currentFlashcardIndex.collectAsState()
    val isFlipped by viewModel.isFlashcardFlipped.collectAsState()
    val masteredIds by viewModel.cardMasteredSet.collectAsState()
    val hardIds by viewModel.cardDifficultSet.collectAsState()
    val savedIds by viewModel.savedFlashcardsSet.collectAsState()
    val content by viewModel.subjectContent.collectAsState()
    var show by remember(subject.id) { mutableStateOf("all") }
    var shuffle by remember(subject.id) { mutableIntStateOf(0) }
    fun t(key: String) = TranslationManager.get(key, lang)
    val look = packageLook(subject.packageId)

    LaunchedEffect(subject.id) {
        if (viewModel.activeSubject.value?.id != subject.id) viewModel.activeSubject.value = subject
    }
    fun goTo(position: Int) {
        viewModel.currentFlashcardIndex.value = position
        viewModel.isFlashcardFlipped.value = false
    }
    BackHandler { viewModel.showAllFlashcardSubjects() }

    val cards = remember(allCards, subject.id) { allCards.orEmpty().filter { it.subjectId == subject.id } }
    val grades = remember(cards) { cards.map { it.gradeLevel }.filter { it.startsWith("Grade") }.distinct().sortedBy { it.filter(Char::isDigit).toIntOrNull() ?: 0 } }
    val gradeCards = remember(cards, grade) { if (grade in grades) cards.filter { it.gradeLevel == grade || it.gradeLevel == "General" } else cards }
    val units = remember(gradeCards) { gradeCards.mapNotNull(::unitOf).distinctBy(::unitKey).sortedBy { unitKey(it).toIntOrNull() ?: 999 } }
    // Unit 1 means something else in every grade, so units wait until a grade is chosen
    val offersUnits = units.size > 1 && (grades.size < 2 || grade in grades)
    val inUnit = remember(gradeCards, unit, offersUnits, shuffle) {
        val picked = if (!offersUnits || unit == "All") gradeCards else gradeCards.filter { card -> unitOf(card)?.let(::unitKey) == unitKey(unit) }
        picked.shuffled(java.util.Random((subject.id.hashCode() + shuffle).toLong()))
    }
    fun isKnown(card: Flashcard) = card.id in masteredIds || card.isKnown
    val deck = remember(inUnit, show, masteredIds, hardIds) {
        when (show) {
            "learn" -> inUnit.filterNot(::isKnown)
            "hard" -> inUnit.filter { it.id in hardIds }
            "known" -> inUnit.filter(::isKnown)
            else -> inUnit
        }
    }
    val knownCount = remember(inUnit, masteredIds) { inUnit.count(::isKnown) }

    Column(Modifier.fillMaxSize().glassPage()) {
        TopBar(
            title = subject.name.withoutCourseCode,
            subtitle = if (inUnit.isEmpty()) null
                else personal(t("cards_progress"), name).replace("{done}", "$knownCount").replace("{total}", "${inUnit.size}"),
            packageId = subject.packageId,
            courseName = subject.name,
            progress = if (inUnit.isEmpty()) null else knownCount.toFloat() / inUnit.size,
            onBack = { viewModel.showAllFlashcardSubjects() },
            backLabel = t("flashcards_all_subjects"),
            backTag = "flashcards_all_subjects",
            crumbs = listOf(Crumb(packageCrumb(subject.packageId, ::t)) { viewModel.currentTab.value = "home" }, Crumb(t("flashcards_title")) { viewModel.showAllFlashcardSubjects() })
        ) {
            IconAction(Icons.Default.Shuffle, t("cards_shuffle")) { shuffle += 1; goTo(0) }
        }

        if (allCards == null) {
            ListSkeleton(rows = 5, modifier = Modifier.padding(16.dp))
            return@Column
        }
        if (cards.isEmpty()) {
            EmptyStudyPage(t("cards_empty"), Icons.Default.Layers, action = t("flashcards_all_subjects")) { viewModel.showAllFlashcardSubjects() }
            return@Column
        }

        Column(Modifier.padding(top = 12.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            if (grades.size > 1) {
                ChipRow {
                    (listOf("All") + grades).forEach { option ->
                        ChoiceChip(if (option == "All") t("filter_all_grades") else option, option == grade || (option == "All" && grade !in grades), look.color) {
                            viewModel.selectedGradeFilter.value = option
                            viewModel.selectedFlashcardUnit.value = "All"
                            goTo(0)
                        }
                    }
                }
            }
            if (offersUnits) {
                ChipRow {
                    ChoiceChip(t("filter_all_units"), unit == "All", look.color) { viewModel.selectedFlashcardUnit.value = "All"; goTo(0) }
                    units.forEach { option ->
                        ChoiceChip(option, unit != "All" && unitKey(option) == unitKey(unit), look.color) { viewModel.selectedFlashcardUnit.value = option; goTo(0) }
                    }
                }
            }
            ChipRow {
                listOf("all" to "cards_all", "learn" to "cards_to_learn", "hard" to "cards_hard", "known" to "cards_i_know").forEach { (id, label) ->
                    ChoiceChip(t(label), show == id, look.color, "cards_$id") { show = id; goTo(0) }
                }
            }
        }

        val position = index.coerceIn(0, (deck.size - 1).coerceAtLeast(0))
        val card = deck.getOrNull(position)
        if (card == null) {
            EmptyStudyPage(t("cards_none_here"), Icons.Default.Layers, Modifier.weight(1f), t("cards_show_all")) { show = "all"; goTo(0) }
            return@Column
        }

        fun rate(knows: Boolean) {
            if (knows && card.id !in masteredIds) viewModel.markFlashcardMastered(card.id)
            if (!knows && card.id !in hardIds) viewModel.markFlashcardDifficult(card.id)
            val isLast = position == deck.lastIndex
            if (knows && isLast) viewModel.triggerCompletionCelebration()
            // A card that leaves this list makes room for the next one at the same place
            val staysHere = when (show) {
                "all" -> true
                "known" -> knows
                else -> !knows
            }
            goTo(if (staysHere && !isLast) position + 1 else position)
        }

        Row(Modifier.fillMaxWidth().padding(start = 16.dp, end = 4.dp, top = 8.dp), verticalAlignment = Alignment.CenterVertically) {
            Text(
                t("card_position").replace("{n}", "${position + 1}").replace("{total}", "${deck.size}"),
                style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                color = mutedText,
                modifier = Modifier.weight(1f)
            )
            if ((content?.notes ?: 0) > 0) {
                TextButton(onClick = {
                    viewModel.navigateToSourceNote(subject.id, card.gradeLevel, unitPattern.find(unitOf(card).orEmpty())?.value?.substringBefore(":").orEmpty())
                }) { Text(t("cards_open_note"), color = MaterialTheme.colorScheme.onSurface) }
            }
            val isSaved = card.id in savedIds
            IconAction(if (isSaved) Icons.Default.Bookmark else Icons.Default.BookmarkBorder, t(if (isSaved) "btn_unsave" else "btn_save"), tint = if (isSaved) accentText else mutedText) { viewModel.toggleSaveFlashcard(card.id) }
        }

        StepSlider(position to card, { it.first }, Modifier.weight(1f)) { (_, card) ->
            Box(Modifier.padding(horizontal = 16.dp)) {
                FlippableCard(card, isFlipped, look.color, t("cards_question"), t("cards_answer"), t("cards_tap")) {
                    viewModel.isFlashcardFlipped.value = !isFlipped
                }
            }
        }

        Row(Modifier.fillMaxWidth().padding(16.dp), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            if (isFlipped) {
                GlassButton(t("cards_still_learning"), null, "card_hard", Modifier.weight(1f)) { rate(knows = false) }
                PrimaryButton(t("cards_i_know_it"), null, "card_known", Modifier.weight(1f)) { rate(knows = true) }
            } else {
                GlassButton(t("btn_previous"), null, "card_previous", Modifier.weight(1f), enabled = position > 0) { goTo(position - 1) }
                PrimaryButton(t("btn_next"), null, "card_next", Modifier.weight(1f), enabled = position < deck.lastIndex) { goTo(position + 1) }
            }
        }
    }
}

@Composable
private fun FlippableCard(card: Flashcard, isFlipped: Boolean, color: Color, questionLabel: String, answerLabel: String, tapLabel: String, onFlip: () -> Unit) {
    val rotation by animateFloatAsState(
        if (isFlipped) 180f else 0f,
        spring(dampingRatio = 0.82f, stiffness = Spring.StiffnessMediumLow),
        label = "flip"
    )
    val showsBack = rotation > 90f
    Surface(
        shape = CardShape,
        color = if (showsBack) cardColor else color,
        contentColor = if (showsBack) MaterialTheme.colorScheme.onSurface else onBrand,
        border = BorderStroke(2.dp, color),
        modifier = Modifier
            .fillMaxSize()
            .graphicsLayer {
                rotationY = rotation
                cameraDistance = 14f * density
            }
            .clickable(remember { MutableInteractionSource() }, indication = null, onClick = onFlip)
            .testTag("flashcard")
    ) {
        Column(
            Modifier.graphicsLayer { if (showsBack) rotationY = 180f }.padding(16.dp),
        ) {
            Row(Modifier.fillMaxWidth()) {
                Text(if (showsBack) answerLabel else questionLabel, style = MaterialTheme.typography.labelLarge, modifier = Modifier.weight(1f))
                if (card.gradeLevel.startsWith("Grade")) Text(card.gradeLevel, style = MaterialTheme.typography.labelLarge)
            }
            Box(Modifier.weight(1f).fillMaxWidth(), contentAlignment = Alignment.CenterStart) {
                Text(
                    if (showsBack) card.back else card.questionText,
                    style = if (showsBack) MaterialTheme.typography.bodyLarge else MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
                    modifier = Modifier.verticalScroll(rememberScrollState()).padding(vertical = 12.dp)
                )
            }
            if (!showsBack) Text(tapLabel, style = MaterialTheme.typography.bodyMedium)
        }
    }
}
