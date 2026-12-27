package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import kotlinx.coroutines.launch
import kotlinx.coroutines.coroutineScope
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.animation.core.AnimationVector1D
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.togetherWith
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.fadeOut
import androidx.compose.animation.fadeIn
import androidx.compose.animation.SizeTransform
import androidx.compose.animation.AnimatedContent
import androidx.compose.runtime.DisposableEffect
import androidx.activity.compose.BackHandler
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.relocation.BringIntoViewRequester
import androidx.compose.foundation.relocation.bringIntoViewRequester
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.runtime.withFrameNanos
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.geometry.RoundRect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathFillType
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.LayoutCoordinates
import androidx.compose.ui.layout.boundsInWindow
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.LiveRegionMode
import androidx.compose.ui.semantics.liveRegion
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.IntSize
import androidx.compose.ui.unit.dp
import com.example.data.ProductCatalog
import kotlinx.coroutines.delay
import com.example.ui.StudyViewModel
import com.example.ui.TranslationManager
import com.example.ui.screens.OfficialTextbookRegistry
import com.example.ui.theme.CardShape
import com.example.ui.theme.ControlShape
import com.example.ui.theme.EmeraldPrimary
import com.example.ui.theme.accentText
import com.example.ui.theme.mutedText

enum class TourPlace { Home, Course, Menu }

/** One stop of the tour. The words are in tour_[id] and tour_[id]_text. */
class TourStep(val id: String, val place: TourPlace)

@OptIn(ExperimentalFoundationApi::class)
private class TourSpot(val scroller: BringIntoViewRequester, var place: LayoutCoordinates? = null)

private val spots = mutableMapOf<String, TourSpot>()

internal fun spotBounds(id: String): Rect? = spots[id]?.place?.takeIf { it.isAttached }?.boundsInWindow()?.takeIf { it.width > 0f && it.height > 0f }

/** What these buttons do shows on the whole page, so it stays light and the words keep to the edge. */
private val changesThePage = setOf("note_settings", "note_size", "note_paper", "theme", "language", "book_turn", "book_zoom", "book_dark", "doc_words", "doc_letters")

/** Marks a real button that the tour can point at. */
@OptIn(ExperimentalFoundationApi::class)
@Composable
fun Modifier.tourSpot(id: String): Modifier {
    val spot = remember(id) { TourSpot(BringIntoViewRequester()) }
    // A place leads to its whole page, which must not stay in the memory after it is gone
    DisposableEffect(id) { onDispose { if (spots[id] === spot) spots.remove(id) } }
    return bringIntoViewRequester(spot.scroller).onGloballyPositioned {
        spot.place = it
        spots[id] = spot
    }
}

/** Only what this student really has: an option with nothing in it is not on the tour. */
@Composable
private fun tourSteps(viewModel: StudyViewModel): List<TourStep> {
    val tour = viewModel.tour.collectAsState().value ?: return emptyList()
    val content by viewModel.subjectContent.collectAsState()
    val hasStreak = viewModel.studyDays.collectAsState().value.streak > 0
    return remember(tour.subject.id, tour.hasUpNext, content, hasStreak) {
        val questionsOnly = ProductCatalog.familyOf(tour.subject.packageId) in setOf("exit_exam", "coc", "uat")
        val hasBook = !questionsOnly && OfficialTextbookRegistry.booksFor(tour.subject).isNotEmpty()
        listOfNotNull(
            TourStep("welcome", TourPlace.Home),
            TourStep("next", TourPlace.Home).takeIf { tour.hasUpNext },
            TourStep("subject", TourPlace.Home),
            TourStep("notes", TourPlace.Course).takeIf { !questionsOnly && content?.notes != 0 },
            TourStep("exams", TourPlace.Course).takeIf { content?.questions != 0 },
            TourStep("cards", TourPlace.Course).takeIf { !questionsOnly && content?.flashcards != 0 },
            TourStep("book", TourPlace.Course).takeIf { hasBook },
            TourStep("timer", TourPlace.Menu), TourStep("calendar", TourPlace.Menu), TourStep("grades", TourPlace.Menu),
            TourStep("calculator", TourPlace.Menu), TourStep("graph", TourPlace.Menu), TourStep("documents", TourPlace.Menu), TourStep("scanner", TourPlace.Menu), TourStep("saved", TourPlace.Menu), TourStep("profile", TourPlace.Menu),
            TourStep("streak", TourPlace.Home).takeIf { hasStreak }, TourStep("theme", TourPlace.Home), TourStep("language", TourPlace.Home), TourStep("menu", TourPlace.Home)
        )
    }
}

