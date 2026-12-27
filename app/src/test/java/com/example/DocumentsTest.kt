package com.example

import android.content.Intent
import android.net.Uri
import androidx.compose.ui.test.assertTextContains
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performTextReplacement
import com.example.ui.screens.PageSource
import androidx.test.core.app.ApplicationProvider
import com.example.ui.screens.DocumentScreen
import com.example.ui.theme.MyApplicationTheme
import com.example.ui.tools.docs.Block
import com.example.ui.tools.docs.DocKind
import com.example.ui.tools.docs.kindOf
import com.example.ui.tools.docs.readDocument
import java.io.File
import java.util.zip.ZipEntry
import java.util.zip.ZipOutputStream
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.Shadows.shadowOf
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36], qualifiers = "w360dp-h740dp-xhdpi")
class DocumentsTest {
  @get:Rule val rule = createComposeRule()

  private val context get() = ApplicationProvider.getApplicationContext<android.app.Application>()

  @org.junit.Before
  fun theTourWasSeen() = listOf("pages", "words").forEach { com.example.ui.screens.ReaderTour.see(context, it) }

  private fun browserIn(view: android.view.View): android.webkit.WebView? =
    view as? android.webkit.WebView ?: (view as? android.view.ViewGroup)?.let { group -> (0 until group.childCount).firstNotNullOfOrNull { browserIn(group.getChildAt(it)) } }

  private fun file(name: String, text: String) = File(context.cacheDir, name).apply { writeText(text) }

  private fun zip(name: String, vararg parts: Pair<String, String>) = File(context.cacheDir, name).apply {
    ZipOutputStream(outputStream()).use { out -> for ((path, text) in parts) { out.putNextEntry(ZipEntry(path)); out.write(text.toByteArray()); out.closeEntry() } }
  }

  private fun links(vararg targets: Pair<String, String>) =
    "<Relationships>" + targets.joinToString("") { "<Relationship Id=\"${it.first}\" Target=\"${it.second}\"/>" } + "</Relationships>"

  private fun words(block: Block) = (block as Block.Paragraph).runs.joinToString("") { it.text }

  @Test
  fun aWordFileKeepsItsHeadingsListsAndTables() {
    val body = """<w:document xmlns:w="w"><w:body>
      <w:p><w:pPr><w:pStyle w:val="Heading1"/></w:pPr><w:r><w:t>Cells</w:t></w:r></w:p>
      <w:p><w:pPr><w:pStyle w:val="ListBullet"/></w:pPr><w:r><w:rPr><w:b/></w:rPr><w:t>Nucleus</w:t></w:r><w:r><w:t xml:space="preserve"> holds DNA</w:t></w:r></w:p>
      <w:tbl><w:tr><w:tc><w:p><w:r><w:t>Part</w:t></w:r></w:p></w:tc><w:tc><w:p><w:r><w:t>Job</w:t></w:r></w:p></w:tc></w:tr></w:tbl>
    </w:body></w:document>"""
    val word = zip("a.docx", "word/document.xml" to body)
    assertEquals(DocKind.Word, kindOf(word, "a.docx"))
    val blocks = readDocument(word, DocKind.Word).blocks
    assertEquals(1, (blocks[0] as Block.Paragraph).level)
    assertEquals("Cells", words(blocks[0]))
    assertTrue((blocks[1] as Block.Paragraph).isListed)
    assertTrue((blocks[1] as Block.Paragraph).runs[0].bold)
    assertEquals("Nucleus holds DNA", words(blocks[1]))
    assertEquals(listOf(listOf("Part", "Job")), (blocks[2] as Block.Grid).rows)
  }

  @Test
  fun slidesComeInTheOrderOfTheShow() {
    fun slide(text: String) = """<p:sld xmlns:p="p" xmlns:a="a"><p:sp><p:nvPr><p:ph type="title"/></p:nvPr><p:txBody><a:p><a:r><a:t>$text</a:t></a:r></a:p></p:txBody></p:sp></p:sld>"""
    val show = zip(
      "a.pptx",
      "ppt/presentation.xml" to """<p:presentation xmlns:p="p" xmlns:r="r"><p:sldIdLst><p:sldId id="1" r:id="r2"/><p:sldId id="2" r:id="r1"/></p:sldIdLst></p:presentation>""",
      "ppt/_rels/presentation.xml.rels" to links("r1" to "slides/slide1.xml", "r2" to "slides/slide2.xml"),
      "ppt/slides/slide1.xml" to slide("Second"), "ppt/slides/slide2.xml" to slide("First")
    )
    assertEquals(DocKind.Slides, kindOf(show, "a.pptx"))
    val blocks = readDocument(show, DocKind.Slides).blocks
    assertEquals(listOf("First", "Second"), blocks.filterIsInstance<Block.Paragraph>().map(::words))
    assertEquals(2, blocks.filterIsInstance<Block.Page>().size)
  }

