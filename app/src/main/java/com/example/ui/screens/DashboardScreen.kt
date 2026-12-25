package com.example.ui.screens

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.layout.boundsInWindow
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.ads.AdsManager
import com.example.ads.InterstitialAdManager
import com.example.data.ProductCatalog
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

private class CourseGroup(
    val id: String,
    val title: String,
    val courses: List<StudySubject>,
    val semester: Int? = null,
    val startsOpen: Boolean = true,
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
    val context = LocalContext.current
    fun t(key: String) = TranslationManager.get(key, lang)

    val packageId = progress.activePackageId ?: "euee"
    val family = ProductCatalog.familyOf(packageId)
    val folds = remember(packageId) { mutableStateMapOf<String, Boolean>() }
    val isDepartment = packageId == "department"
    val done = remember(progress.completedSubjects) { progress.completedSubjects.split(",").filter { it.isNotEmpty() }.toSet() }
    fun howFar(course: StudySubject) = if (course.id in done) 1f else progressById[course.id] ?: 0f

    val groups: List<CourseGroup> = when {
        isDepartment -> {
            val ownYear = ProductCatalog.yearNumberFor(year).coerceIn(2, 5)
            remember(department) { departmentCurriculum(department) }.flatMap { (yearName, semesters) ->
                val number = yearName.filter(Char::isDigit).toInt()
                semesters.mapIndexed { index, (_, courses) ->
                    CourseGroup(
                        id = "y${number}_s${index + 1}", title = t(if (index == 0) "plan_sem1" else "plan_sem2"), courses = courses, semester = index + 1,
                        startsOpen = number == ownYear, isLocked = number > ownYear && progress.paymentStatus != "approved",
                        year = t("year_n").replace("{n}", "$number")
                    )
                }
            }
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
            val ownExam = department.substringBefore(" (") + " Exit Exam"
            val (own, others) = subjects.sortedBy { viewModel.isSubjectLocked(it) }.partition { it.name == ownExam }
            if (own.isEmpty()) listOf(CourseGroup("all", t("home_subjects"), others))
            else listOf(CourseGroup("own", t("home_department"), own), CourseGroup("others", t("home_other_departments"), others, startsOpen = false))
        }
        else -> listOf(CourseGroup("all", t("home_subjects"), subjects.sortedBy { viewModel.isSubjectLocked(it) }))
    }.filter { it.courses.isNotEmpty() }

    fun open(course: StudySubject, isLocked: Boolean) {
        if (isDepartment && isLocked) {
            viewModel.paywallPackageIdForUpgrade.value = "department"
            viewModel.showFreeTrialPaywall.value = true
            return
        }
        val activity = AdsManager.findActivity(context)
        if (activity != null) InterstitialAdManager.showIfAllowed(activity) { viewModel.selectSubject(course) } else viewModel.selectSubject(course)
    }

    fun isLocked(group: CourseGroup, course: StudySubject) = if (isDepartment) group.isLocked else viewModel.isSubjectLocked(course)

    // One clear thing to do next: the course the student is in the middle of, or the first one that is open
    val openCourses = groups.sortedByDescending { it.startsOpen }.flatMap { group -> group.courses.filter { !isLocked(group, it) } }.filter { howFar(it) < 0.999f }
    val upNext = openCourses.filter { howFar(it) > 0f }.maxByOrNull(::howFar) ?: openCourses.firstOrNull()

    LaunchedEffect(Unit) {
        delay(600)
        if (viewModel.checkAndClaimDailyLoginBonus()) viewModel.successMessage.value = "daily_bonus"
    }

    LazyVerticalGrid(
        columns = GridCells.Adaptive(minSize = 150.dp),
        modifier = Modifier.fillMaxSize().testTag("home_page"),
        contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 12.dp, bottom = 24.dp),
        horizontalArrangement = Arrangement.spacedBy(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        fun wide(key: String, content: @Composable () -> Unit) = item(key = key, span = { GridItemSpan(maxLineSpan) }) { content() }

        wide("header") { HomeHeader(viewModel, name.ifEmpty { progress.username }, packageId, department, groups.flatMap { it.courses }.let { all -> all.count { howFar(it) >= 0.999f } to all.size }, ::t) }

        if (groups.isEmpty()) {
            items(8) { SubjectCardSkeleton() }
        } else {
            if (upNext != null) wide("up_next") { UpNextCard(upNext, howFar(upNext), ::t) { open(upNext, false) } }
            groups.forEachIndexed { index, group ->
                if (group.year != null && group.year != groups.getOrNull(index - 1)?.year) {
                    wide("year_${group.id}") { PageTitle(group.year, Modifier.padding(top = 12.dp)) }
                }
                val isOpen = folds[group.id] ?: group.startsOpen
                if (groups.size > 1) wide("title_${group.id}") {
                    FoldingTitle(
                        group.title,
                        t("home_count").replace("{done}", "${group.courses.count { howFar(it) >= 0.999f }}").replace("{total}", "${group.courses.size}"),
                        isOpen, t(if (isOpen) "fold_open" else "fold_closed"), "group_${group.id}",
                        color = if (group.semester == 2) secondFill else brandFill,
                        lockedLabel = if (group.isLocked) t("course_locked") else null
                    ) { folds[group.id] = !isOpen }
                }
                if (isOpen) items(group.courses, key = { "${group.id}_${it.id}" }) { course ->
                    val locked = isLocked(group, course)
                    SubjectHexCard(course, howFar(course), locked, group.semester, viewModel, ::t) { open(course, locked) }
                }
                if (group.id == "sem1" && ProductCatalog.COC_ON_SALE) wide("next_sem1") { NextStepCard("freshman_sem1", viewModel) }
            }
            wide("next_step") { NextStepCard(if (packageId.startsWith("freshman")) "freshman_sem2" else family, viewModel) }
        }
    }
}

