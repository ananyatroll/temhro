package com.example.ui.screens

import com.example.ui.components.behindGlass
import androidx.compose.runtime.saveable.listSaver
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.foundation.ExperimentalFoundationApi
import com.example.ui.components.ChoiceButton
import com.example.ui.components.glassLight
import com.example.ui.components.popupColor
import com.example.ui.components.OneLineText
import com.example.ui.components.QuietButton
import com.example.ui.theme.tabular
import com.example.ui.components.IconAction
import com.example.ui.theme.ControlShape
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
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.MedicalServices
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.Psychology
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.filled.WorkspacePremium
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.foundation.relocation.BringIntoViewRequester
import androidx.compose.foundation.relocation.bringIntoViewRequester
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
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
import androidx.compose.ui.platform.testTag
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
    else -> uatLabel(product, t)
}

/** The rest of the choice, e.g. "Year 3, Semester 1". Empty when there was nothing to choose. */
fun orderDetails(product: Product, t: (String) -> String): String = listOfNotNull(
    if (product.course != null) ProductCatalog.departmentNames[product.department]?.departmentShortName else null,
    product.academicYear?.takeIf { product.category == "university" }?.let { t("year_n").replace("{n}", "$it") },
    if (product.category == "euee") t(if (product.stream == "social_science") "stream_social" else "stream_natural") else null,
    planLabel(if (product.course != null) product.field.orEmpty() else product.plan, t)
).joinToString(", ")

/** "BAIS" for "Business Administration and Information Systems (BAIS)". */
private val String.departmentShortName: String get() = substringAfter("(").substringBefore(")")

/** The words of an order: a single course has its own, everything else those of its package. */
fun wordsOf(product: Product): String = if (product.course != null) "course" else ProductCatalog.familyOf(product.id)

private fun planLabel(plan: String, t: (String) -> String): String? = when (plan) {
    "sem1" -> t("plan_sem1")
    "sem2" -> t("plan_sem2")
    "full_year" -> t("plan_full_year")
    else -> null
}

private class OrderChoice(private val packageId: String, savedDepartment: String, savedYear: String) {
    val family = ProductCatalog.familyOf(packageId)
    val asksStream = packageId == "euee" || packageId == "freshman"
    var stream by mutableStateOf(if (packageId.endsWith("social")) "social" else "natural")
    var plan by mutableStateOf("full_year")

    /** Set when the student came from a locked course of a department. */
    val wanted: Product? = ProductCatalog.get(packageId)?.takeIf { it.course != null }
    var course by mutableStateOf(wanted?.course)
    var track by mutableStateOf(
        when {
            family == "coc" -> ProductCatalog.cocProducts.firstOrNull { it.id == packageId }?.id ?: "coc_medicine"
            ProductCatalog.uatProducts.any { it.id == packageId } -> packageId
            else -> "aau_uat"
        }
    )
    var department by mutableStateOf(ProductCatalog.departmentNames[wanted?.department] ?: savedDepartment.takeIf { it in ProductCatalog.departmentNames.values }.orEmpty())
    var year by mutableStateOf(wanted?.academicYear ?: ProductCatalog.yearNumberFor(savedYear).coerceIn(2, 5))

    /** Everything chosen, to keep it when the phone is turned. */
    var answers: List<String>
        get() = listOf(stream, plan, course.orEmpty(), track, department, "$year")
        set(saved) {
            stream = saved[0]
            plan = saved[1]
            course = saved[2].ifEmpty { null }
            track = saved[3]
            department = saved[4]
            year = saved[5].toInt()
        }

    val courses: List<Product> get() = if (department.isEmpty()) emptyList() else ProductCatalog.courseProducts(ProductCatalog.departmentKeyFor(department), year)
    val product: Product? get() = if (plan == "course") courses.firstOrNull { it.course == course } else product(plan)

    fun product(plan: String): Product? = when (family) {
        "freshman" -> ProductCatalog.get("freshman_${stream}_science_y1_$plan")
        "euee" -> ProductCatalog.get("euee_$stream")
        "uat", "coc" -> ProductCatalog.get(track)
        // Without a department there is no product, so the buy button waits for one
        "university" -> ProductCatalog.get("university_${ProductCatalog.departmentKeyFor(department)}_y${year}_$plan")
        else -> ProductCatalog.get(packageId)
    }

