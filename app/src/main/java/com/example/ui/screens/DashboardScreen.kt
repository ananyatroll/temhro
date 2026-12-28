package com.example.ui.screens

import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.map
import com.example.ui.components.catchesWater
import com.example.ui.components.boundsOnScreen
import androidx.compose.runtime.DisposableEffect
import androidx.compose.material.icons.filled.ArrowDownward
import com.example.update.Update
import androidx.compose.runtime.getValue
import androidx.compose.ui.platform.LocalContext
import androidx.compose.material.icons.filled.SystemUpdate
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.background
import androidx.compose.animation.core.spring
import androidx.compose.animation.scaleOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.fadeIn
import androidx.compose.animation.shrinkHorizontally
import androidx.compose.animation.expandHorizontally
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.material3.LocalContentColor
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.foundation.interaction.MutableInteractionSource
import com.example.ui.components.waterButton
import com.example.ui.components.bareWater
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.platform.LocalConfiguration
import com.example.ui.StreakPage
import kotlinx.coroutines.flow.first
import com.example.ui.components.LocalThemeWave
import com.example.ui.components.tourSpot
import com.example.ui.components.TourPlay
import com.example.update.Updates
import com.example.ui.components.TourTheme
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.Box
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.geometry.Offset
import androidx.compose.foundation.Canvas
import com.example.ui.theme.accentText
import com.example.ui.theme.LabelShape
import com.example.ui.components.hopsOnOpen
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.ExitCourses
import com.example.data.ProductCatalog
import com.example.data.shortUnitName
import com.example.data.StudySubject
import com.example.data.departmentCurriculum
import com.example.ui.StudyViewModel
import com.example.ui.TranslationManager
import com.example.ui.components.*
import com.example.ui.theme.*
import kotlinx.coroutines.delay

private val freshmanSemester1 = listOf(
    "freshman_nat_english_1", "freshman_nat_psychology", "freshman_nat_geography", "freshman_nat_critical_thinking",
    "freshman_nat_physical_fitness", "freshman_nat_maths", "freshman_nat_physics", "freshman_nat_history",
    "freshman_soc_civics", "freshman_soc_anthropology", "freshman_soc_english_1", "freshman_soc_global_trends",
    "freshman_soc_economics", "freshman_soc_emerging_tech", "freshman_soc_entrepreneurship"
)

private val freshmanSemester2 = listOf(
    "freshman_nat_applied_maths", "freshman_nat_english_2", "freshman_nat_computer_programming", "freshman_nat_entrepreneurship",
    "freshman_nat_emerging_tech", "freshman_nat_anthropology", "freshman_nat_civics", "freshman_nat_biology", "freshman_nat_chemistry",
    "freshman_soc_geography", "freshman_soc_history", "freshman_soc_inclusiveness", "freshman_soc_physical_fitness",
    "freshman_soc_english_2", "freshman_soc_psychology", "freshman_soc_maths", "freshman_soc_critical_thinking"
)

private data class CourseGroup(
    val id: String,
    val title: String,
    val courses: List<StudySubject>,
    val semester: Int? = null,
    /** The semester the student is in. */
    val isNow: Boolean = true,
    val isLocked: Boolean = false,
    val year: String? = null
)