  @Test
  fun aSpreadsheetShowsWordsNumbersDaysAndPercents() {
    val book = zip(
      "a.xlsx",
      "xl/workbook.xml" to """<workbook xmlns:r="r"><sheets><sheet name="Marks" r:id="r1"/></sheets></workbook>""",
      "xl/_rels/workbook.xml.rels" to links("r1" to "worksheets/sheet1.xml"),
      "xl/sharedStrings.xml" to "<sst><si><t>Name</t></si><si><r><t>Bio</t></r><r><t>logy</t></r></si></sst>",
      "xl/styles.xml" to """<styleSheet><cellXfs><xf numFmtId="0"/><xf numFmtId="14"/><xf numFmtId="9"/></cellXfs></styleSheet>""",
      "xl/worksheets/sheet1.xml" to """<worksheet><sheetData>
        <row r="1"><c r="A1" t="s"><v>0</v></c><c r="C1" t="s"><v>1</v></c></row>
        <row r="3"><c r="A3" s="1"><v>45292</v></c><c r="B3" s="2"><v>0.85</v></c><c r="C3"><v>0.30000000000000004</v></c></row>
      </sheetData></worksheet>"""
    )
    assertEquals(DocKind.Sheet, kindOf(book, "a.xlsx"))
    val sheet = readDocument(book, DocKind.Sheet).sheets.single()
    assertEquals("Marks", sheet.name)
    assertEquals(listOf(listOf("Name", "", "Biology"), emptyList(), listOf("2024-01-01", "85%", "0.3")), sheet.rows)
  }

  @Test
  fun textTablesAndOtherFilesAreToldApart() {
    val csv = file("a.csv", "name,note\nAbel,\"good, very\"\n")
    assertEquals(listOf(listOf("name", "note"), listOf("Abel", "good, very")), readDocument(csv, kindOf(csv, "a.csv")).sheets.single().rows)
    val text = file("a.txt", "one\ntwo")
    assertEquals(listOf("one", "two"), readDocument(text, kindOf(text, "a.txt")).blocks.map(::words))
    assertEquals(DocKind.Pdf, kindOf(file("x", "%PDF-1.7"), "x"))
    assertEquals(DocKind.Unknown, kindOf(File(context.cacheDir, "a.bin").apply { writeBytes(byteArrayOf(1, 0, 2)) }, "a.bin"))
  }

  @Test
  fun aFileFromAnotherAppIsOpened() {
    val uri = Uri.parse("content://other.app/notes.txt")
    shadowOf(context.contentResolver).registerInputStream(uri, "Photosynthesis".byteInputStream())
    rule.setContent { MyApplicationTheme { DocumentScreen(uri, "en", false) {} } }
    rule.waitUntil(20_000) { runCatching { rule.onNodeWithText("Photosynthesis").assertExists() }.isSuccess }
  }

  @Test
  fun aFileThatCannotBeReadIsExplained() {
    val uri = Uri.parse("content://other.app/gone.pdf")
    shadowOf(context.contentResolver).registerInputStream(uri, "%PDF broken".byteInputStream())
    rule.setContent { MyApplicationTheme { DocumentScreen(uri, "en", false, openBook = { error("broken") }) {} } }
    rule.waitUntil(20_000) { runCatching { rule.onNodeWithText("could not be opened", substring = true).assertExists() }.isSuccess }
  }

  @Test
  fun thePagesOfAPdfAreTurned() {
    val uri = Uri.parse("content://other.app/book.pdf")
    shadowOf(context.contentResolver).registerInputStream(uri, "%PDF-1.7".byteInputStream())
    val pages = object : PageSource {
      override val pageCount = 3
      override fun widthOf(page: Int) = 100
      override fun heightOf(page: Int) = 140
      override fun draw(page: Int, onto: android.graphics.Bitmap, matrix: android.graphics.Matrix) {}
      override fun close() {}
    }
    rule.setContent { MyApplicationTheme { DocumentScreen(uri, "en", false, openBook = { pages }) {} } }
    rule.waitUntil(20_000) { runCatching { rule.onNodeWithTag("doc_page").assertTextContains("1 / 3") }.isSuccess }
    rule.onNodeWithTag("doc_next").performClick()
    rule.onNodeWithTag("doc_page").assertTextContains("2 / 3")
    rule.onNodeWithTag("doc_wide").performClick()
    rule.onNodeWithTag("doc_page").assertTextContains("2 / 3")
  }

