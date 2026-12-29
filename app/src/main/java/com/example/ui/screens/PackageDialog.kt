package com.example.ui.screens

import androidx.compose.runtime.LaunchedEffect
import com.example.ui.theme.accentText
import com.example.ui.components.TakingTurns
import com.example.ui.components.LocalClose
import com.example.ui.components.PouredMenu
import com.example.ui.components.closing
import com.example.ui.components.WaterButton
import androidx.compose.runtime.saveable.listSaver
import androidx.compose.runtime.saveable.rememberSaveable
import com.example.ui.components.ChoiceButton
import com.example.ui.components.ChoiceLooks
import com.example.ui.components.Reveal
import com.example.ui.components.SearchBar
import com.example.ui.components.SwapIcon
import com.example.ui.components.OneLineText
import com.example.ui.components.QuietButton
import com.example.ui.theme.tabular
import com.example.ui.components.IconAction
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountBalance
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material.icons.filled.AutoStories
import androidx.compose.material.icons.filled.CheckBox
import androidx.compose.material.icons.filled.CheckBoxOutlineBlank
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.MedicalServices
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.Psychology
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.filled.WorkspacePremium
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.Product
import com.example.data.ProductCatalog
import com.example.ui.StudyViewModel
import com.example.ui.TranslationManager
import com.example.ui.components.PopupCard
import com.example.ui.components.IconTile
import com.example.ui.components.PrimaryButton
import com.example.ui.components.OutlineButton
import com.example.ui.components.personal
import com.example.ui.theme.brandFill
import com.example.ui.theme.mutedText

/** Every package has its own icon; the colour is always the app's emerald. */
class PackageLook(val icon: ImageVector) {
    val color: Color @Composable get() = brandFill
}

fun packageLook(packageId: String): PackageLook = PackageLook(
    when (ProductCatalog.familyOf(packageId)) {
        "freshman" -> Icons.Default.AccountBalance
        "uat" -> Icons.Default.Psychology
        "university" -> Icons.Default.MenuBook
        "exit_exam" -> Icons.Default.WorkspacePremium
        "coc" -> Icons.Default.MedicalServices
        "remedial" -> Icons.Default.AutoStories
        else -> Icons.Default.School
    }
)

/** The package name, short enough for the trail in the header. */
fun packageCrumb(packageId: String, t: (String) -> String): String = t(packageTitleKey(packageId)).substringBefore(" (")

private fun uatLabel(product: Product, t: (String) -> String) = if (product.id == "uat_all") t("pkg_uat_all_title") else product.shortLabel

/** What the student is buying, e.g. "Natural Science Freshman" or "Economics". */
fun orderTitle(product: Product, t: (String) -> String): String = when (product.category) {
    "freshman" -> t(if (product.stream == "social_science") "pkg_freshman_social_title" else "pkg_freshman_natural_title")
    "euee" -> t("pkg_euee_title")
    "university" -> if (product.course != null) product.shortLabel else ProductCatalog.departmentNames[product.department] ?: t("pkg_dept_title")
    "exit_exam" -> t("pkg_exit_title")
    "remedial" -> t("pkg_remedial_title")
    else -> uatLabel(product, t)
}

/** The rest of the choice, e.g. "Year 3, Semester 1". Empty when there was nothing to choose. */
fun orderDetails(product: Product, t: (String) -> String): String = listOfNotNull(
    if (product.course != null) ProductCatalog.departmentNames[product.department]?.departmentShortName else null,
    if (product.courses.isNotEmpty()) t("courses_n").replace("{n}", "${product.courses.size}") else null,
    // Courses that are bought together can be from different years
    product.academicYear?.takeIf { product.category == "university" && product.courses.isEmpty() }?.let { t("year_n").replace("{n}", "$it") },
    if (product.category == "euee") t(if (product.stream == "social_science") "stream_social" else "stream_natural") else null,
    planLabel(if (product.course != null) product.field.orEmpty() else product.plan, t)
).joinToString(", ")

