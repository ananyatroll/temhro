package com.example

import android.app.Application
import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Matrix
import android.graphics.Paint
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertIsEnabled
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onAllNodesWithTag
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performTextReplacement
import androidx.compose.ui.test.performTouchInput
import androidx.test.core.app.ApplicationProvider
import com.example.ui.TranslationManager
import com.example.ui.screens.PageSource
import com.example.ui.screens.ReaderTour
import com.example.ui.screens.ScanScreen
import com.example.ui.theme.MyApplicationTheme
import com.example.ui.tools.scan.*
import java.io.ByteArrayOutputStream
import java.io.File
import kotlin.math.hypot
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertArrayEquals
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.Shadows.shadowOf
import org.robolectric.annotation.Config
import org.robolectric.annotation.GraphicsMode

@RunWith(RobolectricTestRunner::class)
@GraphicsMode(GraphicsMode.Mode.NATIVE)
@Config(sdk = [36], qualifiers = "w360dp-h740dp-xhdpi")
class ScannerTest {
  @get:Rule val rule = createComposeRule()

  private val app get() = ApplicationProvider.getApplicationContext<Application>()

  @Before
  fun ready() {
    listOf("Start", "Camera", "Corners", "Pages", "Saved").forEach { ReaderTour.see(app, "scan_$it") }
    shadowOf(app).grantPermissions(android.Manifest.permission.CAMERA)
  }

  /** A sheet with lines of words, lying askew on a brown table in uneven light. */
  private fun photoOf(corners: Corners, isCard: Boolean = false): Bitmap {
    val photo = Bitmap.createBitmap(900, 1200, Bitmap.Config.ARGB_8888)
    val canvas = Canvas(photo).apply { drawColor(Color.rgb(110, 80, 55)) }
    val width = if (isCard) 856f else 840f
    val height = if (isCard) 540f else 1188f
    val to = FloatArray(8) { if (it % 2 == 0) corners.spots[it / 2].x * 900 else corners.spots[it / 2].y * 1200 }
    canvas.concat(Matrix().apply { setPolyToPoly(floatArrayOf(0f, 0f, width, 0f, width, height, 0f, height), 0, to, 0, 4) })
    val paint = Paint(Paint.ANTI_ALIAS_FLAG)
    canvas.drawRect(0f, 0f, width, height, paint.apply { color = Color.rgb(205, 200, 190) })
    paint.color = Color.rgb(45, 45, 50)
    if (isCard) canvas.drawRect(40f, 130f, 280f, 430f, paint)
    val lines = if (isCard) 6 else 30
    for (i in 0 until lines) canvas.drawRect(if (isCard) 330f else 80f, 130f + i * 33, 420f + (i * 97 % 340), 142f + i * 33, paint)
    return photo
  }

  private fun fileOf(photo: Bitmap, name: String = "photo.jpg") = File(app.cacheDir, name).apply { outputStream().use { photo.compress(Bitmap.CompressFormat.JPEG, 92, it) } }

  private fun assertNear(expected: Corners, found: Corners?) {
    assertNotNull("nothing was found", found)
    expected.spots.zip(found!!.spots).forEach { (a, b) -> assertTrue("$a is not $b", hypot(a.x - b.x, a.y - b.y) < 0.02f) }
  }

  private val sheet = Corners(listOf(Spot(0.16f, 0.12f), Spot(0.85f, 0.17f), Spot(0.80f, 0.88f), Spot(0.10f, 0.83f)))
  private val card = Corners(listOf(Spot(0.15f, 0.32f), Spot(0.86f, 0.35f), Spot(0.84f, 0.69f), Spot(0.12f, 0.65f)))

  @Test
  fun thePaperIsFoundAndAnEmptyTableIsNot() {
    assertNear(sheet, findPaper(photoOf(sheet), isCard = false))
    assertNear(card, findPaper(photoOf(card, isCard = true), isCard = true))
    val table = Bitmap.createBitmap(900, 1200, Bitmap.Config.ARGB_8888).apply { eraseColor(Color.rgb(110, 80, 55)) }
    assertNull(findPaper(table, isCard = false))
  }