  /** The page itself is drawn by the browser part of the phone, which a test does not have; here it only says how it went. */
  @Test
  fun aWordFileIsDrawnAndCanBeReadAsWords() {
    val word = zip("b.docx", "word/document.xml" to """<w:document xmlns:w="w"><w:body><w:p><w:r><w:t>Mitosis</w:t></w:r></w:p></w:body></w:document>""")
    val uri = Uri.parse("content://other.app/b.docx")
    shadowOf(context.contentResolver).registerInputStream(uri, word.inputStream())
    lateinit var root: android.view.View
    rule.setContent { root = androidx.compose.ui.platform.LocalView.current; MyApplicationTheme { DocumentScreen(uri, "en", false) {} } }
    rule.waitUntil(20_000) { runCatching { rule.onNodeWithTag("doc_drawn").assertExists() }.isSuccess }
    rule.onNodeWithTag("doc_page").assertDoesNotExist()
    val browser = rule.runOnIdle { browserIn(root)!! }
    rule.runOnIdle { shadowOf(browser).webChromeClient.onReceivedTitle(browser, "ready 3") }
    rule.onNodeWithTag("doc_page").assertTextContains("1 / 3")
    rule.onNodeWithTag("doc_next").performClick()
    rule.onNodeWithTag("doc_page").assertTextContains("2 / 3")
    rule.onNodeWithTag("doc_prev").performClick()
    rule.onNodeWithTag("doc_page").assertTextContains("1 / 3").performClick()
    rule.onNodeWithTag("doc_page_field").performTextReplacement("2")
    rule.onNodeWithText("Open").performClick()
    rule.onNodeWithTag("doc_page").assertTextContains("2 / 3")
    rule.runOnIdle { assertEquals("show(2)", shadowOf(browser).lastEvaluatedJavascript) }

    fun ask(address: String) = shadowOf(browser).webViewClient.shouldInterceptRequest(browser, object : android.webkit.WebResourceRequest {
      override fun getUrl() = Uri.parse(address)
      override fun isForMainFrame() = false
      override fun isRedirect() = false
      override fun hasGesture() = false
      override fun getMethod() = "GET"
      override fun getRequestHeaders() = emptyMap<String, String>()
    })!!.statusCode
    assertEquals(200, ask("https://reader.invalid/file"))
    assertEquals(200, ask("https://reader.invalid/word.js"))
    assertEquals(404, ask("https://reader.invalid/licenses.txt"))
    assertEquals(404, ask("https://example.com/file"))

    rule.onNodeWithTag("doc_as_words").performClick()
    rule.waitUntil(20_000) { runCatching { rule.onNodeWithText("Mitosis").assertExists() }.isSuccess }
    rule.onNodeWithTag("doc_as_words").performClick()
    rule.waitUntil(20_000) { runCatching { rule.onNodeWithTag("doc_drawn").assertExists() }.isSuccess }
  }

  @Test
  fun slidesLieOnTheirSideAndEverythingElseStandsUpright() {
    val slides = zip("s.pptx", "ppt/presentation.xml" to "<p/>")
    val uri = Uri.parse("content://other.app/s.pptx")
    shadowOf(context.contentResolver).registerInputStream(uri, slides.inputStream())
    lateinit var activity: android.app.Activity
    rule.setContent { activity = androidx.activity.compose.LocalActivity.current!!; MyApplicationTheme { DocumentScreen(uri, "en", false) {} } }
    rule.waitUntil(20_000) { runCatching { rule.onNodeWithTag("doc_wide").assertExists() }.isSuccess }
    rule.runOnIdle { assertEquals(android.content.pm.ActivityInfo.SCREEN_ORIENTATION_PORTRAIT, activity.requestedOrientation) }
    rule.onNodeWithTag("doc_wide").performClick()
    rule.runOnIdle { assertEquals(android.content.pm.ActivityInfo.SCREEN_ORIENTATION_SENSOR_LANDSCAPE, activity.requestedOrientation) }
    rule.runOnIdle { (activity as androidx.activity.ComponentActivity).onBackPressedDispatcher.onBackPressed() }
    rule.runOnIdle { assertEquals(android.content.pm.ActivityInfo.SCREEN_ORIENTATION_PORTRAIT, activity.requestedOrientation) }
  }