    val trialPackageId: String get() = when (family) {
        "freshman", "euee" -> "${family}_$stream"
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
    fun start() = OrderChoice(packageId, viewModel.academicDepartment.value, viewModel.academicYear.value)
    val choice = rememberSaveable(packageId, saver = listSaver({ it.answers }, { saved -> start().also { it.answers = saved } })) { start() }
    val look = packageLook(packageId)
    val product = choice.product
    val withLessons by viewModel.subjectIdsWithLessons.collectAsState()
    // A course that is not ready cannot be sold, so then the dialog starts with the semesters
    LaunchedEffect(choice, withLessons) { if (choice.wanted?.course in withLessons) choice.plan = "course" }
    val isReady = product?.course == null || product.course in withLessons

    PopupCard(
        onDismiss = onDismiss,
        actions = {
            if (product == null || !isReady) {
                Text(t(if (choice.department.isEmpty()) "choose_department_first" else if (product == null) "choose_course_first" else "course_not_ready"), modifier = Modifier.testTag("package_hint"), style = MaterialTheme.typography.bodyMedium, color = mutedText)
            } else {
                Row {
                    Text(t("pay_total"), style = MaterialTheme.typography.bodyLarge, color = mutedText, modifier = Modifier.weight(1f).alignByBaseline())
                    Text(
                        "${product.amount} ${product.currency}", style = MaterialTheme.typography.displayLarge.tabular,
                        modifier = Modifier.alignByBaseline().testTag("package_price")
                    )
                }
            }
            PrimaryButton(t(if (choice.plan == "course") "buy_course" else "buy_${choice.family}"), null, buyTag, Modifier.fillMaxWidth(), enabled = product != null && isReady, isMain = true) { if (product != null) { onDismiss(); viewModel.placeOrder(product) } }
            if (onTrial != null) {
                OutlineButton(t("btn_activate_trial"), null, "modal_confirm_button", Modifier.fillMaxWidth()) {
                    if (choice.family == "university" || choice.family == "exit_exam") viewModel.saveDepartmentSetup(choice.department, "Year ${choice.year}")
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
            IconAction(Icons.Default.Close, t("btn_cancel_back"), modifier = Modifier.offset(x = 12.dp, y = (-12).dp).testTag("package_close"), tint = mutedText, onClick = onDismiss)
        }
        if (locked) {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(personal(t("locked_${choice.family}"), name), style = MaterialTheme.typography.titleMedium, modifier = Modifier.testTag("package_locked"))
                Text(offerText(choice, ::t), style = MaterialTheme.typography.bodyMedium, color = mutedText, modifier = Modifier.testTag("package_offer"))
            }
        }
        OrderOptions(choice, withLessons, ::t)
    }
}

/** The three UAT packages hold different lessons, so each has its own text. */
private fun offerText(choice: OrderChoice, t: (String) -> String): String =
    t(if (choice.plan == "course") "offer_course" else if (choice.family == "uat") "offer_${choice.track}" else "offer_${choice.family}")

private fun packageTitle(choice: OrderChoice, t: (String) -> String): String = when (choice.family) {
    "freshman" -> t("pkg_freshman_title")
    "uat" -> t("pkg_uat_title")
    "university" -> t("pkg_dept_title")
    "exit_exam" -> t("pkg_exit_title")
    "coc" -> "COC"
    else -> t("pkg_euee_title")
}

@Composable
private fun OrderOptions(choice: OrderChoice, withLessons: Set<String>, t: (String) -> String) {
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
    }
    if (choice.family == "university") {
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            SmallTitle(t("choose_year"))
            Row(Modifier.fillMaxWidth().selectableGroup(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                (2..5).forEach { year ->
                    val selected = choice.year == year
                    ChoiceButton(selected, "order_year_$year", { choice.year = year }, Modifier.weight(1f)) {
                        Box(Modifier.heightIn(min = 48.dp), contentAlignment = Alignment.Center) { Text("$year", fontWeight = FontWeight.Bold) }
                    }
                }
            }
        }
    }
    if (choice.family == "university" || choice.family == "freshman") {
        Choices(t("choose_plan")) {
            ChoiceRow(t("plan_sem1"), "${ProductCatalog.PRICE_SEMESTER_ETB} ETB", choice.plan == "sem1", "order_sem1") { choice.plan = "sem1" }
            ChoiceRow(t("plan_sem2"), "${ProductCatalog.PRICE_SEMESTER_ETB} ETB", choice.plan == "sem2", "order_sem2") { choice.plan = "sem2" }
            ChoiceRow(
                t("plan_full_year"), "${ProductCatalog.PRICE_FULL_YEAR_ETB} ETB", choice.plan == "full_year", "order_full_year", Modifier,
                note = t("plan_saving").replace("{amount}", "${ProductCatalog.FULL_YEAR_SAVINGS_ETB} ETB")
            ) { choice.plan = "full_year" }
            if (choice.family == "university") {
                ChoiceRow(t("plan_course"), "${ProductCatalog.PRICE_COURSE_ETB} ETB", choice.plan == "course", "order_course", note = t("plan_course_note")) { choice.plan = "course" }
            }
        }
    }
    if (choice.plan == "course") CoursePicker(choice, withLessons, t)
}

/** The courses of the chosen year. All can be picked; the ones without lessons say so and cannot be bought yet. */
@OptIn(ExperimentalFoundationApi::class)
@Composable
private fun CoursePicker(choice: OrderChoice, withLessons: Set<String>, t: (String) -> String) {
    if (choice.department.isEmpty()) return
    val scroll = remember { BringIntoViewRequester() }
    LaunchedEffect(choice.year, choice.department) { scroll.bringIntoView() }
    Column(Modifier.bringIntoViewRequester(scroll), verticalArrangement = Arrangement.spacedBy(16.dp)) {
        if (choice.courses.isEmpty()) Text(t("course_none_year"), style = MaterialTheme.typography.bodyMedium, color = mutedText)
        choice.courses.groupBy { it.field }.forEach { (semester, courses) ->
            Choices(t("plan_$semester")) {
                courses.forEach { course ->
                    ChoiceRow(
                        course.shortLabel, null, choice.course == course.course, "order_${course.course}",
                        note = if (course.course in withLessons) null else t("course_soon")
                    ) { choice.course = course.course }
                }
            }
        }
    }
}

@Composable
private fun DepartmentPicker(choice: OrderChoice, t: (String) -> String) {
    var open by remember { mutableStateOf(false) }
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        SmallTitle(t("choose_department"))
        Box {
            OutlinedButton(
                onClick = { open = true },
                shape = ControlShape,
                modifier = Modifier.fillMaxWidth().heightIn(min = 52.dp).testTag("order_department")
            ) {
                Text(
                    choice.department.ifEmpty { t("choose_department") },
                    color = if (choice.department.isEmpty()) mutedText else MaterialTheme.colorScheme.onSurface,
                    modifier = Modifier.weight(1f)
                )
                Icon(Icons.Default.ArrowDropDown, contentDescription = null, tint = mutedText)
            }
            DropdownMenu(expanded = open, onDismissRequest = { open = false }, modifier = Modifier.behindGlass(strength = 0.35f), containerColor = popupColor) {
                ProductCatalog.departmentNames.values.forEach { name ->
                    DropdownMenuItem(
                        text = { Text(name, color = MaterialTheme.colorScheme.onSurface) },
                        onClick = { choice.department = name; open = false }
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
    Column(Modifier.selectableGroup(), verticalArrangement = Arrangement.spacedBy(8.dp)) {
        SmallTitle(title)
        rows()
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
            QuietButton(t("btn_cancel_back"), "trial_cancel", Modifier.fillMaxWidth(), onClick = onDismiss)
        }
    ) {
        Text(t("trial_confirm_title"), style = MaterialTheme.typography.titleLarge, modifier = Modifier.semantics { heading() })
        Text(t("trial_confirm_desc"), style = MaterialTheme.typography.bodyLarge, color = mutedText)
    }
}