/** "BAIS" for "Business Administration and Information Systems (BAIS)". */
val String.departmentShortName: String get() = substringAfter("(").substringBefore(")")

/** The words of an order: courses have their own, everything else those of its package. */
fun wordsOf(product: Product): String = if (product.course != null) "course" else if (product.courses.isNotEmpty()) "courses" else ProductCatalog.familyOf(product.id)

private fun planLabel(plan: String, t: (String) -> String): String? = when (plan) {
    "sem1" -> t("plan_sem1")
    "sem2" -> t("plan_sem2")
    "full_year" -> t("plan_full_year")
    else -> null
}

private class OrderChoice(private val packageId: String, savedDepartment: String, savedYear: String, savedSemester: Int) {
    val family = ProductCatalog.familyOf(packageId)
    /** Only the first time: a student stays in their department. */
    val canPickDepartment = !ProductCatalog.isDepartment(savedDepartment)
    val asksStream = packageId in setOf("euee", "freshman", "remedial")
    var stream by mutableStateOf(if (packageId.endsWith("social")) "social" else "natural")
    var plan by mutableStateOf("full_year")

    /** Set when the student came from a locked course of a department. */
    val wanted: Product? = ProductCatalog.get(packageId)?.takeIf { it.course != null }
    var picked by mutableStateOf(listOfNotNull(wanted?.course))

    /** The courses to choose from are open, over the questions before them. */
    var showsCourses by mutableStateOf(wanted != null)
    var track by mutableStateOf(
        when {
            family == "coc" -> ProductCatalog.cocProducts.firstOrNull { it.id == packageId }?.id ?: "coc_medicine"
            ProductCatalog.uatProducts.any { it.id == packageId } -> packageId
            else -> "aau_uat"
        }
    )
    var department by mutableStateOf(ProductCatalog.departmentNames[wanted?.department] ?: savedDepartment.takeIf { it in ProductCatalog.departmentNames.values }.orEmpty())
    /** 0 until the student chose. */
    var year by mutableStateOf(wanted?.academicYear ?: if (savedYear.any(Char::isDigit)) ProductCatalog.yearNumberFor(savedYear).coerceIn(2, 4) else 0)
    var semester by mutableStateOf(when (wanted?.field) { "sem1" -> 1; "sem2" -> 2; else -> if (year == 0) 0 else savedSemester })

    /** Everything chosen, to keep it when the phone is turned. */
    var answers: List<String>
        get() = listOf(stream, plan, picked.joinToString(","), track, department, "$year", "$semester", "$showsCourses")
        set(saved) {
            stream = saved[0]
            plan = saved[1]
            picked = saved[2].split(",").filter { it.isNotEmpty() }
            track = saved[3]
            department = saved[4]
            year = saved[5].toInt().coerceAtMost(4)
            semester = saved[6].toInt()
            showsCourses = saved[7].toBoolean()
        }

    private val departmentKey get() = ProductCatalog.departmentKeyFor(department)
    val allCourses: List<Product> get() = if (department.isEmpty()) emptyList() else (2..4).flatMap { ProductCatalog.courseProducts(departmentKey, it) }
    val courses: List<Product> get() = allCourses.filter { it.academicYear == year && it.field == "sem$semester" }

    /** Everything that has to be known before the package can be opened. */
    val isAnswered: Boolean get() = when (family) {
        "university" -> department.isNotEmpty() && semester in ProductCatalog.semestersWithCourses(department, year)
        "exit_exam" -> department.isNotEmpty()
        else -> true
    }

    val product: Product? get() = when (family) {
        "freshman" -> ProductCatalog.get("freshman_${stream}_science_y1_$plan")
        "euee" -> ProductCatalog.get("euee_$stream")
        "uat", "coc" -> ProductCatalog.get(track)
        "remedial" -> ProductCatalog.get("remedial_$stream")
        "university" -> ProductCatalog.coursesProduct(departmentKey, picked)
        else -> ProductCatalog.get(packageId)
    }