  @Test
  fun theFirstDocumentShowsWhatTheButtonsDoOnce() {
    com.example.ui.screens.ReaderTour.forget(context)
    val pdf = object : PageSource {
      override val pageCount = 3
      override fun widthOf(page: Int) = 100
      override fun heightOf(page: Int) = 140
      override fun draw(page: Int, onto: android.graphics.Bitmap, matrix: android.graphics.Matrix) = onto.eraseColor(android.graphics.Color.WHITE)
      override fun close() {}
    }
    val uri = Uri.parse("content://other.app/tour.pdf")
    shadowOf(context.contentResolver).registerInputStream(uri, "%PDF-1.4".byteInputStream())
    rule.setContent { MyApplicationTheme { DocumentScreen(uri, "en", false, openBook = { pdf }) {} } }
    for (title in listOf("Turn the pages", "Bigger or smaller", "On its side", "Another file")) {
      rule.waitUntil(20_000) { runCatching { rule.onNodeWithTag("tour_title").assertTextContains(title) }.isSuccess }
      rule.onNodeWithTag("tour_next").performClick()
    }
    rule.waitUntil(20_000) { runCatching { rule.onNodeWithTag("tour").assertDoesNotExist() }.isSuccess }
    assertTrue(com.example.ui.screens.ReaderTour.isSeen(context, "pages"))
    rule.onNodeWithTag("doc_page").assertTextContains("1 / 3")
  }

  @Test
  fun anOldSpreadsheetIsReadAndOldFilesAreToldApart() {
    val old = File(context.cacheDir, "a.xls")
    org.apache.poi.hssf.usermodel.HSSFWorkbook().use { book ->
      val row = book.createSheet("Marks").createRow(0)
      row.createCell(0).setCellValue("Biology")
      row.createCell(1).setCellValue(87.5)
      old.outputStream().use(book::write)
    }
    assertEquals(DocKind.OldSheet, kindOf(old, "a.xls"))
    assertEquals(listOf(listOf("Biology", "87.5")), readDocument(old, DocKind.OldSheet).sheets.single().rows)
    fun ole(entry: String) = File(context.cacheDir, "a.bin").apply {
      org.apache.poi.poifs.filesystem.NPOIFSFileSystem().use { files -> files.createDocument(ByteArray(5000).inputStream(), entry); outputStream().use(files::writeFilesystem) }
    }
    assertEquals(DocKind.OldWord, kindOf(ole("WordDocument"), "a.doc"))
    assertEquals(DocKind.OldSlides, kindOf(ole("PowerPoint Document"), "a.ppt"))
    assertEquals(DocKind.Locked, kindOf(ole("EncryptedPackage"), "a.docx"))
    assertEquals(DocKind.RichText, kindOf(file("a.rtf", "{\\rtf1 hello}"), "a.rtf"))
  }

  @Test
  fun thePhoneOffersTheReaderForDocuments() {
    for (type in listOf("application/pdf", "application/vnd.openxmlformats-officedocument.wordprocessingml.document", "text/plain", "application/msword", "application/vnd.ms-powerpoint", "application/vnd.ms-excel", "application/rtf", "application/octet-stream")) {
      val intent = Intent(Intent.ACTION_VIEW).setDataAndType(Uri.parse("content://other.app/1"), type).addCategory(Intent.CATEGORY_DEFAULT).setPackage(context.packageName)
      assertTrue(type, context.packageManager.queryIntentActivities(intent, 0).any { it.activityInfo.name.endsWith("DocumentActivity") })
    }
  }

  @Test
  fun nothingLiesUnderTheClock() {
    lateinit var root: android.view.View
    rule.setContent {
      root = androidx.compose.ui.platform.LocalView.current
      MyApplicationTheme { DocumentScreen(null, "en", false) {} }
    }
    val insets = androidx.core.view.WindowInsetsCompat.Builder()
      .setInsets(androidx.core.view.WindowInsetsCompat.Type.statusBars(), androidx.core.graphics.Insets.of(0, 90, 0, 0)).build()
    rule.runOnIdle { androidx.core.view.ViewCompat.dispatchApplyWindowInsets(root.rootView, insets) }
    rule.waitForIdle()
    val top = rule.onNodeWithTag("study_page_back").fetchSemanticsNode().boundsInRoot.top
    assertTrue("the way back starts at $top", top >= 90f)
  }
}