/** Opens the page that the current stop is on, and closes it again after the stop. */
@Composable
fun TourGuide(viewModel: StudyViewModel) {
    val tour = viewModel.tour.collectAsState().value ?: return
    val step = tourSteps(viewModel).firstOrNull { it.id == tour.step }
    if (step == null) { // the subject turned out not to have this, so the tour goes on with the tools
        LaunchedEffect(tour.step) { viewModel.goToTourStep("timer") }
        return
    }
    LaunchedEffect(step.place) {
        if (step.place == TourPlace.Course) TappedCard.bounds = spots["subject"]?.place?.takeIf { it.isAttached }?.boundsInWindow()
        viewModel.showStudyOptionsModal.value = step.place == TourPlace.Course
        viewModel.isToolsSidebarOpen.value = step.place == TourPlace.Menu
    }
    if (step.place != TourPlace.Course) TourOverlay(viewModel)
}

/** The course popup is its own window and needs its own overlay. */
@Composable
fun TourOverlay(viewModel: StudyViewModel) {
    val tour = viewModel.tour.collectAsState().value ?: return
    val steps = tourSteps(viewModel).map { it.id }
    SpotTour(steps, steps.indexOf(tour.step), viewModel.currentLanguage.value, viewModel.studentName.collectAsState().value, viewModel::goToTourStep, onEnd = viewModel::endTour)
}

/** The first visit to a page shows what its buttons do. [onStop] tells the page which stop it is on, and null at the end. */
@Composable
fun PageTour(viewModel: StudyViewModel, page: String, stops: List<String>, onEnd: () -> Unit = {}, onStop: (String?) -> Unit = {}) {
    val seen by viewModel.pageToursSeen.collectAsState()
    val mainTour by viewModel.tour.collectAsState()
    if (page in seen || mainTour != null) return
    FirstVisit(viewModel.currentLanguage.value, viewModel.studentName.collectAsState().value, stops, onStop) {
        viewModel.endPageTour(page)
        onEnd()
    }
}

/** The short tour of a page that has not been seen yet. */
@Composable
fun FirstVisit(lang: String, name: String, stops: List<String>, onStop: (String?) -> Unit, onEnd: () -> Unit) {
    if (stops.isEmpty()) return
    var chosen by rememberSaveable { mutableStateOf<String?>(null) }
    val first by rememberUpdatedState(stops.first())
    LaunchedEffect(Unit) {
        delay(500) // the page slides in first, and may get more to show meanwhile
        if (chosen == null) chosen = first
    }
    val stop = chosen ?: return
    LaunchedEffect(stop) { onStop(stop) }
    SpotTour(stops, stops.indexOf(stop).coerceAtLeast(0), lang, name, { chosen = it }, doneKey = "tour_close") {
        onStop(null)
        onEnd()
    }
}