    val trialPackageId: String get() = when (family) {
        "freshman", "euee", "remedial" -> "${family}_$stream"
        "uat", "coc" -> track
        else -> packageId
    }
}

/** Opens from a package in the list: pick the options, then buy or start the free trial. */
@Composable
fun EnrollmentConfirmationModal(packageId: String, viewModel: StudyViewModel, onDismiss: () -> Unit, onConfirm: (String) -> Unit) {
    val context = LocalContext.current
    PackageDialog(packageId, viewModel, locked = false, buyTag = "modal_upgrade_premium_button", onDismiss = onDismiss) { trialPackageId ->
        if (viewModel.freeTrialActivatedAtMillis.value == 0L) {
            viewModel.requestFreeTrialActivation(trialPackageId)
            onDismiss()
        } else {
            viewModel.activateFreeTrialConfirmed(trialPackageId, context)
            onConfirm(trialPackageId)
        }
    }
}

/** Opens when a student taps something the free trial does not include. */
@Composable
fun FreeTrialPaywallDialog(packageId: String, viewModel: StudyViewModel, onDismiss: () -> Unit) {
    PackageDialog(packageId, viewModel, locked = true, buyTag = "paywall_ultimate_premium_upgrade", onDismiss = onDismiss, onTrial = null)
}

@Composable
private fun PackageDialog(
    packageId: String,
    viewModel: StudyViewModel,
    locked: Boolean,
    buyTag: String,
    onDismiss: () -> Unit,
    onTrial: ((String) -> Unit)?
) {
    val lang by viewModel.currentLanguage.collectAsState()
    val name by viewModel.studentName.collectAsState()
    fun t(key: String) = TranslationManager.get(key, lang)
    fun start() = OrderChoice(packageId, viewModel.academicDepartment.value, viewModel.academicYear.value, viewModel.academicSemester.value)
    val choice = rememberSaveable(packageId, saver = listSaver({ it.answers }, { saved -> start().also { it.answers = saved } })) { start() }
    val look = packageLook(packageId)
    val product = choice.product
    val isUniversity = choice.family == "university"

    if (isUniversity && choice.showsCourses) {
        CoursesDialog(choice, viewModel, ::t, onBack = { if (choice.wanted != null) onDismiss() else choice.showsCourses = false }) { order ->
            onDismiss()
            viewModel.placeOrder(order)
        }
        return
    }

    PopupCard(
        onDismiss = onDismiss,
        actions = {
            // Without a price the package is only announced
            if (product != null && product.amount == null) {
                Text(t("remedial_soon"), modifier = Modifier.testTag("package_hint"), style = MaterialTheme.typography.bodyMedium, color = mutedText)
                QuietButton(t("btn_back"), "package_soon_close", Modifier.fillMaxWidth(), onClick = closing(onDismiss))
                return@PopupCard
            }
            if (!choice.isAnswered) {
                Text(t(if (isUniversity) "choose_semester_first" else "choose_department_first"), modifier = Modifier.testTag("package_hint"), style = MaterialTheme.typography.bodyMedium, color = mutedText)
            } else if (!isUniversity && product != null) {
                Row {
                    Text(t("pay_total"), style = MaterialTheme.typography.bodyLarge, color = mutedText, modifier = Modifier.weight(1f).alignByBaseline())
                    Text(
                        "${product.amount} ${product.currency}", style = MaterialTheme.typography.displayLarge.tabular,
                        modifier = Modifier.alignByBaseline().testTag("package_price")
                    )
                }
            }
            if (isUniversity) {
                PrimaryButton(t("choose_courses"), null, "order_choose_courses", Modifier.fillMaxWidth(), enabled = choice.isAnswered, isMain = true) {
                    // The own department goes along with the student into the next semester
                    if (choice.department == viewModel.academicDepartment.value) viewModel.saveDepartmentSetup(choice.department, "Year ${choice.year}", choice.semester)
                    choice.showsCourses = true
                }
            } else {
                PrimaryButton(t("buy_${choice.family}"), null, buyTag, Modifier.fillMaxWidth(), enabled = product != null && choice.isAnswered, isMain = true) { if (product != null) { onDismiss(); viewModel.placeOrder(product, choice.department) } }
            }
            if (onTrial != null) {
                OutlineButton(t("btn_activate_trial"), null, "modal_confirm_button", Modifier.fillMaxWidth(), enabled = choice.isAnswered) {
                    if (isUniversity) viewModel.saveDepartmentSetup(choice.department, "Year ${choice.year}", choice.semester)
                    if (choice.family == "exit_exam") viewModel.saveDepartmentSetup(choice.department, viewModel.academicYear.value)
                    onTrial(choice.trialPackageId)
                }
            }
        }
    ) {
        Row(verticalAlignment = Alignment.Top, horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            IconTile(look.icon, size = 52.dp)
            Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                OneLineText(packageTitle(choice, ::t), MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold), modifier = Modifier.semantics { heading() })
                if (!locked) Text(offerText(choice, ::t), style = MaterialTheme.typography.bodyMedium, color = mutedText, modifier = Modifier.testTag("package_offer"))
            }
            IconAction(Icons.Default.Close, t("btn_cancel_back"), modifier = Modifier.offset(x = 12.dp, y = (-12).dp).testTag("package_close"), tint = mutedText, onClick = closing(onDismiss))
        }
        if (locked) {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(personal(t("locked_${choice.family}"), name), style = MaterialTheme.typography.titleMedium, modifier = Modifier.testTag("package_locked"))
                Text(offerText(choice, ::t), style = MaterialTheme.typography.bodyMedium, color = mutedText, modifier = Modifier.testTag("package_offer"))
            }
        }
        OrderOptions(choice, ::t)
    }
}

