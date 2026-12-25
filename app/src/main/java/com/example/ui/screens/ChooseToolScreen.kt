package com.example.ui.screens

import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.heading
import com.example.ui.components.LocalThemeWave
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.ads.AdsManager
import com.example.ads.InterstitialAdManager
import com.example.data.ProductCatalog
import com.example.ui.StudyViewModel
import com.example.ui.TranslationManager
import com.example.ui.components.*
import com.example.ui.theme.*

/** The package that fits the class the student chose on the welcome pages. */
fun recommendedPackageFor(classLevel: String): String? = when {
    classLevel.contains("UAT") -> "aau_uat"
    classLevel.contains("COC") -> "coc"
    classLevel.contains("Freshman") -> "freshman"
    classLevel.contains("Department") -> "department"
    classLevel.contains("Exit") -> "exit_exam"
    classLevel.contains("Grade 12") -> "euee"
    else -> null
}

private val packageTexts = mapOf("euee" to "offer_euee", "aau_uat" to "pkg_uat_desc", "freshman" to "offer_freshman", "department" to "offer_university", "exit_exam" to "offer_exit_exam")

// In the order students need them
private val packages = listOf("euee" to "euee", "aau_uat" to "uat", "freshman" to "freshman", "department" to "dept", "exit_exam" to "exit")

@Composable
fun ChooseToolScreen(viewModel: StudyViewModel) {
    val progress by viewModel.userProgress.collectAsState()
    val asked by viewModel.enrollmentConfirmationPackage.collectAsState()
    val lang by viewModel.currentLanguage.collectAsState()
    val name by viewModel.studentName.collectAsState()
    val classLevel by viewModel.studentClassLevel.collectAsState()
    val isDark by viewModel.isDarkTheme.collectAsState()
    val context = LocalContext.current
    val wave = LocalThemeWave.current
    var choosesLanguage by remember { mutableStateOf(false) }
    fun t(key: String) = TranslationManager.get(key, lang)

    fun withAd(action: () -> Unit) {
        val activity = AdsManager.findActivity(context)
        if (activity != null) InterstitialAdManager.showIfAllowed(activity) { action() } else action()
    }

    val bought = progress.purchasedPackageId.ifEmpty { if (progress.paymentStatus == "approved") progress.activePackageId ?: "euee_natural" else "" }
    fun isBought(id: String) = viewModel.isPackagePurchased(bought, id) || (id == "department" && viewModel.boughtCourses(progress).isNotEmpty())
    fun open(id: String) {
        if (!isBought(id)) {
            viewModel.enrollmentConfirmationPackage.value = id
            return
        }
        val home = bought.split(",").map { ProductCatalog.homePackageFor(it.trim()) }.firstOrNull { ProductCatalog.familyOf(it) == ProductCatalog.familyOf(id) } ?: id
        withAd {
            viewModel.enrollInPackage(if (home == "euee") "euee_natural" else home)
            viewModel.currentTab.value = "home"
        }
    }

    // Where the student is now comes first, then what they paid for, then the rest in the order of the years
    val now = recommendedPackageFor(classLevel)
    val first = now?.takeIf { id -> packages.any { it.first == id } } ?: packages.map { it.first }.let { ids -> ids.firstOrNull(::isBought) ?: if (now == "coc") "freshman" else ids.first() }

    LazyColumn(Modifier.fillMaxSize(), contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
        item {
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Column(Modifier.weight(1f)) {
                    PageTitle(t("choose_tool"))
                    Text(t("choose_tool_desc"), style = MaterialTheme.typography.bodyLarge, color = mutedText)
                }
                HeaderPill("theme_toggle", { wave(viewModel::toggleDarkTheme) }) {
                    SwapIcon(if (isDark) Icons.Default.DarkMode else Icons.Default.WbSunny, contentDescription = t("profile_dark"), tint = MaterialTheme.colorScheme.onSurface, modifier = Modifier.size(24.dp))
                }
                HeaderPill("language_button", { choosesLanguage = true }) {
                    Icon(Icons.Default.Language, contentDescription = t("pref_lang_title"), tint = MaterialTheme.colorScheme.onSurface, modifier = Modifier.size(24.dp))
                }
            }
        }
        // The app has no COC lessons yet, so a COC student is told so instead of being sold something
        if (now == "coc") item(key = "coc") {
            PackageCard(t("next_coc"), t("coc_soon"), packageLook("coc").icon, badge = t("status_coming_soon"), action = null, tag = "package_coc", onOpen = null)
        }
        items(packages.sortedBy { (id, _) -> when { id == first -> 0; isBought(id) -> 1; else -> 2 } }, key = { it.first }) { (id, key) ->
            PackageCard(
                title = t("pkg_${key}_title"), text = t(packageTexts.getValue(id)), icon = packageLook(id).icon,
                badge = when { isBought(id) -> t("package_yours"); id == now -> personal(t("package_for_you"), name); else -> null },
                action = if (id == first) t(if (isBought(id)) "btn_open" else "package_start") else null,
                tag = "enroll_button_$id"
            ) { open(id) }
        }
        item { LegalLinksFooter(currentLang = lang, screenTagPrefix = "choosetool") }
    }

    asked?.let { id ->
        EnrollmentConfirmationModal(id, viewModel, onDismiss = { viewModel.enrollmentConfirmationPackage.value = null }) { chosen ->
            withAd {
                viewModel.enrollInPackage(chosen)
                viewModel.currentTab.value = "home"
            }
        }
    }
    if (choosesLanguage) LanguageDialog(viewModel) { choosesLanguage = false }
}

/** Only the first card has a green button. On the others the whole card is the button. */
@Composable
private fun PackageCard(title: String, text: String, icon: ImageVector, badge: String?, action: String?, tag: String, onOpen: (() -> Unit)?) {
    val card = Modifier.fillMaxWidth().clip(CardShape)
    Surface(
        shape = CardShape, color = cardColor, border = if (action != null) BorderStroke(1.5.dp, EmeraldPrimary) else cardBorder,
        modifier = if (onOpen == null) card.testTag(tag) else if (action != null) card else card.focusRing(CardShape).clickable(role = Role.Button, onClick = onOpen).testTag(tag)
    ) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                IconTile(icon)
                Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text(
                        title, style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
                        color = if (isDarkSurface) Color.White else IndigoSecondary
                    )
                    if (badge != null) GoldBadge(badge)
                }
                if (action == null && onOpen != null) Icon(Icons.Default.ChevronRight, contentDescription = null, tint = mutedText)
            }
            Text(text, style = MaterialTheme.typography.bodyMedium, color = mutedText)
            if (action != null && onOpen != null) PrimaryButton(action, null, tag, Modifier.fillMaxWidth().padding(top = 8.dp), isMain = true, onClick = onOpen)
        }
    }
}

@Composable
fun LanguageDialog(viewModel: StudyViewModel, onDismiss: () -> Unit) {
    val lang by viewModel.currentLanguage.collectAsState()
    fun t(key: String) = TranslationManager.get(key, lang)
    PopupCard(onDismiss, actions = { QuietButton(t("btn_cancel"), "dialog_cancel", Modifier.fillMaxWidth(), onClick = onDismiss) }) {
        Text(t("pref_lang_title"), style = MaterialTheme.typography.titleLarge, modifier = Modifier.semantics { heading() })
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            languageOptions.forEach { (code, label) ->
                OptionRow(label, lang == code, "language_$code") {
                    if (code != lang) { viewModel.setLanguage(code); viewModel.confirm("done_language") }
                    onDismiss()
                }
            }
        }
    }
}
