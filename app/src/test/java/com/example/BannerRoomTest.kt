package com.example

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.runtime.mutableStateOf
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.test.assertHeightIsAtLeast
import androidx.compose.ui.test.assertHeightIsEqualTo
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.unit.dp
import com.example.ads.BannerStrip
import com.example.ui.theme.MyApplicationTheme
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner

@org.robolectric.annotation.Config(sdk = [36])
@RunWith(RobolectricTestRunner::class)
class BannerRoomTest {
  @get:Rule val rule = createComposeRule()

  @Test
  fun theAdHasItsFullSizeWhileItLoadsAndTheAppKeepsTheRoom() {
    val isShown = mutableStateOf(false)
    var adHeight = 0
    rule.setContent {
      MyApplicationTheme {
        Box(Modifier.testTag("strip")) {
          BannerStrip(isShown.value, 60) { Box(Modifier.fillMaxWidth().fillMaxHeight().onSizeChanged { adHeight = it.height }) }
        }
      }
    }
    rule.onNodeWithTag("strip").assertHeightIsEqualTo(0.dp)
    assertTrue("the ad is $adHeight high", adHeight > 0)
    isShown.value = true
    rule.waitForIdle()
    rule.onNodeWithTag("strip").assertHeightIsAtLeast(60.dp)
  }
}
