package com.example

import com.example.ads.InterstitialRules
import com.example.ads.bannerId
import com.example.ads.fullScreenId
import com.example.ads.needsNoForm
import com.example.ads.retryDelay
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class AdRulesTest {
  private val minute = 60_000L

  @Test
  fun aFullScreenAdWaitsAMinuteAndThenThreeMinutesBetweenTwo() {
    val rules = InterstitialRules(startedAt = 100 * minute)
    assertFalse(rules.mayShow(100 * minute + 59_000))
    assertTrue(rules.mayShow(101 * minute))
    rules.shown(102 * minute)
    assertFalse(rules.mayShow(105 * minute - 1))
    assertTrue(rules.mayShow(105 * minute))
  }

  @Test
  fun aFailedAdIsAskedForAgainButLessAndLessOften() {
    assertEquals(listOf(15L, 30L, 60L, 120L, 240L, 240L), (1..6).map { retryDelay(it) / 1000 })
    assertEquals(240_000L, retryDelay(1000))
  }

  @Test
  fun withoutAnAnswerAboutConsentAdsStartOnlyWhereNoFormIsNeeded() {
    assertTrue(needsNoForm("ET", "Africa/Addis_Ababa"))
    assertTrue(needsNoForm("", "Africa/Addis_Ababa"))
    assertFalse(needsNoForm("de", "Africa/Addis_Ababa"))
    assertFalse(needsNoForm("GB", "Europe/London"))
    assertFalse(needsNoForm("", "Europe/Berlin"))
  }

  @Test
  fun studentsNeverGetTheIdsOfTheTest() {
    assertTrue(bannerId(false).startsWith("ca-app-pub-3415839336282886/"))
    assertTrue(fullScreenId(false).startsWith("ca-app-pub-3415839336282886/"))
    assertFalse(bannerId(true) == bannerId(false) || fullScreenId(true) == fullScreenId(false))
  }
}