/** The three UAT packages hold different lessons, so each has its own text. */
private fun offerText(choice: OrderChoice, t: (String) -> String): String =
    t(if (choice.family == "uat") "offer_${choice.track}" else "offer_${choice.family}")

private fun packageTitle(choice: OrderChoice, t: (String) -> String): String = when (choice.family) {
    "freshman" -> t("pkg_freshman_title")
    "uat" -> t("pkg_uat_title")
    "university" -> t("pkg_dept_title")
    "exit_exam" -> t("pkg_exit_title")
    "coc" -> "COC"
    "remedial" -> t("pkg_remedial_title")
    else -> t("pkg_euee_title")
}

@Composable
private fun OrderOptions(choice: OrderChoice, t: (String) -> String) {
    if (choice.asksStream) {
        Choices(t("modal_choose_stream")) {
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                ChoiceRow(t("stream_natural"), null, choice.stream == "natural", "order_natural", Modifier.weight(1f)) { choice.stream = "natural" }
                ChoiceRow(t("stream_social"), null, choice.stream == "social", "order_social", Modifier.weight(1f)) { choice.stream = "social" }
            }
        }
    }
    if (choice.family == "uat" || choice.family == "coc") {
        Choices(t("choose_exam")) {
            (if (choice.family == "uat") ProductCatalog.uatProducts else ProductCatalog.cocProducts).forEach {
                ChoiceRow(uatLabel(it, t), "${it.amount} ETB", choice.track == it.id, "order_${it.id}") { choice.track = it.id }
            }
        }
    }
    if (choice.family == "university" || choice.family == "exit_exam") {
        DepartmentPicker(choice, t)
        if (choice.canPickDepartment) Text(t("department_final"), style = MaterialTheme.typography.bodyMedium, color = mutedText)
    }
    if (choice.family == "university") YearAndSemester(choice.department, choice.year, choice.semester, t) { year, semester -> choice.year = year; choice.semester = semester }
    if (choice.family == "freshman") {
        Choices(t("choose_plan")) {
            ChoiceRow(t("plan_sem1"), "${ProductCatalog.PRICE_SEMESTER_ETB} ETB", choice.plan == "sem1", "order_sem1") { choice.plan = "sem1" }
            ChoiceRow(t("plan_sem2"), "${ProductCatalog.PRICE_SEMESTER_ETB} ETB", choice.plan == "sem2", "order_sem2") { choice.plan = "sem2" }
            ChoiceRow(
                t("plan_full_year"), "${ProductCatalog.PRICE_FULL_YEAR_ETB} ETB", choice.plan == "full_year", "order_full_year", Modifier,
                note = t("plan_saving").replace("{amount}", "${ProductCatalog.FULL_YEAR_SAVINGS_ETB} ETB")
            ) { choice.plan = "full_year" }
        }
    }
}

