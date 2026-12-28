package com.example.ui.screens

import com.example.ui.components.StudyClock
import com.example.ui.components.bounces
import com.example.ui.components.WaterList
import com.example.ui.components.liquidPath
import com.example.ui.components.foam
import com.example.ui.components.watercolour
import androidx.compose.ui.graphics.drawscope.clipPath
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.ClipOp
import androidx.compose.ui.geometry.isSpecified
import androidx.compose.ui.geometry.RoundRect
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.runtime.derivedStateOf
import androidx.compose.foundation.interaction.PressInteraction
import androidx.compose.animation.core.tween
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.animateColorAsState
import com.example.ui.components.WaterButton
import kotlinx.coroutines.delay
import com.example.ui.Effects
import com.example.ui.Effect
import androidx.compose.ui.platform.LocalView
import androidx.compose.material.icons.filled.ChevronRight
import com.example.ui.components.GlassCard
import androidx.compose.runtime.saveable.rememberSaveable
import com.example.ui.components.PageTour
import com.example.ui.components.tourSpot
import com.example.ui.components.tourTries
import com.example.ui.components.TourPlay
import com.example.data.unitsInOrder
import com.example.data.unitKey
import com.example.data.shortUnitName
import com.example.ui.components.PickerOption
import com.example.ui.components.Picker
import com.example.ui.components.NoScreenshots
import com.example.ui.components.lineColor
import androidx.compose.ui.unit.sp
import com.example.ui.components.ListRow
import com.example.ui.components.StepSlider
import com.example.ui.components.Crumb
import com.example.ui.components.IconAction
import com.example.ui.components.PrimaryButton
import com.example.ui.components.OutlineButton
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.BookmarkBorder
import com.example.ui.theme.accentText
import androidx.activity.compose.BackHandler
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
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Layers
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Shuffle
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.Flashcard
import com.example.data.StudySubject
import com.example.ui.components.studyPage
import com.example.ui.StudyViewModel
import com.example.ui.TranslationManager
import com.example.ui.components.CourseIcon
import com.example.ui.components.EmptyStudyPage
import com.example.ui.components.ListSkeleton
import com.example.ui.components.TopBar
import com.example.ui.components.personal
import com.example.ui.components.withoutCourseCode
import com.example.ui.theme.mutedText

private val unitPattern = Regex("""(?:Unit|Chapter)\s+\d+(?:\s*:\s*[^,)\]]+)?""", RegexOption.IGNORE_CASE)

/** The card's unit, e.g. "Unit 3: Cells", or null when the card names none. */
internal fun unitOf(card: Flashcard): String? {
    val raw = card.unit.trim().takeIf { it.isNotEmpty() && !it.startsWith("All", ignoreCase = true) }
        ?: (unitPattern.find(card.front) ?: unitPattern.find(card.back))?.value?.trim()
    // Some units end in " - Card 12", which would give every card its own unit
    return raw?.replace(Regex("""\s*[-,]?\s*Card \d+.*$"""), "")
}