@Composable
fun DashboardScreen(viewModel: StudyViewModel) {
    val progress by viewModel.userProgress.collectAsState()
    val subjects by viewModel.subjects.collectAsState()
    val isLoading by viewModel.isLibraryLoading.collectAsState()
    val progressById by viewModel.subjectProgressMap.collectAsState()
    val name by viewModel.studentName.collectAsState()
    val lang by viewModel.currentLanguage.collectAsState()
    val department by viewModel.academicDepartment.collectAsState()
    val year by viewModel.academicYear.collectAsState()
    val semester by viewModel.academicSemester.collectAsState()
    fun t(key: String) = TranslationManager.get(key, lang)

    val packageId = progress.activePackageId ?: "euee"
    val family = ProductCatalog.familyOf(packageId)
    val isDepartment = packageId == "department"
    val done = remember(progress.completedSubjects) { progress.completedSubjects.split(",").filter { it.isNotEmpty() }.toSet() }
    fun howFar(course: StudySubject) = if (course.id in done) 1f else progressById[course.id] ?: 0f

    // The lessons of a department as a whole, and its exit exam, are not a card among the courses: the bar at the top opens them
    val together = if (isDepartment || family == "exit_exam") subjects.firstOrNull { it.packageId == packageId } else null

    val groups: List<CourseGroup> = when {
        isDepartment -> {
            val ownYear = ProductCatalog.yearNumberFor(year).coerceIn(2, 5)
            val hasAll = progress.paymentStatus == "approved" && viewModel.isPackagePurchased(progress.purchasedPackageId.ifEmpty { "department" }, "department")
            val mine = if (hasAll) emptyList() else viewModel.boughtCourses(progress)
            val mineIds = mine.map { it.id }
            // The semester the student is in comes first. Who was never asked for it sees both of the year
            fun isOwn(group: CourseGroup, number: Int) = number == ownYear && (semester == 0 || group.semester == semester)
            listOf(
                CourseGroup("mine", t("home_my_courses"), mine)
            ) +
            remember(department) { departmentCurriculum(department) }.flatMap { (yearName, semesters) ->
                val number = yearName.filter(Char::isDigit).toInt()
                semesters.mapIndexed { index, (_, courses) ->
                    number to CourseGroup(
                        id = "y${number}_s${index + 1}", title = t(if (index == 0) "plan_sem1" else "plan_sem2"), courses = courses.filter { it.id !in mineIds }, semester = index + 1,
                        isNow = false, isLocked = !hasAll,
                        year = t("year_n").replace("{n}", "$number")
                    )
                }
            }.map { (number, group) -> if (isOwn(group, number)) group.copy(isNow = true) else group }.sortedByDescending { it.isNow }
        }
        packageId.startsWith("freshman") -> {
            // What a free student can open comes first
            fun semester(ids: List<String>) = subjects.filter { it.id in ids }.sortedWith(compareBy({ viewModel.isSubjectLocked(it) }, { ids.indexOf(it.id) }))
            val rest = subjects.filter { it.id !in freshmanSemester1 && it.id !in freshmanSemester2 }
            listOf(
                CourseGroup("sem1", t("plan_sem1"), semester(freshmanSemester1), 1),
                CourseGroup("sem2", t("plan_sem2"), semester(freshmanSemester2), 2),
                CourseGroup("rest", t("home_subjects"), rest)
            )
        }
        family == "exit_exam" -> {
            // The list holds the exam of the own department only
            listOf(CourseGroup("own", t("home_department"), subjects.filter { it.packageId == "exit_exam" }))
        }
        else -> listOf(CourseGroup("all", t("home_subjects"), subjects.sortedBy { viewModel.isSubjectLocked(it) }))
    }.filter { it.courses.isNotEmpty() }

    var changesSemester by rememberSaveable { mutableStateOf(false) }
    if (changesSemester) SemesterDialog(department, viewModel, ::t) { changesSemester = false }

    // The list comes a moment after the lessons are ready, so an empty one only counts when it stays empty
    val isEmpty by produceState(false, groups.isEmpty(), isLoading, packageId) {
        value = false
        if (groups.isEmpty() && !isLoading) { delay(3000); value = true }
    }

    fun open(course: StudySubject, isLocked: Boolean) {
        if (isLocked && !viewModel.checkFreeTrialAccess(course)) return
        viewModel.selectSubject(course)
    }

    fun isLocked(group: CourseGroup, course: StudySubject) = if (isDepartment) group.isLocked || (group.id != "mine" && viewModel.isSubjectLocked(course)) else viewModel.isSubjectLocked(course)

    // One clear thing to do next: the course the student is in the middle of, or the first one that is open
    val openCourses = groups.sortedByDescending { it.isNow }.flatMap { group -> group.courses.filter { !isLocked(group, it) } }.filter { howFar(it) < 0.999f }
    val upNext = together?.takeUnless(viewModel::isSubjectLocked) ?: openCourses.filter { howFar(it) > 0f }.maxByOrNull(::howFar) ?: openCourses.firstOrNull()

    // The tour needs a card that is on the page, so it is one of the first group
    val tourSubject = upNext ?: groups.firstOrNull { it.isNow }?.courses?.firstOrNull()
    val wantsTour by viewModel.wantsTour.collectAsState()
    LaunchedEffect(wantsTour, tourSubject != null) {
        if (!wantsTour || tourSubject == null) return@LaunchedEffect
        delay(900)
        viewModel.streakPage.first { it == null }
        viewModel.successMessage.first { it == null }
        viewModel.activationState.first { it == null }
        Updates.isChecking.first { !it }
        viewModel.startTour(tourSubject, hasUpNext = upNext != null)
    }

    val today = viewModel.studyDays.collectAsState().value.today
    LaunchedEffect(today) {
        delay(600)
        if (viewModel.checkAndClaimDailyLoginBonus()) viewModel.streakPage.value = StreakPage.NewDay
    }

    LazyVerticalGrid(
        columns = GridCells.Adaptive(minSize = cardWidth.dp * LocalDensity.current.fontScale.coerceIn(1f, 1.6f)),
        modifier = Modifier.fillMaxSize().bounces().testTag("home_page"),
        contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 8.dp, bottom = 24.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        fun wide(key: String, content: @Composable () -> Unit) = item(key = key, span = { GridItemSpan(maxLineSpan) }) { content() }

        wide("header") { HomeHeader(viewModel, name.ifEmpty { progress.username }, packageId, department, groups.flatMap { it.courses }.let { all -> all.count { howFar(it) >= 0.999f } to all.size }, ::t) }

        if (isEmpty) wide("no_courses") {
            EmptyStudyPage(t(if (family == "coc") "coc_soon" else "home_empty"), Icons.Default.MenuBook, action = t("choose_tool")) { viewModel.resetEnrollment() }
        } else if (groups.isEmpty()) {
            items(8) { SubjectCardSkeleton() }
        } else {
            if (upNext != null) wide("up_next") { UpNextCard(upNext, if (upNext == together) t("exit_all_courses") else upNext.name.withoutCourseCode, howFar(upNext), ::t) { open(upNext, false) } }
            if (isDepartment) wide("department_buttons") {
                Row(Modifier.padding(top = 8.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    PrimaryButton(t("choose_courses"), null, "home_choose_courses", Modifier.weight(1f)) {
                        viewModel.paywallPackageIdForUpgrade.value = "department"
                        viewModel.showFreeTrialPaywall.value = true
                    }
                    OutlineButton(t("change_semester"), null, "home_change_semester", Modifier.weight(1f)) { changesSemester = true }
                }
            }
            // The exit exam has no card of its own: the bar above opens all of it, and the courses below open their part
            if (family != "exit_exam") groups.forEachIndexed { index, group ->
                if (group.year != null && group.year != groups.getOrNull(index - 1)?.year) {
                    wide("year_${group.id}") { PageTitle(group.year, Modifier.padding(top = 24.dp)) }
                }
                if (groups.size > 1) wide("title_${group.id}") {
                    Box(Modifier.padding(top = if (group.semester == 2 || group.year == null) 16.dp else 0.dp)) { SectionTitle(
                        group.title,
                        t("home_count").replace("{done}", "${group.courses.count { howFar(it) >= 0.999f }}").replace("{total}", "${group.courses.size}"),
                        "group_${group.id}", lockedLabel = if (group.isLocked) t("course_locked") else null
                    ) }
                }
                items(group.courses, key = { "${group.id}_${it.id}" }) { course ->
                    val locked = isLocked(group, course)
                    SubjectHexCard(course, howFar(course), locked, viewModel, ::t, Modifier.animateItem().then(if (course.id == tourSubject?.id || (tourSubject == together && course == groups.first().courses.first())) Modifier.tourSpot("subject") else Modifier)) { open(course, locked) }
                }
                if (group.id == "sem1" && ProductCatalog.COC_ON_SALE) wide("next_sem1") { NextStepCard("freshman_sem1", viewModel) }
            }
            if (family == "exit_exam") groups.first().courses.first().let { exam ->
                val units = ExitCourses.of(exam.id)
                if (units.isNotEmpty()) wide("exit_courses") {
                    Column(Modifier.padding(top = 16.dp, bottom = 4.dp).testTag("exit_courses")) {
                        SectionHeading(t("exit_courses"))
                        Text(t("exit_courses_note"), style = MaterialTheme.typography.bodyMedium, color = mutedText)
                    }
                }
                val locked = viewModel.isSubjectLocked(exam)
                units.forEach { unit ->
                    items(unit.courses, key = { "exit_course_$it" }) { course ->
                        val isFirst = course == units.first().courses.first()
                        ExitCourseCard(course, shortUnitName(unit.name), locked, t("course_locked"), if (isFirst) Modifier.tourSpot("subject") else Modifier) {
                            if (viewModel.checkFreeTrialAccess(exam)) {
                                viewModel.activeSubject.value = exam
                                viewModel.initiateModeSelection(unit.name)
                            }
                        }
                    }
                }
            }
            wide("next_step") { NextStepCard(if (packageId.startsWith("freshman")) "freshman_sem2" else family, viewModel) }
            wide("road") { RoadCard(family, viewModel) }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun HomeHeader(viewModel: StudyViewModel, name: String, packageId: String, department: String, done: Pair<Int, Int>, t: (String) -> String) {
    val streak = viewModel.studyDays.collectAsState().value.streak
    val isDark by viewModel.isDarkTheme.collectAsState()
    val wave = LocalThemeWave.current
    var choosesLanguage by remember { mutableStateOf(false) }
    val tourStop = viewModel.tour.collectAsState().value?.step
    TourTheme(tourStop, "theme", viewModel)
    // Set without saving: the page is in another language for a moment and then in the student's own again
    TourPlay(tourStop, "language") {
        val own = viewModel.currentLanguage.value
        try {
            viewModel.currentLanguage.value = if (own == "am") "en" else "am"
            delay(2_000)
        } finally {
            viewModel.currentLanguage.value = own
        }
    }
    // On a small phone, or with big letters, everything keeps its full size and only the gaps and the words go
    val width = LocalConfiguration.current.screenWidthDp / LocalDensity.current.fontScale
    val isNarrow = width < 400f
    val isTiny = width < 340f
    // Not the update itself: while it downloads it changes with every percent, and the whole header would be made again each time
    val hasUpdate by remember { Updates.update.map { it != null }.distinctUntilChanged() }.collectAsState(Updates.update.value != null)
    Column(Modifier.padding(bottom = 8.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(if (isNarrow) 0.dp else 4.dp)) {
            Row(
                Modifier.offset(x = (-8).dp).bareWater(onClick = viewModel::openToolsSidebar).height(48.dp).tourSpot("menu").padding(horizontal = 8.dp).testTag("tools_sidebar_toggle"),
                verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Icon(Icons.Default.Menu, contentDescription = t("tools_title"), tint = MaterialTheme.colorScheme.onSurface)
                if (!hasUpdate || !isNarrow) Image(painterResource(R.drawable.img_app_icon), contentDescription = null, modifier = Modifier.hopsOnOpen().size(32.dp).clip(LabelShape))
            }
            Spacer(Modifier.weight(1f))
            if (streak > 0) {
                HeaderPill("home_streak", { viewModel.streakPage.value = StreakPage.Look }, Modifier.tourSpot("streak")) {
                    LiveFlame(Modifier.size(width = 24.dp, height = 28.dp).semantics { contentDescription = t("streak_label") })
                    CountingText(streak, MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold), color = if (isDark) GoldLight else Color(0xFF9A3412))
                }
            }
            // On the smallest phones there is no room for both; the time left is in the tools menu as well
            if (!hasUpdate || !isTiny) TrialPill(viewModel, isNarrow, t)
            UpdatePill(t)
            HeaderPill("theme_toggle", { wave(viewModel::toggleDarkTheme) }, Modifier.tourSpot("theme")) {
                SwapIcon(if (isDark) Icons.Default.DarkMode else Icons.Default.WbSunny, contentDescription = t("profile_dark"), tint = accentText, modifier = Modifier.size(26.dp))
            }
            HeaderPill("language_button", { choosesLanguage = true }, Modifier.tourSpot("language")) {
                Icon(Icons.Default.Language, contentDescription = t("pref_lang_title"), tint = accentText, modifier = Modifier.size(26.dp))
            }
        }
        Column {
            PageTitle(t("greeting_prefix") + name.trim().substringBefore(' '))
            // The count goes under the name in a language where both are too long for one line
            FlowRow(Modifier.fillMaxWidth().padding(top = 4.dp), horizontalArrangement = Arrangement.SpaceBetween) {
                Text(
                    when (packageId) {
                        "department" -> department.substringBefore(" (")
                        "exit_exam" -> t("pkg_exit_title") + " (" + department.departmentShortName + ")"
                        else -> t(packageTitleKey(packageId))
                    },
                    style = MaterialTheme.typography.bodyLarge, color = mutedText, modifier = Modifier.padding(end = 16.dp)
                )
                if (done.second > 0 && packageId != "exit_exam") Text(
                    t("home_count").replace("{done}", "${done.first}").replace("{total}", "${done.second}"),
                    style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.Bold), color = accentText
                )
            }
        }
    }
    if (choosesLanguage) LanguageDialog(viewModel) { choosesLanguage = false }
}

fun packageTitleKey(packageId: String): String = when (ProductCatalog.familyOf(packageId)) {
    "freshman" -> if (packageId.endsWith("social")) "pkg_freshman_social_title" else "pkg_freshman_natural_title"
    "uat" -> "pkg_uat_title"
    "university" -> "pkg_dept_title"
    "exit_exam" -> "pkg_exit_title"
    "remedial" -> "pkg_remedial_title"
    else -> "pkg_euee_title"
}

/** A button at the top of a page. It has no shape of its own: the accent colour says that it can be pressed. */
@Composable
fun HeaderPill(tag: String, onClick: () -> Unit, modifier: Modifier = Modifier, content: @Composable RowScope.() -> Unit) {
    Row(
        modifier.bareWater(onClick = onClick).testTag(tag).height(48.dp).widthIn(min = 48.dp).padding(horizontal = 8.dp),
        verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(4.dp, Alignment.CenterHorizontally), content = content
    )
}

/** Where the update button is on the screen, so the popup of the update, which opens by itself, can run into it. Nothing when the page does not show it. */
internal object UpdateButtonPlace {
    var bounds by mutableStateOf<Rect?>(null)
        private set
    private var owner: Any? = null

    fun set(by: Any, place: Rect) { owner = by; bounds = place.takeIf { it.width > 0f && it.height > 0f } }
    fun leave(by: Any) { if (owner === by) { owner = null; bounds = null } }
}

/** There as long as there is an update: one tap opens its popup again, for who put it off. While it downloads, it shows how far it is. */
@Composable
fun RowScope.UpdatePill(t: (String) -> String) {
    val context = LocalContext.current
    val update by Updates.update.collectAsState()
    AnimatedVisibility(
        update != null, enter = fadeIn() + expandHorizontally() + scaleIn(spring(0.5f, 400f), 0.3f), exit = fadeOut() + shrinkHorizontally() + scaleOut(targetScale = 0.3f)
    ) {
        val key = remember { Any() }
        DisposableEffect(key) { onDispose { UpdateButtonPlace.leave(key) } }
        HeaderPill("update_button", { Updates.look(context, isAsked = true) }, Modifier.onGloballyPositioned { UpdateButtonPlace.set(key, it.boundsOnScreen()) }) {
            val now = update
            // The arrow keeps it apart from the ring of the free trial beside it
            val caught = Modifier.catchesWater(Updates.isAsking.collectAsState().value)
            val percent by animateFloatAsState((now?.percent ?: 0) / 100f, spring(1f, 60f), label = "updatePercent")
            if (now?.step == Update.Step.Loading) Box(caught, contentAlignment = Alignment.Center) {
                CircularProgressIndicator(
                    progress = { percent }, color = EmeraldPrimary, trackColor = lineColor, strokeWidth = 3.dp, strokeCap = StrokeCap.Round,
                    modifier = Modifier.size(28.dp).semantics { contentDescription = t("update_loading").replace("{percent}", "${now.percent}") }
                )
                Icon(Icons.Default.ArrowDownward, contentDescription = null, tint = accentText, modifier = Modifier.size(16.dp))
            } else Box(caught) {
                Icon(Icons.Default.SystemUpdate, contentDescription = t("update_title"), tint = accentText, modifier = Modifier.size(26.dp))
                Box(Modifier.align(Alignment.TopEnd).offset(x = 3.dp, y = (-2).dp).size(10.dp).background(Color(0xFFEA7A0C), CircleShape))
            }
        }
    }
}

/** How much of the free trial is left. Tapping it tells the exact time and offers the full package. */
@Composable
private fun TrialPill(viewModel: StudyViewModel, isNarrow: Boolean, t: (String) -> String) {
    val startedAt by viewModel.freeTrialActivatedAtMillis.collectAsState()
    val progress by viewModel.userProgress.collectAsState()
    if (startedAt <= 0L || viewModel.ownsPackage(progress, progress.activePackageId ?: "euee")) return
    var left by remember { mutableLongStateOf(viewModel.getFreeTrialRemainingMillis()) }
    var showsTime by remember { mutableStateOf(false) }
    LaunchedEffect(startedAt) {
        while (true) {
            left = viewModel.getFreeTrialRemainingMillis()
            delay(30_000L)
        }
    }
    val text = if (left > 0) t("tools_trial").replace("{h}", "${left / 3_600_000}").replace("{m}", "${left / 60_000 % 60}") else t("trial_over")
    HeaderPill("trial_time", { showsTime = true }) {
        CircularProgressIndicator(
            progress = { (left / (72f * 3_600_000f)).coerceIn(0f, 1f) }, color = EmeraldPrimary, trackColor = lineColor,
            strokeWidth = 3.dp, strokeCap = StrokeCap.Round, modifier = Modifier.size(20.dp).semantics { contentDescription = text }
        )
        if (!isNarrow) Text(t("hours_n").replace("{n}", "${left / 3_600_000}"), style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold), color = accentText)
    }
    if (showsTime) {
        FormDialog(
            text, t("trial_buy"), t("btn_cancel"), canSave = true,
            onSave = {
                showsTime = false
                viewModel.paywallPackageIdForUpgrade.value = progress.activePackageId
                viewModel.showFreeTrialPaywall.value = true
            },
            onDismiss = { showsTime = false }
        ) { Text(t("trial_note"), style = MaterialTheme.typography.bodyLarge, color = mutedText) }
    }
}

/** The one solid emerald thing on the page, so the eye lands on it first. It is one low bar, to leave the room to the courses. */
@Composable
private fun UpNextCard(course: StudySubject, title: String, howFar: Float, t: (String) -> String, onOpen: () -> Unit) {
    CompositionLocalProvider(LocalContentColor provides onBrand) {
        Row(Modifier.tourSpot("next").fillMaxWidth().softShadow(CardShape).testTag("up_next_open").waterButton(face = brandFill, edge = Color.Unspecified, shape = CardShape, light = 0.2f, rim = 0.5f, ink = onBrand, onClick = onOpen).heightIn(min = 56.dp).padding(horizontal = 12.dp, vertical = 8.dp), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            CourseIcon(course.name, size = 36.dp)
            Column(Modifier.weight(1f)) {
                Text(t(if (howFar > 0f) "home_continue" else "home_start"), style = MaterialTheme.typography.bodySmall)
                Text(title, style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold), maxLines = 1, overflow = TextOverflow.Ellipsis)
                if (howFar > 0f) LiquidBar(howFar, onBrand, onBrand.copy(alpha = 0.3f), Modifier.fillMaxWidth().padding(top = 4.dp).height(4.dp))
            }
            Icon(Icons.Default.PlayArrow, contentDescription = null, modifier = Modifier.size(24.dp))
        }
    }
}