  @Test
  fun aStraightenedSheetHasTheShapeOfPaperAndItsWordsInPlace() {
    val straight = straighten(photoOf(sheet), sheet, isCard = false)
    assertEquals(297f / 210f, straight.height / straight.width.toFloat(), 0.01f)
    dress(straight, Look.Clean)
    assertTrue("the paper is not white", Color.green(straight.getPixel(straight.width / 40, straight.height / 40)) > 245)
    assertTrue("the words are gone", Color.green(straight.getPixel(straight.width * 100 / 840, straight.height * 136 / 1188)) < 110)
    val id = straighten(photoOf(card, isCard = true), card, isCard = true)
    assertEquals(CARD_WIDTH / CARD_HEIGHT, id.width / id.height.toFloat(), 0.01f)
  }

  @Test
  fun cornersCannotBeFoldedOver() {
    assertTrue(sheet.isUsable)
    assertFalse(sheet.with(0, Spot(0.95f, 0.95f)).isUsable)
    assertFalse(sheet.with(1, sheet.spots[0]).isUsable)
    assertEquals(sheet, ordered(listOf(sheet.spots[2], sheet.spots[0], sheet.spots[3], sheet.spots[1])))
  }

  @Test
  fun thePicturesInThePdfAreTheOnesThatWentIn() {
    val pictures = listOf(sheet, card).map { corners -> ByteArrayOutputStream().also { photoOf(corners).compress(Bitmap.CompressFormat.JPEG, 80, it) }.toByteArray() }
    val sheets = ByteArrayOutputStream().also { writePdf(pictures.map { sheetPage(it, 900, 1200) }, it) }.toByteArray()
    val back = picturesIn(sheets)
    assertEquals(2, back.size)
    pictures.zip(back).forEach { (a, b) -> assertArrayEquals(a, b) }
    assertEquals(2, pageCountOf(sheets))
    val id = ByteArrayOutputStream().also { writePdf(listOf(cardPage(pictures.map { Triple(it, 856, 540) })), it) }.toByteArray()
    assertEquals(1, pageCountOf(id))
    assertEquals(2, picturesIn(id).size)
    // Every place in the table at the end leads to the start of its object
    val text = String(id, Charsets.ISO_8859_1)
    val table = text.substringAfterLast("startxref\n").substringBefore("\n").toInt()
    Regex("(\\d{10}) 00000 n").findAll(text.substring(table)).forEachIndexed { i, it -> assertTrue(text.startsWith("${i + 1} 0 obj", it.groupValues[1].toInt())) }
  }

  @Test
  fun aNameIsSafeAndNeverOverwritesAnotherScan() {
    assertEquals("a b c", Scans.cleanName(" ../a/b:c. "))
    val first = Scans.add(app, "Notes") { it.write(1) }!!
    val second = Scans.add(app, "Notes") { it.write(2) }!!
    assertEquals(listOf("Notes.pdf", "Notes (2).pdf"), listOf(first.name, second.name))
    assertEquals(1, first.readBytes().single().toInt())
    assertEquals("Notes (2).pdf", Scans.rename(app, second, "Notes").name)
    assertEquals(Scans.folder(app), Scans.add(app, "../../x") { it.write(3) }!!.parentFile)
    assertNull(Scans.add(app, "Broken") { throw java.io.IOException("full") })
    assertFalse(File(Scans.folder(app), "Broken.pdf").exists() || File(Scans.folder(app), "unfinished.part").exists())
  }

  private class Paper(override val pageCount: Int) : PageSource {
    override fun widthOf(page: Int) = 595
    override fun heightOf(page: Int) = 842
    override fun draw(page: Int, onto: Bitmap, matrix: Matrix) = onto.eraseColor(Color.WHITE)
    override fun close() {}
  }