@Composable
fun FlashcardScreen(viewModel: StudyViewModel) {
    NoScreenshots()
    val subjects by viewModel.subjectsAndCourses.collectAsState()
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
    val withCards by viewModel.subjectsWithFlashcards.collectAsState()
    val isLoading by viewModel.isLibraryLoading.collectAsState()
    val packageId = viewModel.userProgress.collectAsState().value.activePackageId ?: "euee"
    fun t(key: String) = TranslationManager.get(key, lang)
    fun goHome() { viewModel.currentTab.value = "home" }
    BackHandler { goHome() }

    Column(Modifier.fillMaxSize().studyPage()) {
        TopBar(
            title = t("flashcards_title"),
            subtitle = personal(t("cards_known"), name).replace("{done}", "${known.size}"),
            onBack = ::goHome,
            backLabel = t("btn_back")
        )
        when {
            subjects.isEmpty() && isLoading -> ListSkeleton(rows = 6, modifier = Modifier.padding(16.dp))
            subjects.isEmpty() -> EmptyStudyPage(t("cards_empty"), Icons.Default.Layers, action = t("browse_courses"), onAction = ::goHome)
            else -> WaterList(contentPadding = PaddingValues(vertical = 8.dp)) {
                items(subjects.sortedBy(viewModel::isSubjectLocked), key = { it.id }) { subject ->
                    val isEmpty = withCards?.let { subject.id !in it } ?: false
                    val locked = viewModel.isSubjectLocked(subject)
                    ListRow(
                        subject.name.withoutCourseCode,
                        t("status_coming_soon").takeIf { isEmpty },
                        "deck_${subject.id}", enabled = !isEmpty, isMuted = locked || isEmpty,
                        onClick = {
                            if (viewModel.checkFreeTrialAccess(subject)) {
                                viewModel.activeSubject.value = subject
                                viewModel.showFlashcardSubjectDetailId.value = subject.id
                                viewModel.selectedFlashcardUnit.value = "All"
                                viewModel.shuffleCards()
                            }
                        },
                        start = { CourseIcon(subject.name, size = 48.dp, isLocked = locked) }
                    ) { if (locked) Icon(Icons.Default.Lock, contentDescription = t("badge_premium_locked"), tint = mutedText) else if (!isEmpty) Icon(Icons.Default.ChevronRight, contentDescription = null, tint = mutedText) }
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
    val grade by viewModel.studyGrade.collectAsState()
    val unit by viewModel.selectedFlashcardUnit.collectAsState()
    val index by viewModel.currentFlashcardIndex.collectAsState()
    val isFlipped by viewModel.isFlashcardFlipped.collectAsState()
    val masteredIds by viewModel.cardMasteredSet.collectAsState()
    val hardIds by viewModel.cardDifficultSet.collectAsState()
    val savedIds by viewModel.savedFlashcardsSet.collectAsState()
    val content by viewModel.subjectContent.collectAsState()
    var show by rememberSaveable(subject.id) { mutableStateOf("all") }
    var tourStop by remember { mutableStateOf<String?>(null) }
    val order by viewModel.cardOrder.collectAsState()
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
    val grades = remember(cards) { cards.map { it.gradeLevel }.filter { it.startsWith("Grade") || it == "EUEE" }.distinct().sortedBy { it.filter(Char::isDigit).toIntOrNull() ?: 0 } }
    val gradeCards = remember(cards, grade) { if (grade in grades) cards.filter { it.gradeLevel == grade } else cards }
    val units = remember(gradeCards) { unitsInOrder(gradeCards.mapNotNullTo(HashSet(), ::unitOf)) }
    // Unit 1 means something else in every grade, so units wait until a grade is chosen
    val offersUnits = units.size > 1 && (grades.size < 2 || grade in grades)
    val inUnit = remember(gradeCards, unit, offersUnits, order) {
        val picked = if (!offersUnits || unit == "All") gradeCards else gradeCards.filter { card -> unitOf(card)?.let(::unitKey) == unitKey(unit) }
        picked.shuffled(java.util.Random(order.toLong()))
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

    Column(Modifier.fillMaxSize().studyPage()) {
        TopBar(
            title = subject.name.withoutCourseCode,
            subtitle = if (inUnit.isEmpty()) null
                else personal(t("cards_known"), name).replace("{done}", "$knownCount"),
            progress = if (inUnit.isEmpty()) null else knownCount.toFloat() / inUnit.size,
            onBack = { viewModel.showAllFlashcardSubjects() },
            backLabel = t("flashcards_all_subjects"),
            backTag = "flashcards_all_subjects",
            crumbs = listOf(Crumb(packageCrumb(subject.packageId, ::t)) { viewModel.currentTab.value = "home" }, Crumb(t("flashcards_title")) { viewModel.showAllFlashcardSubjects() })
        ) {
            IconAction(Icons.Default.Shuffle, t("cards_shuffle"), Modifier.tourSpot("card_shuffle"), onClick = viewModel::shuffleCards)
        }

        if (allCards == null) {
            ListSkeleton(rows = 5, modifier = Modifier.padding(16.dp))
            return@Column
        }
        if (cards.isEmpty()) {
            EmptyStudyPage(t("cards_empty"), Icons.Default.Layers, action = t("flashcards_all_subjects")) { viewModel.showAllFlashcardSubjects() }
            return@Column
        }

        Row(Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 4.dp).tourSpot("card_choose"), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            if (grades.size > 1) Picker(t("pick_grade"), (grades + "All").map { if (it == "All") PickerOption(it, t("filter_all_grades"), t("filter_grades_short")) else PickerOption(it, levelName(it, ::t)) }, if (grade in grades) grade else "All", "cards_grade", Modifier.weight(1f)) {
                viewModel.chooseStudyGrade(it)
                goTo(0)
            }
            if (offersUnits) Picker(t("pick_unit"), listOf(PickerOption("All", t("filter_all_units"), t("filter_units_short"))) + units.map { PickerOption(it, it, shortUnitName(it)) }, unit, "cards_unit", Modifier.weight(1f)) {
                viewModel.selectedFlashcardUnit.value = it
                goTo(0)
            }
            val piles = listOf("all" to "cards_all", "learn" to "cards_to_learn", "hard" to "cards_hard", "known" to "cards_i_know")
            Picker(t("pick_cards"), piles.map { (id, label) -> PickerOption(id, t(label), if (id == "all") t("filter_cards_short") else t(label)) }, show, "cards_pile", Modifier.weight(1f)) { show = it; goTo(0) }
        }

        val view = LocalView.current
        val position = index.coerceIn(0, (deck.size - 1).coerceAtLeast(0))
        val card = deck.getOrNull(position)
        if (card == null) {
            EmptyStudyPage(t("cards_none_here"), Icons.Default.Layers, Modifier.weight(1f), t("cards_show_all")) { show = "all"; goTo(0) }
            return@Column
        }

        LaunchedEffect(position, show, order) { if (show == "all") viewModel.cardShown(subject, position, position == deck.lastIndex) }
        StudyClock(viewModel, "cards", subject)
        fun rate(knows: Boolean) {
            viewModel.cardRated(subject, knows)
            Effects.play(view, if (knows) Effect.Right else Effect.Tap)
            if (knows && card.id !in masteredIds) viewModel.markFlashcardMastered(card.id)
            if (!knows && card.id !in hardIds) viewModel.markFlashcardDifficult(card.id)
            val isLast = position == deck.lastIndex
            if (knows && isLast) viewModel.triggerCompletionCelebration() else if (knows) viewModel.confirm("cards_i_know_it")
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
                t("card_position").replace("{n}", "${position + 1}"),
                style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                color = mutedText,
                modifier = Modifier.weight(1f)
            )
            if ((content?.notes ?: 0) > 0) {
                WaterButton(onClick = {
                    viewModel.navigateToSourceNote(subject.id, card.gradeLevel, unitOf(card).orEmpty())
                }) { Text(t("cards_open_note"), color = MaterialTheme.colorScheme.onSurface) }
            }
            val isSaved = (card.id in savedIds) != tourTries(tourStop, "card_save")
            IconAction(if (isSaved) Icons.Default.Bookmark else Icons.Default.BookmarkBorder, t(if (isSaved) "btn_unsave" else "btn_save"), Modifier.tourSpot("card_save"), tint = if (isSaved) accentText else mutedText) { viewModel.toggleSaveFlashcard(card.id) }
        }

        StepSlider(position to card, { it.first }, Modifier.weight(1f)) { (_, card) ->
            Box(Modifier.padding(horizontal = 16.dp).tourSpot("card_flip")) {
                // Another card starts on its question side; the old one must not turn back with the new answer on it
                key(card.id) {
                    FlippableCard(card, isFlipped, look.color, t("cards_question"), t("cards_answer"), t("cards_tap"), levelName(card.gradeLevel, ::t)) {
                        Effects.play(view, Effect.Flip)
                        viewModel.isFlashcardFlipped.value = !isFlipped
                    }
                }
            }
        }

        Row(Modifier.fillMaxWidth().padding(16.dp).tourSpot("card_rate"), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            if (isFlipped || tourStop == "card_rate") {
                OutlineButton(t("cards_still_learning"), null, "card_hard", Modifier.weight(1f)) { rate(knows = false) }
                PrimaryButton(t("cards_i_know_it"), null, "card_known", Modifier.weight(1f)) { rate(knows = true) }
            } else {
                OutlineButton(t("btn_previous"), null, "card_previous", Modifier.weight(1f), enabled = position > 0) { goTo(position - 1) }
                PrimaryButton(t("btn_next"), null, "card_next", Modifier.weight(1f), enabled = position < deck.lastIndex) { goTo(position + 1) }
            }
        }
    }
    TourPlay(tourStop, "card_flip") {
        try {
            viewModel.isFlashcardFlipped.value = true
            delay(2_000)
        } finally {
            viewModel.isFlashcardFlipped.value = false
        }
    }
    // The next card comes, but nothing is remembered about this one
    TourPlay(tourStop, "card_rate") {
        val start = index
        try {
            viewModel.isFlashcardFlipped.value = true
            delay(1_200)
            if (deck.size > 1) goTo((start + 1) % deck.size)
            delay(1_600)
        } finally {
            goTo(start)
        }
    }
    TourPlay(tourStop, "card_shuffle") { viewModel.shuffleCards() }
    if (deck.isNotEmpty()) PageTour(viewModel, "cards", listOf("card_choose", "card_flip", "card_rate", "card_shuffle", "card_save")) { tourStop = it }
}

@Composable
private fun FlippableCard(card: Flashcard, isFlipped: Boolean, color: Color, questionLabel: String, answerLabel: String, tapLabel: String, gradeLabel: String, onFlip: () -> Unit) {
    // The answer floods the question from where the finger was, and drains again
    val flood = remember { Animatable(if (isFlipped) 1f else 0f) }
    val finger = remember { arrayOf(Offset.Unspecified) }
    val source = remember { MutableInteractionSource() }
    LaunchedEffect(source) { source.interactions.collect { if (it is PressInteraction.Press) finger[0] = it.pressPosition } }
    LaunchedEffect(isFlipped) { flood.animateTo(if (isFlipped) 1f else 0f, tween(620, easing = FastOutSlowInEasing)) }
    val showsQuestion by remember { derivedStateOf { flood.value < 1f } }
    val showsAnswer by remember { derivedStateOf { flood.value > 0f } }
    val edge by animateColorAsState(if (isFlipped) color else lineColor, tween(400), label = "cardEdge")
    fun DrawScope.drop(): Path = liquidPath(Path(), finger[0].takeIf { it.isSpecified } ?: Offset(size.width / 2, size.height / 2), size, flood.value)

    GlassCard(
        source = source, border = BorderStroke(2.dp, edge), jolt = isFlipped,
        modifier = Modifier.fillMaxSize().clickable(source, indication = null, onClick = onFlip).testTag("flashcard")
    ) {
        Box {
            if (showsQuestion) Side(questionLabel, mutedText, card, gradeLabel, tapLabel, Modifier.drawWithContent {
                if (flood.value == 0f) drawContent() else clipPath(drop(), ClipOp.Difference) { this@drawWithContent.drawContent() }
            }) { Text(card.questionText, style = MaterialTheme.typography.headlineLarge.copy(lineHeight = 30.sp)) }
            if (showsAnswer) Side(answerLabel, accentText, card, gradeLabel, null, Modifier.drawWithContent {
                val body = Path().apply { addRoundRect(RoundRect(Rect(Offset.Zero, size), CornerRadius(28.dp.toPx()))) }
                if (flood.value == 1f) { watercolour(body, color, 0.5f); drawContent() }
                else {
                    val drop = drop()
                    clipPath(drop) { watercolour(body, color, 0.5f); this@drawWithContent.drawContent() }
                    clipPath(body) { foam(drop, 1f - flood.value) }
                }
            }) { Text(card.back, style = MaterialTheme.typography.bodyLarge) }
        }
    }
}

@Composable
private fun Side(label: String, labelColor: Color, card: Flashcard, gradeLabel: String, tapLabel: String?, modifier: Modifier, words: @Composable () -> Unit) {
    Column(modifier.fillMaxSize().padding(24.dp)) {
        Row(Modifier.fillMaxWidth()) {
            Text(label, style = MaterialTheme.typography.titleSmall, color = labelColor, modifier = Modifier.weight(1f))
            if (card.gradeLevel.startsWith("Grade")) Text(gradeLabel, style = MaterialTheme.typography.titleSmall, color = mutedText)
        }
        Box(Modifier.weight(1f).fillMaxWidth(), contentAlignment = Alignment.CenterStart) {
            Box(Modifier.bounces().verticalScroll(rememberScrollState()).padding(vertical = 16.dp)) { words() }
        }
        if (tapLabel != null) Text(tapLabel, style = MaterialTheme.typography.bodyMedium, color = mutedText)
    }
}
