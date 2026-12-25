package com.example.ui.components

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
fun LegalLinksFooter(currentLang: String, modifier: Modifier = Modifier, screenTagPrefix: String = "general", arrangement: Arrangement.Horizontal = Arrangement.Center) {
    val uriHandler = LocalUriHandler.current
    FlowRow(modifier.fillMaxWidth(), horizontalArrangement = arrangement) {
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
