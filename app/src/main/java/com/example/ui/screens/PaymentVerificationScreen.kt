package com.example.ui.screens

import com.example.ui.components.bounces
import com.example.ui.components.waterButton
import com.example.ui.components.hopping
import com.example.ui.components.ListSkeleton
import com.example.ui.components.LocalOnSurface
import com.example.ui.components.glass
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.graphics.Color
import com.example.ui.components.TextInput
import com.example.ui.components.Reveal
import com.example.ui.theme.CodeFontFamily
import com.example.ui.theme.tabular
import androidx.compose.ui.text.input.KeyboardCapitalization
import com.example.ui.components.IconAction
import com.example.ui.components.TopBar
import com.example.ui.components.PrimaryButton
import com.example.ui.components.OutlineButton
import com.example.ui.components.SwapIcon
import com.example.ui.components.CourseIcon
import com.example.ui.components.withoutCourseCode
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import com.example.data.pastedCode
import com.example.data.pastedPhone
import com.example.data.phoneNumberOrNull
import com.example.ui.theme.CardShape
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.ContentPaste
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.data.ProductCatalog
import com.example.ui.components.studyPage
import com.example.ui.StudyViewModel
import com.example.ui.TranslationManager
import com.example.ui.components.LegalLinksFooter
import com.example.ui.components.personal
import com.example.ui.theme.accentText
import com.example.ui.theme.mutedText

private const val PAYMENT_BOT = "https://t.me/tinatapp_bot"
private const val CBE_ACCOUNT = "1000721803477"
private const val TELEBIRR_PHONE = "+251932176773"
private const val ACCOUNT_NAME = "Ananya Bayable Balew"

/** Everything on this page comes from the order the student just made. */
@Composable
fun SleekPaymentVerificationScreen(viewModel: StudyViewModel, onClose: () -> Unit) {
    val lang by viewModel.currentLanguage.collectAsState()
    val name by viewModel.studentName.collectAsState()
    val error by viewModel.activationErrorMessage.collectAsState()
    val isActivating = viewModel.activationState.collectAsState().value != null
    val order = viewModel.purchaseRequest.collectAsState().value ?: return
    val product = ProductCatalog.get(order.productId) ?: return
    val check by viewModel.orderCheck.collectAsState()
    val withLessons by remember(product.id) { viewModel.subjectsWithLessons(product, order.department) }.collectAsState(emptyList())
    val included = if (product.courses.isEmpty()) withLessons else ProductCatalog.coursesOf(product.id).map { it.name }
    fun t(key: String) = TranslationManager.get(key, lang)

    val uriHandler = LocalUriHandler.current
    val family = ProductCatalog.familyOf(product.id)
    val details = orderDetails(product, ::t).ifEmpty { order.department.orEmpty() }
    val packageName = listOf(orderTitle(product, ::t), details).filter { it.isNotEmpty() }.joinToString(", ")
    val price = "${order.amount} ${order.currency}"
    var phone by rememberSaveable { mutableStateOf("") }
    var code by rememberSaveable { mutableStateOf("") }
    // The field whose paste button found nothing to paste
    var emptyPaste by remember { mutableStateOf<String?>(null) }
    val clipboard = LocalClipboardManager.current
    fun paste(field: String, onText: (String) -> Unit) {
        val copied = clipboard.getText()?.text.orEmpty()
        emptyPaste = if (copied.isBlank()) field else null
        if (copied.isNotBlank()) onText(copied)
    }

    BackHandler(onBack = onClose)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .studyPage()
            .bounces().verticalScroll(rememberScrollState())
    ) {
        TopBar(
            title = orderTitle(product, ::t),
            onBack = onClose,
            backLabel = t("btn_cancel_back"),
            subtitle = details.ifEmpty { null },
            backTag = "payment_close",
            surface = Color.Transparent, ink = MaterialTheme.colorScheme.onSurface
        )

        Column(Modifier.padding(horizontal = 16.dp, vertical = 8.dp), verticalArrangement = Arrangement.spacedBy(24.dp)) {
            PaymentCard(personal(t("order_${wordsOf(product)}"), name).replace("{department}", orderTitle(product, ::t)), t(if (family == "uat") "offer_${product.id}" else "offer_${wordsOf(product)}")) {
                Text(t("pay_total"), style = MaterialTheme.typography.bodyMedium, color = mutedText)
                Text(price, style = MaterialTheme.typography.displayLarge.tabular, color = MaterialTheme.colorScheme.onSurface, modifier = Modifier.testTag("payment_total"))
                if (included.isNotEmpty()) IncludedCourses(included, ::t)
            }

            when (check) {
                StudyViewModel.OrderCheck.Fine -> {}
                StudyViewModel.OrderCheck.Asking -> PaymentCard(t("order_asking"), t("order_asking_hint")) { ListSkeleton(rows = 2) }
                StudyViewModel.OrderCheck.NoAnswer -> PaymentCard(t("order_no_answer"), t("order_asking_hint")) {
                    PrimaryButton(t("btn_try_again"), null, "order_check_again", Modifier.fillMaxWidth(), onClick = viewModel::checkOrderAgain)
                }
                StudyViewModel.OrderCheck.Refused -> PaymentCard(t("order_refused_title"), t("order_refused")) {
                    OutlineButton(t("btn_back"), null, "order_refused_back", Modifier.fillMaxWidth(), onClick = onClose)
                }
            }
            if (check != StudyViewModel.OrderCheck.Fine) return@Column

            PaymentCard("1. " + t("pay_step_pay").replace("{amount}", price), t("pay_step_pay_hint")) {
                AccountRow(t("cbe_bank"), CBE_ACCOUNT, "copy_cbe_account_button", ::t) { viewModel.confirm("pay_copied") }
                Spacer(Modifier.height(16.dp))
                AccountRow("Telebirr", TELEBIRR_PHONE, "copy_telebirr_phone_button", ::t) { viewModel.confirm("pay_copied") }
            }

            PaymentCard("2. " + t("pay_step_receipt"), t("pay_step_receipt_hint").replace("{package}", packageName)) {
                OutlineButton(t("pay_open_bot"), Icons.AutoMirrored.Filled.Send, "telegram_contact_button", Modifier.fillMaxWidth(), leavesApp = true) {
                    runCatching { uriHandler.openUri("$PAYMENT_BOT?start=${viewModel.botLinkOf(order)}") }
                }
            }

            PaymentCard("3. " + t("pay_step_code"), t("pay_code_hint").replace("{package}", packageName)) {
                TextInput(
                    phone, { phone = it; emptyPaste = null }, t("phone_number_label"), "activation_phone_field", Modifier.padding(bottom = 16.dp), example = "09 12 34 56 78",
                    keyboard = KeyboardType.Phone, ime = ImeAction.Next, problem = if (emptyPaste == "phone") t("paste_empty") else null, problemTag = "phone_paste_empty",
                    trailing = { IconAction(Icons.Default.ContentPaste, t("btn_paste"), Modifier.padding(end = 4.dp).hopping(phone.isEmpty()).testTag("paste_phone_button"), tint = accentText) { paste("phone") { phone = pastedPhone(it) } } }
                )
                TextInput(
                    code, { code = it; emptyPaste = null }, t("redeem_code_label"), "activation_code_field", Modifier.padding(bottom = 16.dp), example = t("redeem_code_example"),
                    capitals = KeyboardCapitalization.Characters, ime = ImeAction.Done, isCode = true, problem = if (emptyPaste == "code") t("paste_empty") else error, problemTag = "payment_error",
                    trailing = { IconAction(Icons.Default.ContentPaste, t("btn_paste"), Modifier.padding(end = 4.dp).hopping(code.isEmpty() && phone.isNotEmpty()).testTag("paste_code_button"), tint = accentText) { paste("code") { code = pastedCode(it) } } }
                )

                PrimaryButton(
                    t("unlock_${wordsOf(product)}"), null, "payment_submit_button", Modifier.fillMaxWidth(), isMain = true,
                    enabled = phoneNumberOrNull(phone) != null && code.isNotBlank() && !isActivating
                ) { viewModel.activatePremiumWithRedeemCode(phone, code, product.id) }
            }

            LegalLinksFooter(currentLang = lang, screenTagPrefix = "payment")
        }
    }
}