/** The page goes dark except for the thing the tour talks about, with a few words beside it. */
@OptIn(ExperimentalFoundationApi::class)
@Composable
private fun SpotTour(steps: List<String>, index: Int, language: String, name: String, onStep: (String) -> Unit, doneKey: String = "tour_done", onEnd: () -> Unit) {
    val id = steps.getOrNull(index) ?: return
    // The tour shows the page in another language for a moment, and its own words stay readable meanwhile
    val lang = remember { language }
    fun t(key: String) = TranslationManager.get(key, lang)

    val here = remember { arrayOfNulls<LayoutCoordinates>(1) }
    var size by remember { mutableStateOf(IntSize.Zero) }
    var cardHeight by remember { mutableStateOf(0) }
    var hole by remember { mutableStateOf<Rect?>(null) }

    LaunchedEffect(id, size) {
        if (id == "welcome") {
            hole = null
            return@LaunchedEffect
        }
        var hasScrolled = false
        // The menu slides in and the popup grows, so the place is followed until they stand still
        val start = withFrameNanos { it }
        var now = start
        while (now - start < 900_000_000L) {
            val spot = spots[id]
            val place = spot?.place?.takeIf { it.isAttached }
            val page = here[0]?.takeIf { it.isAttached }
            if (place != null && page != null) {
                if (!hasScrolled) {
                    hasScrolled = true
                    spot.scroller.bringIntoView()
                }
                hole = place.boundsInWindow().translate(-page.boundsInWindow().topLeft).takeIf { it.width > 0f && it.height > 0f }
            }
            now = withFrameNanos { it }
        }
        if (spots[id]?.place?.isAttached != true) hole = null
    }

    fun goTo(next: Int) {
        if (next < 0) return onEnd()
        val stop = steps.getOrNull(next)
        if (stop == null) onEnd() else onStep(stop)
    }
    BackHandler { goTo(index - 1) }

    val density = LocalDensity.current
    val gap = with(density) { 16.dp.toPx() }
    val middle = Rect(Offset(size.width / 2f, size.height / 2f), 0f)
    // Read while drawing and on a tap only, so the moving light never recomposes the page
    val light = remember { FlowingLight() }
    val lightGoal = hole?.inflate(gap / 4) ?: middle
    LaunchedEffect(lightGoal, size) { if (size != IntSize.Zero) light.flowTo(lightGoal) }
    val goOn by rememberUpdatedState { goTo(index + 1) }
    val dark by animateFloatAsState(when { size == IntSize.Zero -> 0f; id in changesThePage -> 0.2f; else -> 0.68f }, tween(200), label = "tourDark")
    val cardTop = when (val spot = hole) {
        null -> (size.height - cardHeight) / 2f
        else -> when {
            id in changesThePage -> if (spot.center.y < size.height / 2f) size.height - cardHeight - gap else gap
            spot.bottom + gap * 2 + cardHeight <= size.height -> spot.bottom + gap
            spot.top - gap * 2 - cardHeight >= 0f -> spot.top - gap - cardHeight
            spot.center.y > size.height / 2f -> gap
            else -> size.height - cardHeight - gap
        }
    }.coerceAtLeast(0f)
    val top = animateDpAsState(with(density) { cardTop.toDp() }, spring(0.85f, 380f), label = "tourCard")

    val opened = remember { Animatable(0f) }
    LaunchedEffect(size != IntSize.Zero) { if (size != IntSize.Zero) opened.animateTo(1f, spring(0.75f, 380f)) }
    val progress by animateFloatAsState((index + 1f) / steps.size, spring(0.9f, 200f), label = "tourProgress")

    Box(
        Modifier
            .fillMaxSize()
            .onGloballyPositioned { here[0] = it }
            .onSizeChanged { size = it }
            .drawBehind {
                val light = light.bounds
                // Also behind the clock and the buttons of the phone
                val page = Rect(-400f, -400f, this.size.width + 400f, this.size.height + 400f)
                val corner = CornerRadius(24.dp.toPx())
                val window = Path().apply {
                    fillType = PathFillType.EvenOdd
                    addRect(page)
                    if (light.width > 1f) addRoundRect(RoundRect(light, corner))
                }
                drawPath(window, Color.Black.copy(alpha = dark))
                if (light.width > 1f) drawRoundRect(EmeraldPrimary, light.topLeft, light.size, corner, style = Stroke(3.dp.toPx()))
            }
            .pointerInput(Unit) { detectTapGestures { if (light.bounds.contains(it)) goOn() } }
            .testTag("tour")
    ) {
        Surface(
            shape = CardShape, color = MaterialTheme.colorScheme.background, contentColor = MaterialTheme.colorScheme.onSurface,
            modifier = Modifier
                .align(Alignment.TopCenter).offset { IntOffset(0, top.value.roundToPx()) }
                .padding(horizontal = 16.dp).widthIn(max = 480.dp).fillMaxWidth()
                .onSizeChanged { cardHeight = it.height }
                .graphicsLayer { alpha = opened.value.coerceIn(0f, 1f); scaleX = 0.92f + 0.08f * opened.value; scaleY = scaleX }
                .pointerInput(Unit) { detectTapGestures { } }
        ) {
            Column(Modifier.frosted().glassLight(CardShape).padding(16.dp)) {
                LinearProgressIndicator(
                    progress = { progress }, color = EmeraldPrimary, trackColor = lineColor, strokeCap = StrokeCap.Round, drawStopIndicator = {},
                    modifier = Modifier.fillMaxWidth().height(4.dp)
                )
                AnimatedContent(
                    index to id, Modifier.weight(1f, fill = false), contentKey = { it.second }, label = "tourWords",
                    transitionSpec = {
                        val way = if (targetState.first >= initialState.first) 1 else -1
                        (slideInHorizontally(spring(0.85f, 320f)) { it / 3 * way } + fadeIn(tween(220, 60))) togetherWith
                            (slideOutHorizontally(spring(0.9f, 320f)) { -it / 3 * way } + fadeOut(tween(120))) using SizeTransform(clip = false) { _, _ -> spring(0.9f, 380f) }
                    }
                ) { (_, id) ->
                    Column(
                        Modifier.fillMaxWidth().padding(vertical = 16.dp).heightIn(max = 320.dp).verticalScroll(rememberScrollState()).semantics { liveRegion = LiveRegionMode.Polite },
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Text(personal(t("tour_$id"), name), style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold), modifier = Modifier.testTag("tour_title"))
                        Text(t("tour_${id}_text"), style = MaterialTheme.typography.bodyLarge, color = mutedText)
                    }
                }
                val isLast = index == steps.lastIndex
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    if (!isLast) TextButton(onClick = onEnd, shape = ControlShape, border = BorderStroke(1.dp, controlLine), modifier = Modifier.heightIn(min = 48.dp).testTag("tour_skip")) {
                        Text(t("tour_skip"), style = MaterialTheme.typography.titleMedium, color = accentText)
                    }
                    Spacer(Modifier.weight(1f))
                    PrimaryButton(t(when { id == "welcome" -> "tour_start"; isLast -> doneKey; else -> "btn_next" }), null, "tour_next") { goTo(index + 1) }
                }
            }
        }
    }
}

/** The light runs like water: the edge in front is quick and the one behind follows, so it stretches on the way and draws together where it stops. */
private class FlowingLight {
    private val left = Animatable(0f)
    private val top = Animatable(0f)
    private val right = Animatable(0f)
    private val bottom = Animatable(0f)
    private var isPlaced = false
    val bounds get() = Rect(left.value, top.value, maxOf(left.value, right.value), maxOf(top.value, bottom.value))

    suspend fun flowTo(goal: Rect) = coroutineScope {
        if (!isPlaced) { // the first light opens where it is needed
            isPlaced = true
            left.snapTo(goal.center.x); right.snapTo(goal.center.x)
            top.snapTo(goal.center.y); bottom.snapTo(goal.center.y)
        }
        fun flow(edge: Animatable<Float, AnimationVector1D>, to: Float, isInFront: Boolean) =
            launch { edge.animateTo(to, spring(if (isInFront) 0.78f else 0.9f, if (isInFront) 420f else 170f)) }
        flow(left, goal.left, goal.left < left.value)
        flow(right, goal.right, goal.right > right.value)
        flow(top, goal.top, goal.top < top.value)
        flow(bottom, goal.bottom, goal.bottom > bottom.value)
    }
}