private const val cardWidth = 136

@Composable
private fun SubjectHexCard(course: StudySubject, howFar: Float, isLocked: Boolean, viewModel: StudyViewModel, t: (String) -> String, modifier: Modifier, onOpen: () -> Unit) {
    var holds by remember { mutableStateOf(false) }
    val isDone = howFar >= 0.999f
    val source = remember { MutableInteractionSource() }
    val place = remember { arrayOfNulls<Rect>(1) }
    val code = course.name.substringAfter(" – ", "")
    fun tap() { TappedCard.bounds = place[0]; onOpen() }
    val scale = LocalDensity.current.fontScale.coerceIn(1f, 1.6f)
    val isAlone = LocalConfiguration.current.screenWidthDp - 40 < 2 * cardWidth * scale // one card in a row, beside nothing it would have to match
    GlassCard(
        source = source, border = if (isDone) BorderStroke(1.5.dp, EmeraldPrimary) else null,
        // Large text needs a taller card, and all cards in a row need the same height
        modifier = modifier.fillMaxWidth().height((if (isAlone) 96.dp else 144.dp) * scale).onGloballyPositioned { place[0] = it.boundsOnScreen() }.focusRing(CardShape)
            .tapOrHold(t("more_actions"), source = source, onHold = { if (isLocked) tap() else holds = true }, onTap = ::tap).testTag("subject_card_${course.icon}")
    ) {
        Box {
            ProgressRing(howFar, isLocked, t, Modifier.align(Alignment.TopEnd).padding(8.dp))
            Column(Modifier.fillMaxSize().padding(16.dp)) {
                CourseIcon(course.name, size = 40.dp, isLocked = isLocked, isDone = isDone)
                Spacer(Modifier.weight(1f))
                Text(
                    course.name.withoutCourseCode, style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold, lineHeight = 20.sp),
                    color = when { isLocked -> mutedText; isDarkSurface -> Color.White; else -> IndigoSecondary },
                    maxLines = if (code.isEmpty()) 3 else 2, overflow = TextOverflow.Ellipsis
                )
                if (code.isNotEmpty()) Text(code, style = MaterialTheme.typography.labelMedium, color = mutedText)
            }
            if (holds) {
                val examsOnly = ProductCatalog.familyOf(course.packageId) in setOf("exit_exam", "coc", "uat")
                fun start(what: () -> Unit) = { viewModel.activeSubject.value = course; what() }
                ContextMenu(true, { holds = false }, listOfNotNull(
                    MenuAction(Icons.Default.MenuBook, t("opt_syllabus_notes"), "menu_notes", onClick = start(viewModel::startNotes)).takeUnless { examsOnly },
                    MenuAction(Icons.Default.Quiz, t(if (examsOnly) "opt_exams_only" else "opt_past_exams"), "menu_questions", onClick = start { viewModel.initiateModeSelection() }),
                    MenuAction(Icons.Default.Layers, t("opt_flashcards"), "menu_cards", onClick = start(viewModel::startFlashcards)).takeUnless { examsOnly }
                ))
            }
        }
    }
}

