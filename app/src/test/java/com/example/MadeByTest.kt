package com.example

import androidx.compose.foundation.layout.Column
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.platform.UriHandler
import androidx.compose.ui.test.assertCountEquals
import androidx.compose.ui.test.hasAnyAncestor
import androidx.compose.ui.test.hasClickAction
import androidx.compose.ui.test.hasTestTag
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.performClick
import com.example.ui.components.LegalButtons
import com.example.ui.components.MadeBy
import com.example.ui.theme.MyApplicationTheme
import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36], qualifiers = "w360dp-h740dp-xhdpi")
class MadeByTest {
  @get:Rule val rule = createComposeRule()

  @Test
  fun eachButtonOpensItsPage() {
    val opened = mutableListOf<String>()
    val handler = object : UriHandler { override fun openUri(uri: String) { opened += uri } }
    rule.setContent {
      CompositionLocalProvider(LocalUriHandler provides handler) {
        MyApplicationTheme { Column { LegalButtons("en", "onboarding"); MadeBy("en") } }
      }
    }
    listOf("onboarding_privacy_policy_link", "onboarding_terms_link", "onboarding_eula_link")
      .forEach { rule.onNodeWithTag(it).performClick() }
    val links = rule.onAllNodes(hasClickAction() and hasAnyAncestor(hasTestTag("made_by")), useUnmergedTree = true)
    links.assertCountEquals(2)
    for (n in 0..1) links[n].performClick()
    assertEquals(
      listOf(
        "https://tinatapprivacy.netlify.app", "https://tinatappterms.vercel.app", "https://tinatappeula.vercel.app",
        "https://www.instagram.com/bayablelabs?gwpx=MWpxdDhhaTRibXF5OQ==",
        "https://ananyabayable.tech"
      ),
      opened
    )
  }
}
