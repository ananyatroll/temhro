package com.example.ui.screens

import com.example.ui.components.TextInput
import com.example.ui.components.Reveal
import com.example.ui.theme.CodeFontFamily
import com.example.ui.theme.tabular
import com.example.ui.theme.dangerText
import androidx.compose.ui.text.input.KeyboardCapitalization
import com.example.ui.components.IconAction
import com.example.ui.components.TopBar
import com.example.ui.components.PrimaryButton
import com.example.ui.components.GlassButton
import com.example.ui.components.SwapIcon
import com.example.ui.components.CourseIcon
import com.example.ui.components.withoutCourseCode
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.ui.draw.clip
import androidx.compose.ui.semantics.Role
import com.example.data.phoneNumberOrNull
import com.example.ui.theme.CardShape
import com.example.ui.theme.ControlShape
import androidx.activity.compose.BackHandler
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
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
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import com.example.data.ProductCatalog
import com.example.ui.components.glassBorder
import com.example.ui.components.glassColor
import com.example.ui.components.glassPage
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
    val included by remember(product.id) { viewModel.subjectsWithLessons(product) }.collectAsState(emptyList())
    fun t(key: String) = TranslationManager.get(key, lang)

    val uriHandler = LocalUriHandler.current
    val family = ProductCatalog.familyOf(product.id)
    val packageName = listOf(orderTitle(product, ::t), orderDetails(product, ::t)).filter { it.isNotEmpty() }.joinToString(", ")
    val price = "${order.amount} ${order.currency}"
    var phone by rememberSaveable { mutableStateOf("") }
    var code by rememberSaveable { mutableStateOf("") }

    BackHandler(onBack = onClose)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .glassPage()
            .verticalScroll(rememberScrollState())
    ) {
        TopBar(
            title = orderTitle(product, ::t),
            packageId = product.id,
            onBack = onClose,
            backLabel = t("btn_cancel_back"),
            subtitle = orderDetails(product, ::t).ifEmpty { null },
            backTag = "payment_close"
        )

        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
            PaymentCard(personal(t("order_$family"), name).replace("{department}", orderTitle(product, ::t)), t(if (family == "uat") "offer_${product.id}" else "offer_$family")) {
                Row(verticalAlignment = Alignment.Bottom) {
                    Column(Modifier.weight(1f)) {
                        Text(t("pay_total"), style = MaterialTheme.typography.bodyMedium, color = mutedText)
                        Text(price, style = MaterialTheme.typography.displayLarge.tabular, color = MaterialTheme.colorScheme.onSurface, modifier = Modifier.testTag("payment_total"))
                    }
                    Column {
                        Text(t("pay_order_number"), style = MaterialTheme.typography.bodyMedium, color = mutedText)
                        Text(order.reference, style = MaterialTheme.typography.titleMedium.copy(fontFamily = CodeFontFamily), color = MaterialTheme.colorScheme.onSurface)
                    }
                }
                if (included.isNotEmpty()) IncludedCourses(included, ::t)
            }

            PaymentCard("1. " + t("pay_step_pay").replace("{amount}", price), t("pay_step_pay_hint")) {
                AccountRow(t("cbe_bank"), CBE_ACCOUNT, "copy_cbe_account_button", ::t)
                Spacer(Modifier.height(16.dp))
                AccountRow("Telebirr", TELEBIRR_PHONE, "copy_telebirr_phone_button", ::t)
            }

            PaymentCard("2. " + t("pay_step_receipt"), t("pay_step_receipt_hint").replace("{order}", order.reference).replace("{package}", packageName)) {
                GlassButton(t("pay_open_bot"), Icons.AutoMirrored.Filled.Send, "telegram_contact_button", Modifier.fillMaxWidth()) {
                    viewModel.sendOrderAgainIfNeeded()
                    runCatching { uriHandler.openUri("$PAYMENT_BOT?start=${order.reference}") }
                }
            }

            PaymentCard("3. " + t("pay_step_code"), t("pay_code_hint").replace("{package}", packageName)) {
                TextInput(phone, { phone = it }, t("phone_number_label"), "activation_phone_field", Modifier.padding(bottom = 16.dp), example = "09 12 34 56 78", keyboard = KeyboardType.Phone, ime = ImeAction.Next)
                TextInput(
                    code, { code = it }, t("redeem_code_label"), "activation_code_field", Modifier.padding(bottom = 16.dp), example = t("redeem_code_example"),
                    capitals = KeyboardCapitalization.Characters, ime = ImeAction.Done, isCode = true
                )

                error?.let { message ->
                    // A small shake, so the student looks at what went wrong
                    val shake = remember { Animatable(0f) }
                    LaunchedEffect(message) {
                        for (x in listOf(-8f, 8f, -5f, 5f, 0f)) shake.animateTo(x, tween(60))
                    }
                    Text(
                        message,
                        color = dangerText,
                        style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold),
                        modifier = Modifier.padding(bottom = 12.dp).offset { IntOffset(shake.value.dp.roundToPx(), 0) }
                    )
                }

                PrimaryButton(
                    t("unlock_$family"), null, "payment_submit_button", Modifier.fillMaxWidth(), isMain = true,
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
            Modifier.fillMaxWidth().clip(ControlShape).clickable(role = Role.Button) { isOpen = !isOpen }.heightIn(min = 48.dp).testTag("payment_included"),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                t("pay_included").replace("{n}", "${courses.size}"), style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.SemiBold),
                color = accentText, modifier = Modifier.weight(1f)
            )
            SwapIcon(if (isOpen) Icons.Default.ExpandLess else Icons.Default.ExpandMore, t(if (isOpen) "fold_open" else "fold_closed"), accentText)
        }
        Reveal(isOpen) {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                courses.forEach { course ->
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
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
    Surface(shape = CardShape, color = glassColor, border = glassBorder, modifier = Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp)) {
            Text(title, style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Black), color = MaterialTheme.colorScheme.onSurface)
            if (hint != null) {
                Text(hint, style = MaterialTheme.typography.bodyMedium, color = mutedText, modifier = Modifier.padding(top = 4.dp))
            }
            Column(Modifier.padding(top = 12.dp), content = content)
        }
    }
}

@Composable
private fun AccountRow(bank: String, number: String, tag: String, t: (String) -> String) {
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
        IconAction(if (copied) Icons.Default.Check else Icons.Default.ContentCopy, t(if (copied) "pay_copied" else "pay_copy"), modifier = Modifier.testTag(tag), tint = accentText) { clipboard.setText(AnnotatedString(number)); copied = true }
    }
}