/** A course of the exit exam. It opens the questions of its unit. */
@Composable
private fun ExitCourseCard(course: String, unit: String, isLocked: Boolean, lockedLabel: String, modifier: Modifier, onOpen: () -> Unit) {
    val place = remember { arrayOfNulls<Rect>(1) }
    val scale = LocalDensity.current.fontScale.coerceIn(1f, 1.6f)
    GlassCard(
        onClick = { TappedCard.bounds = place[0]; onOpen() },
        modifier = modifier.fillMaxWidth().height(144.dp * scale).onGloballyPositioned { place[0] = it.boundsOnScreen() }.focusRing(CardShape).testTag("exit_course_$course")
    ) {
        Column(Modifier.fillMaxSize().padding(16.dp)) {
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                CourseIcon(course, size = 40.dp, isLocked = isLocked)
                if (isLocked) Icon(Icons.Default.Lock, contentDescription = lockedLabel, tint = mutedText, modifier = Modifier.size(16.dp))
            }
            Spacer(Modifier.weight(1f))
            Text(
                course, style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold, lineHeight = 18.sp),
                color = when { isLocked -> mutedText; isDarkSurface -> Color.White; else -> IndigoSecondary }, maxLines = 3, overflow = TextOverflow.Ellipsis
            )
            Text(unit, style = MaterialTheme.typography.labelMedium, color = mutedText)
        }
    }
}