/** The courses in the package, folded away until the student asks for them. */
@Composable
private fun IncludedCourses(courses: List<String>, t: (String) -> String) {
    var isOpen by rememberSaveable { mutableStateOf(false) }
    Column(Modifier.padding(top = 8.dp)) {
        Row(
            Modifier.fillMaxWidth().waterButton { isOpen = !isOpen }.heightIn(min = 48.dp).testTag("payment_included").padding(horizontal = 16.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                t(if (courses.size == 1) "pay_included_one" else "pay_included").replace("{n}", "${courses.size}"), style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.SemiBold),
                color = accentText, modifier = Modifier.weight(1f)
            )
            SwapIcon(if (isOpen) Icons.Default.ExpandLess else Icons.Default.ExpandMore, t(if (isOpen) "fold_open" else "fold_closed"), accentText)
        }
        Reveal(isOpen) {
            Column(Modifier.padding(start = 16.dp, end = 16.dp, top = 12.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                courses.forEach { course ->
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                        CourseIcon(course, size = 36.dp)
                        Text(course.withoutCourseCode, style = MaterialTheme.typography.bodyLarge, color = MaterialTheme.colorScheme.onSurface)
                    }
                }
            }
        }
    }
}

@Composable
private fun PaymentCard(title: String, hint: String? = null, content: @Composable ColumnScope.() -> Unit) {
    CompositionLocalProvider(LocalOnSurface provides true) {
        Column(Modifier.fillMaxWidth().glass(CardShape).padding(16.dp)) {
            Text(title, style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold), color = MaterialTheme.colorScheme.onSurface)
            if (hint != null) {
                Text(hint, style = MaterialTheme.typography.bodyMedium, color = mutedText, modifier = Modifier.padding(top = 4.dp))
            }
            Column(Modifier.padding(top = 16.dp), content = content)
        }
    }
}

@Composable
private fun AccountRow(bank: String, number: String, tag: String, t: (String) -> String, onCopied: () -> Unit) {
    val clipboard = LocalClipboardManager.current
    var copied by remember { mutableStateOf(false) }
    LaunchedEffect(copied) {
        if (copied) {
            kotlinx.coroutines.delay(2000)
            copied = false
        }
    }
    Row(verticalAlignment = Alignment.CenterVertically) {
        Column(Modifier.weight(1f)) {
            Text(bank, style = MaterialTheme.typography.bodyMedium, color = mutedText)
            Text(number, style = MaterialTheme.typography.titleMedium.copy(fontFamily = CodeFontFamily, fontWeight = FontWeight.Bold), color = MaterialTheme.colorScheme.onSurface)
            Text(ACCOUNT_NAME, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurface)
        }
        IconAction(if (copied) Icons.Default.Check else Icons.Default.ContentCopy, t(if (copied) "pay_copied" else "pay_copy"), modifier = Modifier.testTag(tag), tint = accentText) { clipboard.setText(AnnotatedString(number)); copied = true; onCopied() }
    }
}