/** First the year. The semesters of that year come out under it and are asked again for every other year. */
@Composable
fun YearAndSemester(department: String, year: Int, semester: Int, t: (String) -> String, onChange: (year: Int, semester: Int) -> Unit) {
    // Only years and semesters with courses: no year 5, no Psychology year 4, no Information Sciences year 4 semester 2.
    // Before a department is chosen, the years every department shares are shown.
    val years = ProductCatalog.yearsWithCourses(department).ifEmpty { (2..4).toList() }
    val semesters = ProductCatalog.semestersWithCourses(department, year).ifEmpty { if (department.isEmpty() && year > 0) listOf(1, 2) else emptyList() }
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        SmallTitle(t("choose_year"))
        TakingTurns { Row(Modifier.fillMaxWidth().selectableGroup(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            years.forEach { number ->
                ChoiceButton(year == number, "order_year_$number", { if (year != number) onChange(number, 0) }, Modifier.weight(1f)) {
                    Box(Modifier.heightIn(min = 48.dp), contentAlignment = Alignment.Center) { Text("$number", fontWeight = FontWeight.Bold) }
                }
            }
        } }
        Reveal(semesters.isNotEmpty()) {
            Column(Modifier.padding(top = 8.dp)) {
                Choices(t("choose_semester").replace("{year}", t("year_n").replace("{n}", "$year"))) {
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        semesters.forEach { number -> ChoiceRow(t("plan_sem$number"), null, semester == number, "order_semester_$number", Modifier.weight(1f)) { onChange(year, number) } }
                    }
                }
            }
        }
    }
}