/** Dashes while the course is unfinished. When it is done they join into one ring. */
@Composable
private fun ProgressRing(howFar: Float, isLocked: Boolean, t: (String) -> String, modifier: Modifier) {
    val isDone = howFar >= 0.999f
    val shown by animateFloatAsState(howFar.coerceIn(0f, 1f), tween(500), label = "ring")
    val gap by animateFloatAsState(if (isDone) 0f else 20f, tween(500), label = "joining")
    val track = lineColor
    Box(modifier.size(32.dp).testTag("subject_progress_ring"), contentAlignment = Alignment.Center) {
        if (!isLocked && howFar > 0f) Canvas(Modifier.fillMaxSize()) {
            val line = 3.dp.toPx()
            val dash = 360f / 8
            repeat(8) { n ->
                val length = dash - gap
                val filled = ((shown * 8) - n).coerceIn(0f, 1f)
                fun arc(color: Color, sweep: Float) = drawArc(
                    color, n * dash - 90f + gap / 2, sweep, false, Offset(line / 2, line / 2), Size(size.width - line, size.height - line), style = Stroke(line, cap = StrokeCap.Round)
                )
                arc(track, length)
                if (filled > 0f) arc(EmeraldPrimary, length * filled)
            }
        }
        when {
            isLocked -> Icon(Icons.Default.Lock, contentDescription = t("course_locked"), tint = mutedText, modifier = Modifier.size(16.dp))
            isDone -> Icon(Icons.Default.Check, contentDescription = t("task_done"), tint = accentText, modifier = Modifier.size(16.dp))
            howFar > 0f -> Text(
                "${(howFar * 100).toInt()}", style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold), color = MaterialTheme.colorScheme.onSurface,
                modifier = Modifier.semantics { contentDescription = "${(howFar * 100).toInt()}%" }
            )
        }
    }
}