@Composable
private fun HomeHeader(viewModel: StudyViewModel, name: String, packageId: String, department: String, done: Pair<Int, Int>, t: (String) -> String) {
    val streak by viewModel.dailyStreakCount.collectAsState()
    val isDark by viewModel.isDarkTheme.collectAsState()
    var choosesLanguage by remember { mutableStateOf(false) }
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Surface(
                onClick = viewModel::openToolsSidebar, shape = ControlShape, color = glassColor,
                border = BorderStroke(1.5.dp, EmeraldPrimary.copy(alpha = 0.6f)), modifier = Modifier.testTag("tools_sidebar_toggle")
            ) {
                Row(Modifier.height(48.dp).padding(start = 8.dp, end = 8.dp), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Image(painterResource(R.drawable.img_app_icon), contentDescription = null, modifier = Modifier.size(36.dp).clip(ControlShape))
                    Icon(Icons.Default.Menu, contentDescription = t("tools_title"), tint = MaterialTheme.colorScheme.onSurface)
                }
            }
            Spacer(Modifier.weight(1f))
            if (streak > 0) {
                HeaderPill("home_streak", { viewModel.currentTab.value = "profile" }) {
                    Icon(Icons.Default.LocalFireDepartment, contentDescription = t("streak_label"), tint = Color(0xFFF97316), modifier = Modifier.size(24.dp))
                    CountingText(streak, MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Black), color = if (isDark) GoldLight else Color(0xFF9A3412))
                }
            }
            TrialPill(viewModel, t)
            HeaderPill("theme_toggle", viewModel::toggleDarkTheme) {
                SwapIcon(if (isDark) Icons.Default.DarkMode else Icons.Default.WbSunny, contentDescription = t("profile_dark"), tint = if (isDark) HolographicAqua else GoldDark, modifier = Modifier.size(24.dp))
            }
            HeaderPill("language_button", { choosesLanguage = true }) {
                Icon(Icons.Default.Language, contentDescription = t("pref_lang_title"), tint = accentText, modifier = Modifier.size(24.dp))
            }
        }
        Column {
            PageTitle(t("greeting_prefix") + name.trim().substringBefore(' '))
            Row(Modifier.padding(top = 4.dp), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                Text(
                    if (packageId == "department") department.substringBefore(" (") else t(packageTitleKey(packageId)),
                    style = MaterialTheme.typography.bodyLarge, color = mutedText, modifier = Modifier.weight(1f)
                )
                if (done.second > 0) Text(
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
    else -> "pkg_euee_title"
}

@Composable
fun HeaderPill(tag: String, onClick: () -> Unit, content: @Composable RowScope.() -> Unit) {
    Surface(onClick = onClick, shape = ControlShape, color = glassColor, border = glassBorder, modifier = Modifier.focusRing().testTag(tag)) {
        Row(
            Modifier.height(48.dp).widthIn(min = 48.dp).padding(horizontal = 8.dp), verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(4.dp, Alignment.CenterHorizontally), content = content
        )
    }
}

/** How much of the free trial is left. Tapping it tells the exact time and offers the full package. */
@Composable
private fun TrialPill(viewModel: StudyViewModel, t: (String) -> String) {
    val startedAt by viewModel.freeTrialActivatedAtMillis.collectAsState()
    val progress by viewModel.userProgress.collectAsState()
    if (startedAt <= 0L || progress.paymentStatus == "approved") return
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
        Text("${left / 3_600_000}h", style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Black), color = accentText)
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

/** The one solid emerald thing on the page, so the eye lands on it first. */
@Composable
private fun UpNextCard(course: StudySubject, howFar: Float, t: (String) -> String, onOpen: () -> Unit) {
    Surface(
        onClick = onOpen, shape = CardShape, color = brandFill, contentColor = onBrand,
        modifier = Modifier.fillMaxWidth().softShadow(CardShape).focusRing(CardShape).pressBounce().testTag("up_next_open")
    ) {
        Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            HeaderIcon(course.name, Icons.Default.MenuBook)
            Column(Modifier.weight(1f)) {
                Text(t(if (howFar > 0f) "home_continue" else "home_start"), style = MaterialTheme.typography.bodyMedium)
                Text(course.name.withoutCourseCode, style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Black))
                if (howFar > 0f) LinearProgressIndicator(
                    progress = { howFar }, color = onBrand, trackColor = onBrand.copy(alpha = 0.3f), strokeCap = StrokeCap.Round, drawStopIndicator = {},
                    modifier = Modifier.fillMaxWidth().padding(top = 8.dp).height(8.dp)
                )
            }
            Icon(Icons.Default.PlayArrow, contentDescription = null, modifier = Modifier.size(32.dp))
        }
    }
}