/** The last step before the payment page: up to seven courses, paid one by one. Searching looks through every semester of the department. */
@Composable
private fun CoursesDialog(choice: OrderChoice, viewModel: StudyViewModel, t: (String) -> String, onBack: () -> Unit, onBuy: (Product) -> Unit) {
    val progress by viewModel.userProgress.collectAsState()
    val withLessons by viewModel.subjectIdsWithLessons.collectAsState()
    var search by rememberSaveable { mutableStateOf("") }
    // The list comes a moment after the page. What has no lessons yet is not sold, also when the student came from that course
    LaunchedEffect(withLessons) { if (withLessons.isNotEmpty()) choice.picked = choice.picked.filter { it in withLessons } }
    // An older purchase of the whole department has every course already
    val hasAll = progress.paymentStatus == "approved" && viewModel.isPackagePurchased(progress.purchasedPackageId, "department")
    val owned = viewModel.boughtCourses(progress).map { it.id }
    val shown = if (search.isBlank()) choice.courses else choice.allCourses.filter { matchesSearch(it.shortLabel, search) }
    val product = choice.product
    val count = choice.picked.size
    val isFull = count >= ProductCatalog.MAX_COURSES
    fun place(course: Product) = t("year_n").replace("{n}", "${course.academicYear}") + ", " + t("plan_${course.field}")

    PopupCard(
        onDismiss = onBack,
        actions = {
            Row {
                Text(t("courses_picked").replace("{n}", "$count").replace("{max}", "${ProductCatalog.MAX_COURSES}"), style = MaterialTheme.typography.bodyLarge, color = mutedText, modifier = Modifier.weight(1f).alignByBaseline().testTag("courses_count"))
                if (product != null) Text("${product.amount} ${product.currency}", style = MaterialTheme.typography.displayLarge.tabular, modifier = Modifier.alignByBaseline().testTag("package_price"))
            }
            val saved = count * ProductCatalog.PRICE_COURSE_ETB - (product?.amount ?: 0)
            if (product != null && saved > 0) Text(t("plan_saving").replace("{amount}", "$saved ETB"), style = MaterialTheme.typography.bodyMedium, color = mutedText, modifier = Modifier.testTag("courses_saving"))
            PrimaryButton(t("courses_pay"), null, "courses_pay", Modifier.fillMaxWidth(), enabled = product != null, isMain = true) { if (product != null) onBuy(product) }
        }
    ) {
        Row(verticalAlignment = Alignment.Top, horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text(t("choose_courses"), style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold), modifier = Modifier.semantics { heading() })
                Text(
                    "${choice.department.substringBefore(" (")}, " + t("year_n").replace("{n}", "${choice.year}") + ", " + t("plan_sem${choice.semester}"),
                    style = MaterialTheme.typography.bodyMedium, color = mutedText
                )
            }
            IconAction(Icons.Default.Close, t("btn_cancel_back"), modifier = Modifier.offset(x = 12.dp, y = (-12).dp).testTag("courses_close"), tint = mutedText, onClick = closing(onBack))
        }
        SearchBar(search, { search = it }, t("search_courses"), t("search_courses_example"), t("btn_clear_search"), "course_search")
        Text(t(if (isFull) "courses_full" else "courses_note").replace("{max}", "${ProductCatalog.MAX_COURSES}"), style = MaterialTheme.typography.bodyMedium, color = mutedText, modifier = Modifier.testTag("courses_note"))
        val discounts = ProductCatalog.COURSE_DISCOUNT_PERCENT
        Text(
            t("courses_cheaper").replace("{few}", "${discounts.keys.min()}").replace("{less}", "${discounts.values.min()}").replace("{many}", "${discounts.keys.max()}").replace("{most}", "${discounts.values.max()}"),
            style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.SemiBold), color = accentText
        )
        if (shown.isEmpty()) Text(t(if (search.isBlank()) "course_none_semester" else "course_not_found"), style = MaterialTheme.typography.bodyLarge, color = mutedText, modifier = Modifier.testTag("courses_empty"))
        // What was ticked stays in sight, also when it is from another semester
        val elsewhere = if (search.isBlank()) choice.allCourses.filter { it.course in choice.picked && it !in shown } else emptyList()
        TakingTurns {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                (elsewhere + shown).forEach { course ->
                    val id = course.course!!
                    val isPicked = id in choice.picked
                    val isOwned = hasAll || id in owned
                    val isReady = withLessons.isEmpty() || id in withLessons
                    CourseCheck(
                        course.shortLabel, "${course.amount} ETB",
                        note = listOfNotNull(
                            if (search.isNotBlank() || course in elsewhere) place(course) else null,
                            if (isOwned) t("package_yours") else if (!isReady) t("course_soon") else null
                        ).joinToString(". ").ifEmpty { null },
                        isPicked, enabled = !isOwned && (isPicked || (isReady && !isFull)), tag = "pick_$id"
                    ) { choice.picked = if (isPicked) choice.picked - id else choice.picked + id }
                }
            }
        }
        var isAsking by rememberSaveable { mutableStateOf(false) }
        OutlineButton(t("course_request"), null, "course_request", Modifier.fillMaxWidth()) { isAsking = true }
        if (isAsking) CourseRequestDialog(viewModel, choice.department, choice.year, choice.semester, search, t) { isAsking = false }
    }
}