  private fun show(photo: Bitmap, work: ScanWork = ScanWork(app)): ScanWork {
    val file = fileOf(photo)
    rule.setContent {
      MyApplicationTheme(darkTheme = false) {
        ScanScreen("en", false, work, viewfinder = { finder, _ -> LaunchedEffect(finder) { finder.take = { file.copyTo(it, overwrite = true); true } } }, openBook = { Paper(pageCountOf(it.readBytes())) }) {}
      }
    }
    return work
  }

  private fun waitFor(tag: String) = rule.waitUntil(20_000) { rule.onAllNodesWithTag(tag).fetchSemanticsNodes().isNotEmpty() }
  private fun tap(tag: String) { waitFor(tag); rule.waitForIdle(); rule.onNodeWithTag(tag).performClick() }

  @Test
  fun twoPagesBecomeOnePdf() {
    val work = show(photoOf(sheet))
    tap("scan_sheet")
    tap("scan_shutter")
    waitFor("scan_corner_0")
    tap("scan_use")
    waitFor("scan_page")
    assertNear(sheet, work.pages.single().corners)
    assertEquals(Look.Clean, work.pages.single().look)
    tap("scan_look_ink")
    tap("scan_turn")
    rule.waitForIdle()
    assertEquals(Look.Ink to 1, work.pages.single().let { it.look to it.quarters })

    tap("scan_add")
    tap("scan_shutter")
    waitFor("scan_corner_2")
    rule.waitForIdle()
    rule.onNodeWithTag("scan_corner_2").performTouchInput { down(center); moveBy(Offset(-60f, -60f)); moveBy(Offset(-40f, -40f)); up() }
    tap("scan_use")
    rule.waitUntil(20_000) { work.pages.size == 2 }
    assertTrue("the corner did not follow the finger", work.pages[1].corners.spots[2].x < sheet.spots[2].x - 0.05f)

    tap("scan_save")
    waitFor("scan_name")
    rule.onNodeWithTag("scan_name").performTextReplacement("Biology notes")
    tap("dialog_save")
    rule.waitUntil(30_000) { Scans.all(app).isNotEmpty() }
    waitFor("scan_share")
    val pdf = Scans.all(app).single()
    assertEquals("Biology notes.pdf", pdf.name)
    assertEquals(2, pageCountOf(pdf.readBytes()))
    assertTrue("photos stay behind", File(app.cacheDir, "scan").listFiles().orEmpty().isEmpty())

    tap("scan_share")
    val sent = shadowOf(app).nextStartedActivity ?: error("nothing was sent")
    @Suppress("DEPRECATION") val inner = sent.getParcelableExtra<android.content.Intent>(android.content.Intent.EXTRA_INTENT)!!
    assertEquals("content", inner.clipData!!.getItemAt(0).uri.scheme)
    assertTrue(inner.clipData!!.getItemAt(0).uri.path!!.startsWith("/scans/"))
    tap("scan_more")
    tap("scan_delete")
    tap("danger_confirm")
    waitFor("scan_sheet")
    assertTrue(Scans.all(app).isEmpty())
  }

  @Test
  fun anIdCardHasAFrontAndABackOnOnePage() {
    val work = show(photoOf(card, isCard = true))
    tap("scan_card")
    tap("scan_shutter")
    tap("scan_use")
    waitFor("scan_one_side") // the camera waits for the back
    tap("scan_shutter")
    waitFor("scan_corner_0")
    tap("scan_use")
    waitFor("scan_page")
    assertTrue(work.isCard && work.pages.size == 2 && work.pages.all { it.look == Look.Photo })
    assertTrue(rule.onAllNodesWithTag("scan_add").fetchSemanticsNodes().isEmpty())
    tap("scan_save")
    tap("dialog_save")
    rule.waitUntil(30_000) { Scans.all(app).isNotEmpty() }
    val pdf = Scans.all(app).single().readBytes()
    assertEquals(1 to 2, pageCountOf(pdf) to picturesIn(pdf).size)
  }