@Composable
private fun SubjectHexCard(course: StudySubject, howFar: Float, isLocked: Boolean, semester: Int?, viewModel: StudyViewModel, t: (String) -> String, onOpen: () -> Unit) {
    var holds by remember { mutableStateOf(false) }
    val isDone = howFar >= 0.999f
    val place = remember { arrayOfNulls<Rect>(1) }
    val code = course.name.substringAfter(" – ", "")
    fun tap() { TappedCard.bounds = place[0]; onOpen() }
    Surface(
        shape = CardShape, color = glassColor,
        border = if (isDone) BorderStroke(1.5.dp, EmeraldPrimary) else glassBorder,
        // Large text needs a taller card, and all cards in a row need the same height
        modifier = Modifier.fillMaxWidth().height(172.dp * LocalDensity.current.fontScale.coerceIn(1f, 1.6f)).onGloballyPositioned { place[0] = it.boundsInWindow() }.pressBounce(pressedScale = 0.96f).focusRing(CardShape).clip(CardShape)
            .tapOrHold(t("more_actions"), onHold = { if (isLocked) tap() else holds = true }, onTap = ::tap).testTag("subject_card_${course.icon}")
    ) {
        Box {
            if (semester != null) {
                Surface(
                    shape = RoundedCornerShape(topStart = 22.dp, bottomEnd = 12.dp), color = if (semester == 1) brandFill else secondFill, contentColor = onBrand,
                    modifier = Modifier.align(Alignment.TopStart)
                ) {
                    Text(
                        t("home_sem").replace("{n}", "$semester"), style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                        modifier = Modifier.padding(start = 12.dp, end = 8.dp, top = 4.dp, bottom = 4.dp)
                    )
                }
            }
            ProgressRing(howFar, isLocked, t, Modifier.align(Alignment.TopEnd).padding(8.dp))
            Column(Modifier.fillMaxSize().padding(start = 16.dp, end = 12.dp, top = if (semester != null) 40.dp else 16.dp, bottom = 12.dp)) {
                CourseIcon(course.name, size = 48.dp, isLocked = isLocked, isDone = isDone)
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

@Composable
private fun ProgressRing(howFar: Float, isLocked: Boolean, t: (String) -> String, modifier: Modifier) {
    val shown by animateFloatAsState(howFar.coerceIn(0f, 1f), tween(500), label = "ring")
    Box(modifier.size(32.dp).testTag("subject_progress_ring"), contentAlignment = Alignment.Center) {
        CircularProgressIndicator(
            progress = { if (isLocked) 0f else shown }, color = EmeraldPrimary, trackColor = lineColor, strokeWidth = 3.dp, strokeCap = StrokeCap.Round,
            modifier = Modifier.fillMaxSize()
        )
        when {
            isLocked -> Icon(Icons.Default.Lock, contentDescription = t("course_locked"), tint = mutedText, modifier = Modifier.size(16.dp))
            howFar >= 0.999f -> Icon(Icons.Default.Check, contentDescription = t("task_done"), tint = accentText, modifier = Modifier.size(16.dp))
            howFar > 0f -> Text(
                "${(howFar * 100).toInt()}", style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Black), color = MaterialTheme.colorScheme.onSurface,
                modifier = Modifier.semantics { contentDescription = "${(howFar * 100).toInt()}%" }
            )
        }
    }
}

@Composable
private fun NextStepCard(finishedStep: String, viewModel: StudyViewModel) {
    val lang by viewModel.currentLanguage.collectAsState()
    val name by viewModel.studentName.collectAsState()
    val progress by viewModel.userProgress.collectAsState()
    var offered by remember { mutableStateOf<String?>(null) }
    fun t(key: String) = TranslationManager.get(key, lang)

    val next = ProductCatalog.packageAfter(finishedStep)
    StudyCard(Modifier.padding(top = 12.dp).testTag("next_step")) {
        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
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
                GlassButton(t("btn_open"), null, "next_step_open") {
                    val owned = progress.purchasedPackageId.split(",").filter { it.isNotBlank() }.map { ProductCatalog.homePackageFor(it.trim()) }
                        .firstOrNull { ProductCatalog.familyOf(it) == ProductCatalog.familyOf(next) }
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