@Composable
private fun NextStepCard(finishedStep: String, viewModel: StudyViewModel) {
    val lang by viewModel.currentLanguage.collectAsState()
    val name by viewModel.studentName.collectAsState()
    var offered by rememberSaveable { mutableStateOf<String?>(null) }
    fun t(key: String) = TranslationManager.get(key, lang)

    val next = ProductCatalog.packageAfter(finishedStep)
    StudyCard(Modifier.padding(top = 16.dp).testTag("next_step")) {
        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            IconTile(packageLook(next ?: "exit_exam").icon)
            Column(Modifier.weight(1f)) {
                if (next == null) {
                    Text(personal(t("next_none"), name), style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.onSurface)
                } else {
                    Text(t("next_title"), style = MaterialTheme.typography.bodyMedium, color = mutedText)
                    Text(t("next_${ProductCatalog.familyOf(next)}"), style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.onSurface)
                }
            }
            if (next != null) {
                OutlineButton(t("btn_open"), null, "next_step_open") {
                    val owned = viewModel.ownHomeOf(next)
                    if (owned != null) viewModel.enrollInPackage(owned) else offered = next
                }
            }
        }
    }
    offered?.let { packageId ->
        EnrollmentConfirmationModal(packageId, viewModel, onDismiss = { offered = null }) { chosen ->
            offered = null
            viewModel.enrollInPackage(chosen)
        }
    }
}

