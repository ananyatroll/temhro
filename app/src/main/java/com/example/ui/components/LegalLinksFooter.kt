package com.example.ui.components

import androidx.compose.foundation.layout.Column
import androidx.compose.material.icons.filled.ArrowOutward
import androidx.compose.ui.text.LinkAnnotation
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextLinkStyles
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.LineHeightStyle
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.withLink
import androidx.compose.ui.unit.sp
import androidx.compose.ui.text.style.TextAlign
import com.example.ui.theme.accentText
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Description
import androidx.compose.material.icons.outlined.Gavel
import androidx.compose.material.icons.outlined.Shield
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import com.example.ui.TranslationManager
import com.example.ui.theme.LabelShape
import com.example.ui.theme.mutedText

/** [nameKey] is the full name, for screen readers. */
private class LegalPage(val nameKey: String, val shortKey: String, val icon: ImageVector, val tag: String, val url: String)

private val legalPages = listOf(
    LegalPage("privacy_policy", "privacy_short", Icons.Outlined.Shield, "privacy_policy_link", "https://tinatapprivacy.netlify.app"),
    LegalPage("terms_of_service", "terms_short", Icons.Outlined.Gavel, "terms_link", "https://tinatappterms.vercel.app"),
    LegalPage("eula", "eula_short", Icons.Outlined.Description, "eula_link", "https://tinatappeula.vercel.app")
)

/** The three documents on one small line. Each stays 48 dp high to touch. */
@OptIn(ExperimentalLayoutApi::class)
@Composable
fun LegalLinksFooter(currentLang: String, modifier: Modifier = Modifier, screenTagPrefix: String = "general") {
    val uriHandler = LocalUriHandler.current
    FlowRow(modifier.fillMaxWidth(), horizontalArrangement = Arrangement.Center) {
        legalPages.forEach { page ->
            val name = TranslationManager.get(page.nameKey, currentLang)
            Row(
                Modifier
                    .focusRing(LabelShape).clip(LabelShape)
                    .clickable(role = Role.Button) { runCatching { uriHandler.openUri(page.url) } }
                    .heightIn(min = 48.dp).padding(horizontal = 8.dp)
                    .testTag("${screenTagPrefix}_${page.tag}").semantics { contentDescription = name },
                verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Icon(page.icon, contentDescription = null, tint = mutedText, modifier = Modifier.size(16.dp))
                Text(TranslationManager.get(page.shortKey, currentLang), style = MaterialTheme.typography.bodySmall, color = mutedText, modifier = Modifier.clearAndSetSemantics { })
            }
        }
    }
}

/** The same documents where the student has to agree to them: with the full name, as buttons nobody can miss. */
@Composable
fun LegalButtons(currentLang: String, screenTagPrefix: String) {
    val uriHandler = LocalUriHandler.current
    Column(Modifier.fillMaxWidth()) {
        legalPages.forEach { page ->
            ListRow(
                TranslationManager.get(page.nameKey, currentLang), null, "${screenTagPrefix}_${page.tag}", { runCatching { uriHandler.openUri(page.url) } }, side = 0.dp,
                start = { RowIcon(page.icon) }, end = { Icon(Icons.Default.ArrowOutward, contentDescription = null, tint = mutedText, modifier = Modifier.size(20.dp)) }
            )
        }
    }
}

private const val LABS_PAGE = "https://www.instagram.com/bayablelabs?gwpx=MWpxdDhhaTRibXF5OQ=="
private const val DEVELOPER_PAGE = "https://ananyabayable.tech"

/** Who made the app, on one small line. Each name opens its page. */
@Composable
fun MadeBy(currentLang: String, modifier: Modifier = Modifier) {
    val uriHandler = LocalUriHandler.current
    val linkLook = TextLinkStyles(SpanStyle(color = accentText, fontWeight = FontWeight.SemiBold, textDecoration = TextDecoration.Underline))
    val links = mapOf("{labs}" to ("@bayablelabs" to LABS_PAGE), "{name}" to ("Ananya Bayable" to DEVELOPER_PAGE))
    val words = TranslationManager.get("made_by", currentLang)
    val text = remember(words, linkLook) { buildAnnotatedString {
        var at = 0
        Regex("\\{\\w+\\}").findAll(words).forEach { place ->
            append(words.substring(at, place.range.first))
            val (shown, url) = links.getValue(place.value)
            withLink(LinkAnnotation.Clickable(url, linkLook) { runCatching { uriHandler.openUri(url) } }) { append(shown) }
            at = place.range.last + 1
        }
        append(words.substring(at))
    } }
    // Always one line: a long translation or a narrow page makes it a little smaller
    var size by remember(words) { mutableStateOf(12.sp) }
    // A high line, so that a finger meets the names easily
    val look = MaterialTheme.typography.bodySmall.copy(fontSize = size, lineHeight = 40.sp, lineHeightStyle = LineHeightStyle(LineHeightStyle.Alignment.Center, LineHeightStyle.Trim.None))
    Text(
        text, modifier.fillMaxWidth().testTag("made_by"), color = mutedText, style = look, textAlign = TextAlign.Center, maxLines = 1, softWrap = false,
        onTextLayout = { if (it.hasVisualOverflow && size > 7.sp) size *= 0.96f }
    )
}