@Composable
private fun CourseCheck(name: String, price: String, note: String?, isPicked: Boolean, enabled: Boolean, tag: String, onClick: () -> Unit) {
    val isLarge = LocalDensity.current.fontScale > 1.15f // beside the price a long word would then break in two
    @Composable fun Price() = Text(price, style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.Bold).tabular)
    ChoiceButton(isPicked, tag, onClick, Modifier.fillMaxWidth(), look = if (isPicked) ChoiceLooks.picked else if (enabled) ChoiceLooks.idle else ChoiceLooks.off, enabled = enabled, role = Role.Checkbox) {
        Row(
            Modifier.heightIn(min = 56.dp).padding(horizontal = 16.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            SwapIcon(if (isPicked) Icons.Default.CheckBox else Icons.Default.CheckBoxOutlineBlank, null, LocalContentColor.current, Modifier.size(24.dp))
            Column(Modifier.weight(1f)) {
                Text(name, fontWeight = FontWeight.SemiBold)
                if (isLarge) Price()
                if (note != null) Text(note, style = MaterialTheme.typography.bodySmall)
            }
            if (!isLarge) Price()
        }
    }
}

@Composable
private fun DepartmentPicker(choice: OrderChoice, t: (String) -> String) {
    var open by remember { mutableStateOf(false) }
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        SmallTitle(t(if (choice.canPickDepartment) "choose_department" else "home_department"))
        if (!choice.canPickDepartment) Text(choice.department, style = MaterialTheme.typography.bodyLarge, color = MaterialTheme.colorScheme.onSurface, modifier = Modifier.testTag("order_own_department"))
        else Box {
            WaterButton({ open = true }, Modifier.fillMaxWidth().testTag("order_department"), height = 52.dp) {
                Text(
                    choice.department.ifEmpty { t("choose_department") },
                    color = if (choice.department.isEmpty()) mutedText else MaterialTheme.colorScheme.onSurface,
                    modifier = Modifier.weight(1f)
                )
                Icon(Icons.Default.ArrowDropDown, contentDescription = null, tint = mutedText)
            }
            if (open) PouredMenu({ open = false }) {
                val close = LocalClose.current
                ProductCatalog.departmentNames.values.forEach { name ->
                    DropdownMenuItem(
                        text = { Text(name, color = MaterialTheme.colorScheme.onSurface) },
                        onClick = { close { choice.department = name; open = false } }
                    )
                }
            }
        }
    }
}

@Composable
private fun SmallTitle(text: String) =
    Text(text, style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold), color = MaterialTheme.colorScheme.onSurface)

@Composable
private fun Choices(title: String, rows: @Composable () -> Unit) {
    TakingTurns {
        Column(Modifier.selectableGroup(), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            SmallTitle(title)
            rows()
        }
    }
}

@Composable
private fun ChoiceRow(label: String, price: String?, selected: Boolean, tag: String, modifier: Modifier = Modifier, note: String? = null, onClick: () -> Unit) {
    ChoiceButton(selected, tag, onClick, modifier.fillMaxWidth()) {
        Row(
            Modifier.heightIn(min = 48.dp).padding(horizontal = 16.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Column(Modifier.weight(1f)) {
                Text(label, fontWeight = FontWeight.SemiBold)
                if (note != null) Text(note, style = MaterialTheme.typography.bodySmall)
            }
            if (price != null) Text(price, style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.Bold).tabular)
        }
    }
}

/** Asked once, before the 72 hours start. */
@Composable
fun FreeTrialConfirmationModal(currentLang: String, onDismiss: () -> Unit, onConfirm: () -> Unit) {
    fun t(key: String) = TranslationManager.get(key, currentLang)
    PopupCard(
        onDismiss = onDismiss,
        actions = {
            PrimaryButton(t("btn_activate_trial"), null, "trial_confirm_button", Modifier.fillMaxWidth(), isMain = true, onClick = onConfirm)
            QuietButton(t("btn_cancel_back"), "trial_cancel", Modifier.fillMaxWidth(), onClick = closing(onDismiss))
        }
    ) {
        Text(t("trial_confirm_title"), style = MaterialTheme.typography.titleLarge, modifier = Modifier.semantics { heading() })
        Text(t("trial_confirm_desc"), style = MaterialTheme.typography.bodyLarge, color = mutedText)
    }
}