  @Test
  fun unsavedPagesAreNotLostByAccident() {
    val work = show(photoOf(sheet))
    tap("scan_sheet")
    tap("scan_shutter")
    tap("scan_use")
    waitFor("scan_page")
    tap("study_page_back")
    tap("danger_cancel")
    assertEquals(1, work.pages.size)
    tap("study_page_back")
    tap("danger_confirm")
    waitFor("scan_sheet")
    assertTrue(work.pages.isEmpty() && File(app.cacheDir, "scan").listFiles().orEmpty().isEmpty())
  }

  @Test
  fun withoutTheCameraAPhotoCanStillBeChosen() {
    shadowOf(app).denyPermissions(android.Manifest.permission.CAMERA)
    show(photoOf(sheet))
    tap("scan_sheet")
    waitFor("scan_allow")
    rule.onNodeWithTag("scan_gallery").assertIsDisplayed()
  }

  @Test
  fun aCameraThatNeverAnswersDoesNotHoldTheScannerUp() {
    var opened = 0
    rule.setContent {
      MyApplicationTheme { ScanScreen("en", false, ScanWork(app), viewfinder = { finder, _ -> LaunchedEffect(finder) { opened++; finder.take = { kotlinx.coroutines.awaitCancellation() } } }) {} }
    }
    tap("scan_sheet")
    tap("scan_shutter")
    rule.mainClock.advanceTimeBy(16_000)
    waitFor("scan_problem")
    rule.onNodeWithTag("scan_shutter").assertIsEnabled()
    assertEquals("the camera was not opened anew", 2, opened)
  }

  @Test
  fun aFileThatIsNoPictureIsRefused() = runBlocking {
    val work = ScanWork(app)
    assertNull(work.pageOf(File(app.cacheDir, "words.jpg").apply { writeText("not a picture") }))
  }

  @Test
  fun everyWordIsTranslated() {
    val source = File("src/main/java/com/example/ui/screens/ScanScreen.kt").readText()
    val keys = Regex("\"((?:scan|doc|btn|book|tool)_[a-z_]+)\"").findAll(source).map { it.groupValues[1] }.toSet() + Look.entries.map { "scan_look_${it.name.lowercase()}" }
    val english = keys.filter { TranslationManager.get(it, "en") != it }
    assertTrue(english.size > 40)
    for (lang in listOf("am", "om", "ti", "so")) for (key in english) assertFalse("$key $lang", TranslationManager.get(key, lang) == key)
    for (stop in listOf("scan_sheet", "scan_card", "scan_shutter", "scan_gallery", "scan_corners", "scan_looks", "scan_add", "scan_save", "scan_share")) for (lang in listOf("en", "am", "om", "ti", "so"))
      for (key in listOf("tour_$stop", "tour_${stop}_text")) assertFalse("$key $lang", TranslationManager.get(key, lang) == key)
  }

  @Test
  fun nothingLiesUnderTheClock() {
    lateinit var root: android.view.View
    rule.setContent {
      root = androidx.compose.ui.platform.LocalView.current
      MyApplicationTheme { ScanScreen("en", false, ScanWork(app)) {} }
    }
    val insets = androidx.core.view.WindowInsetsCompat.Builder()
      .setInsets(androidx.core.view.WindowInsetsCompat.Type.statusBars(), androidx.core.graphics.Insets.of(0, 90, 0, 0)).build()
    rule.runOnIdle { androidx.core.view.ViewCompat.dispatchApplyWindowInsets(root.rootView, insets) }
    rule.waitForIdle()
    val top = rule.onNodeWithTag("study_page_back").fetchSemanticsNode().boundsInRoot.top
    assertTrue("the way back starts at $top", top >= 90f)
  }
}