/** The way from grade 12 to the exit exam. A remedial year is only for who did not reach the passing mark. */
private val road = listOf("euee", "aau_uat", "remedial", "freshman", "department", "exit_exam")

@Composable
private fun RoadCard(family: String, viewModel: StudyViewModel) {
    val lang by viewModel.currentLanguage.collectAsState()
    var offered by rememberSaveable { mutableStateOf<String?>(null) }
    fun t(key: String) = TranslationManager.get(key, lang)

    StudyCard(Modifier.padding(top = 8.dp).testTag("road")) {
        Text(t("road_title"), style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold), color = MaterialTheme.colorScheme.onSurface, modifier = Modifier.padding(bottom = 8.dp).semantics { heading() })
        road.forEach { id ->
            val isHere = ProductCatalog.familyOf(id) == family
            val note = when { isHere -> "road_now"; id == "aau_uat" -> "road_uat"; id == "remedial" -> "road_remedial"; else -> null }
            Row(
                Modifier.fillMaxWidth().then(if (isHere) Modifier else Modifier.bareWater {
                    val owned = viewModel.ownHomeOf(id)
                    if (owned != null) viewModel.enrollInPackage(owned) else offered = id
                }).heightIn(min = 56.dp).testTag("road_$id").padding(vertical = 4.dp),
                verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                IconTile(packageLook(id).icon, size = 40.dp, isDone = isHere)
                Column(Modifier.weight(1f)) {
                    Text(
                        if (id == "freshman") t("pkg_freshman_title") else t(packageTitleKey(id)), style = MaterialTheme.typography.titleSmall.copy(fontWeight = if (isHere) FontWeight.Bold else FontWeight.Medium),
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    if (note != null) Text(t(note), style = MaterialTheme.typography.bodyMedium, color = if (isHere) accentText else mutedText)
                }
                if (!isHere) Icon(Icons.Default.ChevronRight, contentDescription = null, tint = mutedText)
            }
        }
    }
    offered?.let { packageId ->
        EnrollmentConfirmationModal(packageId, viewModel, onDismiss = { offered = null }) { chosen ->
            offered = null
            viewModel.enrollInPackage(chosen)
        }
    }
}
