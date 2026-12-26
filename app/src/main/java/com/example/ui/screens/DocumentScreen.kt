package com.example.ui.screens

import androidx.activity.compose.LocalActivity
import android.content.pm.ActivityInfo
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.WindowInsetsSides
import androidx.compose.foundation.layout.displayCutout
import androidx.compose.foundation.layout.only
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.material.icons.filled.ScreenRotation
import androidx.compose.material.icons.filled.StayCurrentPortrait
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.WindowInsetsControllerCompat
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.spring
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.key
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.ui.graphics.Shape
import com.example.ui.components.FirstVisit
import com.example.ui.components.TourPlay
import com.example.ui.components.tourSpot
import com.example.ui.components.frosted
import com.example.ui.components.glassLight
import com.example.ui.components.softShadow
import com.example.ui.components.FormDialog
import com.example.ui.components.TextInput
import android.content.Context
import android.content.Intent
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.net.Uri
import android.provider.OpenableColumns
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.selection.SelectionContainer
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowLeft
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.FileOpen
import androidx.compose.material.icons.filled.TextDecrease
import androidx.compose.material.icons.filled.TextIncrease
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import com.example.ui.TranslationManager
import com.example.ui.theme.tabular
import com.example.ui.theme.ControlShape
import com.example.ui.components.*
import com.example.ui.theme.mutedText
import com.example.ui.tools.docs.*
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import org.apache.poi.EncryptedDocumentException
import androidx.compose.material.icons.automirrored.filled.Article
import androidx.compose.material.icons.filled.TextFields
import kotlinx.coroutines.launch
import androidx.compose.ui.geometry.Offset
import androidx.compose.material3.Surface
import androidx.compose.material.icons.filled.ZoomOut
import androidx.compose.material.icons.filled.ZoomIn
import androidx.compose.material.icons.filled.ErrorOutline
import androidx.compose.material.icons.filled.Description
import kotlinx.coroutines.withContext
import java.io.File

// Phones often do not know what a file is, so every file can be picked and the reader looks inside
private val pickable = arrayOf("*/*")

private sealed class Opened {
    object Loading : Opened()
    class Pdf(val book: PdfBook) : Opened()
    /** [file] is what is drawn, and [original] what it came from. */
    class Drawn(val file: File, val original: File, val kind: DocKind) : Opened()
    class Read(val document: Document, val file: File) : Opened()
    class Problem(val key: String) : Opened()
}

private class Recent(val uri: String, val name: String)

private fun recents(context: Context): List<Recent> = context.getSharedPreferences("documents", Context.MODE_PRIVATE)
    .getString("recent", "")!!.split('\n').filter { '\u0001' in it }.map { Recent(it.substringBefore('\u0001'), it.substringAfter('\u0001')) }

/** Keeps a picked file in the list. Android has to be asked to let the app open it again later. */
private fun remember(context: Context, uri: Uri) {
    runCatching { context.contentResolver.takePersistableUriPermission(uri, Intent.FLAG_GRANT_READ_URI_PERMISSION) }.onFailure { return }
    val all = listOf(Recent(uri.toString(), nameOf(context, uri).replace('\n', ' '))) + recents(context).filter { it.uri != uri.toString() }
    context.getSharedPreferences("documents", Context.MODE_PRIVATE).edit().putString("recent", all.take(10).joinToString("\n") { "${it.uri}\u0001${it.name}" }).apply()
}

private fun nameOf(context: Context, uri: Uri): String = runCatching {
    context.contentResolver.query(uri, arrayOf(OpenableColumns.DISPLAY_NAME), null, null, null)?.use { if (it.moveToFirst()) it.getString(0) else null }
}.getOrNull() ?: uri.lastPathSegment?.substringAfterLast('/').orEmpty()

/** The readers need a whole file they can jump around in, so it is copied into the app's cache first. */
private fun copy(context: Context, uri: Uri): File {
    val folder = File(context.cacheDir, "documents").apply { mkdirs() }
    folder.listFiles()?.filter { System.currentTimeMillis() - it.lastModified() > 86_400_000 }?.forEach { it.delete() }
    val file = File(folder, "${uri.toString().hashCode()}")
    context.contentResolver.openInputStream(uri)!!.use { from ->
        file.outputStream().use { to ->
            val piece = ByteArray(64 * 1024)
            var total = 0L
            while (true) {
                val read = from.read(piece)
                if (read < 0) break
                total += read
                check(total <= MAX_FILE) { "Too big" }
                to.write(piece, 0, read)
            }
        }
    }
    return file
}

private fun open(context: Context, uri: Uri, openBook: (File) -> PageSource): Opened = try {
    val file = copy(context, uri)
    when (val kind = kindOf(file, nameOf(context, uri))) {
        DocKind.Pdf -> Opened.Pdf(PdfBook(openBook(file)))
        DocKind.OldWord, DocKind.OldSlides -> {
            val page = File(file.path + ".html")
            page.writeText(if (kind == DocKind.OldWord) oldWordPage(file) else oldSlidesPage(file))
            Opened.Drawn(page, file, kind)
        }
        DocKind.Locked -> Opened.Problem("doc_locked")
        DocKind.Unknown -> Opened.Problem("doc_unknown")
        else -> if (kind.page != null) Opened.Drawn(file, file, kind) else Opened.Read(readDocument(file, kind), file)
    }
} catch (e: EncryptedDocumentException) {
    Opened.Problem("doc_locked")
} catch (e: SecurityException) {
    Opened.Problem("doc_gone")
} catch (e: Exception) {
    Opened.Problem("doc_failed")
} catch (e: VirtualMachineError) { // a broken file can fill the memory or go round in circles
    Opened.Problem("doc_failed")
}

private fun words(from: Opened.Drawn): Opened = try {
    Opened.Read(readDocument(from.original, from.kind), from.original)
} catch (e: Exception) {
    Opened.Problem("doc_failed")
} catch (e: VirtualMachineError) {
    Opened.Problem("doc_failed")
}

private val DocKind.hasWords get() = this == DocKind.Word || this == DocKind.Slides

/** Whether the short tour of the reader was seen. A file and not a setting, because the reader runs in its own process and two processes would overwrite each other's settings. */
object ReaderTour {
    private fun mark(context: Context) = File(context.filesDir, "reader_tour_seen")
    fun isSeen(context: Context, part: String) = part in runCatching { mark(context).readLines() }.getOrDefault(emptyList())
    fun see(context: Context, part: String) { runCatching { mark(context).appendText("$part\n") } }
    fun forget(context: Context) { mark(context).delete() }
}

/** Reads PDF, Word, PowerPoint, Excel and text files. [given] is the file another app handed over, if one did. */
@Composable
fun DocumentScreen(given: Uri?, lang: String, isDark: Boolean, openBook: (File) -> PageSource = ::PdfFile, onBack: () -> Unit) {
    fun t(key: String) = TranslationManager.get(key, lang)
    val context = LocalContext.current
    var chosen by rememberSaveable { mutableStateOf(given?.toString()) }
    var letters by rememberSaveable { mutableFloatStateOf(1f) }
    val picker = rememberLauncherForActivityResult(ActivityResultContracts.OpenDocument()) { uri ->
        if (uri != null) { remember(context, uri); chosen = uri.toString() }
    }
    var opened by remember { mutableStateOf<Opened?>(null) }
    LaunchedEffect(chosen) {
        val uri = chosen?.let(Uri::parse)
        opened = if (uri == null) null else Opened.Loading
        if (uri != null) opened = withContext(Dispatchers.IO) { open(context, uri, openBook) }
    }
    val pdf = (opened as? Opened.Pdf)?.book
    DisposableEffect(pdf) { onDispose { pdf?.close() } }
    val zoom = remember(pdf) { PageZoom() }
    var showsBars by remember(opened) { mutableStateOf(true) }
    val scope = rememberCoroutineScope()
    val drawn = opened as? Opened.Drawn
    val drawnZoom = remember(drawn) { DrawnZoom() }
    // The words alone, big enough to read without moving the page
    var asWords by rememberSaveable(chosen) { mutableStateOf(false) }
    var read by remember(drawn) { mutableStateOf<Opened?>(null) }
    LaunchedEffect(drawn, asWords) { if (drawn != null && asWords && read == null) read = withContext(Dispatchers.IO) { words(drawn) } }
    val now = if (drawn != null && asWords) read ?: Opened.Loading else opened

    var page by rememberSaveable(chosen) { mutableIntStateOf(1) }
    var pageCount by remember(opened, asWords) { mutableIntStateOf(pdf?.pageCount ?: 0) }
    fun turnTo(to: Int) { page = to.coerceIn(1, pageCount.coerceAtLeast(1)) }
    var tourStop by remember { mutableStateOf<String?>(null) }
    val tour = when {
        now is Opened.Pdf || now is Opened.Drawn && pageCount > 0 -> "pages"
        now is Opened.Read && now.document.sheets.isEmpty() -> "words"
        else -> null
    }

    var isTurned by rememberSaveable(chosen) { mutableStateOf(false) }
    val canTurn = now is Opened.Pdf || now is Opened.Drawn && (now.kind == DocKind.Slides || now.kind == DocKind.OldSlides)
    val isWide = isTurned && canTurn
    OnItsSide(isWide)

    // From a document the way back is to the list, unless the document is all this was opened for
    val back = { if (isWide) isTurned = false else if (chosen != null && given == null) chosen = null else onBack() }
    androidx.activity.compose.BackHandler(onBack = back)

    Box(Modifier.fillMaxSize()) {
    Column(Modifier.fillMaxSize().studyPage().windowInsetsPadding(WindowInsets.displayCutout.only(WindowInsetsSides.Horizontal)).testTag("document_screen")) {
        val name = remember(chosen) { chosen?.let { nameOf(context, Uri.parse(it)) } }
        Reveal(showsBars) { TopBar(name ?: t("tool_documents"), back, t("btn_back")) {
            if (opened is Opened.Pdf) IconAction(if (zoom.isZoomed) Icons.Default.ZoomOut else Icons.Default.ZoomIn, t(if (zoom.isZoomed) "book_zoom_out" else "book_zoom_in"), Modifier.tourSpot("book_zoom").testTag("doc_zoom")) {
                scope.launch { zoom.toggleAt(Offset(zoom.view.width / 2f, zoom.view.height / 2f)) }
            }
            if (drawn != null && drawn.kind.hasWords) IconAction(if (asWords) Icons.AutoMirrored.Filled.Article else Icons.Default.TextFields, t(if (asWords) "doc_pages" else "doc_words"), Modifier.tourSpot("doc_words").testTag("doc_as_words")) { asWords = !asWords }
            if (now is Opened.Drawn) IconAction(if (drawnZoom.isZoomed) Icons.Default.ZoomOut else Icons.Default.ZoomIn, t(if (drawnZoom.isZoomed) "book_zoom_out" else "book_zoom_in"), Modifier.tourSpot("book_zoom").testTag("doc_zoom")) { drawnZoom.toggle() }
            if (now is Opened.Read) {
                IconAction(Icons.Default.TextDecrease, t("doc_smaller"), Modifier.testTag("doc_smaller"), enabled = letters > 0.8f) { letters -= 0.2f }
                IconAction(Icons.Default.TextIncrease, t("doc_bigger"), Modifier.tourSpot("doc_letters").testTag("doc_bigger"), enabled = letters < 2f) { letters += 0.2f }
            }
            if (canTurn) IconAction(if (isWide) Icons.Default.StayCurrentPortrait else Icons.Default.ScreenRotation, t(if (isWide) "doc_upright" else "doc_wide"), Modifier.tourSpot("doc_wide").testTag("doc_wide")) { isTurned = !isTurned }
            if (chosen != null) IconAction(Icons.Default.FileOpen, t("doc_open"), Modifier.tourSpot("doc_another").testTag("doc_another")) { picker.launch(pickable) }
        } }
        StepSlider(now, position = { when (it) { null -> 0; Opened.Loading -> 1; is Opened.Drawn -> 2; else -> 3 } }, modifier = Modifier.weight(1f).fillMaxWidth()) { now ->
            Column(Modifier.fillMaxSize()) {
                when (now) {
                    null -> Start(context, ::t, onPick = { picker.launch(pickable) }, onRecent = { chosen = it })
                    Opened.Loading -> TextSkeleton(lines = 14, modifier = Modifier.padding(24.dp))
                    is Opened.Problem -> EmptyStudyPage(t(now.key), Icons.Default.ErrorOutline, Modifier.testTag("doc_problem"), t("doc_open")) { picker.launch(pickable) }
                    is Opened.Pdf -> Paged(page, pageCount, showsBars, ::t, ::turnTo) {
                        val shown = page.coerceIn(1, pageCount.coerceAtLeast(1))
                        PdfPageView(now.book, shown, isDark, zoom, t("book_page").replace("{n}", "$shown"), onTap = { showsBars = !showsBars }, onTurn = { turnTo(shown + it) })
                    }
                    is Opened.Drawn -> Paged(page, pageCount, showsBars, ::t, ::turnTo) {
                        Drawing(now, isDark, drawnZoom, page, pageCount, onTap = { showsBars = !showsBars }, onTurn = { turnTo(page + it) }, onReady = { pageCount = it; turnTo(page) }) { if (now.kind.hasWords) asWords = true else opened = Opened.Problem("doc_failed") }
                    }
                    is Opened.Read -> if (now.document.sheets.isNotEmpty()) Sheets(now.document, letters, ::t) else Words(now.document, now.file, letters, ::t)
                }
            }
        }
    }
    if (tour != null && showsBars && !remember(tour) { ReaderTour.isSeen(context, tour) }) key(tour) {
        val stops = if (tour == "pages") listOfNotNull("book_turn".takeIf { pageCount > 1 }, "book_zoom", "doc_words".takeIf { drawn?.kind?.hasWords == true }, "doc_wide".takeIf { canTurn }, "doc_another") else listOf("doc_letters", "doc_another")
        var isOver by remember { mutableStateOf(false) }
        if (!isOver) FirstVisit(lang, "", stops, onStop = { tourStop = it }) { ReaderTour.see(context, tour); isOver = true }
    }
    }
    TourPlay(tourStop, "book_turn") {
        val start = page
        try {
            turnTo(if (start < pageCount) start + 1 else start - 1)
            delay(1_600)
        } finally {
            turnTo(start)
        }
    }
}

/** Slides and PDF pages can lie on their side over the whole screen, whichever way the phone is turned. Everything else stands upright. */
@Composable
private fun OnItsSide(isWide: Boolean) {
    val activity = LocalActivity.current ?: return
    LaunchedEffect(isWide) {
        activity.requestedOrientation = if (isWide) ActivityInfo.SCREEN_ORIENTATION_SENSOR_LANDSCAPE else ActivityInfo.SCREEN_ORIENTATION_PORTRAIT
        WindowCompat.getInsetsController(activity.window, activity.window.decorView).apply {
            systemBarsBehavior = WindowInsetsControllerCompat.BEHAVIOR_SHOW_TRANSIENT_BARS_BY_SWIPE
            if (isWide) hide(WindowInsetsCompat.Type.systemBars()) else show(WindowInsetsCompat.Type.systemBars())
        }
    }
}

/** The outline of a page stays until the real one is drawn. */
@Composable
private fun Drawing(document: Opened.Drawn, isDark: Boolean, zoom: DrawnZoom, page: Int, pageCount: Int, onTap: () -> Unit, onTurn: (Int) -> Unit, onReady: (Int) -> Unit, onFailed: () -> Unit) {
    val isReady = pageCount > 0
    val ready by rememberUpdatedState(isReady)
    LaunchedEffect(document) {
        delay(60_000)
        if (!ready) onFailed()
    }
    LaunchedEffect(page, isReady) { if (isReady) zoom.show(page) }
    Box(Modifier.fillMaxSize()) {
        val shown by animateFloatAsState(if (isReady) 1f else 0f, tween(240), label = "drawing")
        DrawnPages(document.file, document.kind, isDark, zoom, onDone = { if (it > 0) onReady(it) else onFailed() }, onTap = onTap, onTurn = onTurn, modifier = Modifier.fillMaxSize().graphicsLayer { alpha = shown }.testTag("doc_drawn"))
        if (!isReady) TextSkeleton(lines = 14, modifier = Modifier.padding(24.dp))
    }
}

/** One page at a time. The way back and the way on float in the corners, and between them stands where the student is. */
@Composable
private fun Paged(page: Int, count: Int, showsButtons: Boolean, t: (String) -> String, onPage: (Int) -> Unit, content: @Composable () -> Unit) {
    var asksPage by remember { mutableStateOf(false) }
    val shown = page.coerceIn(1, count.coerceAtLeast(1))
    Box(Modifier.fillMaxSize()) {
        content()
        AnimatedVisibility(
            showsButtons && count > 0, Modifier.align(Alignment.BottomCenter),
            enter = slideInVertically(spring(0.8f, 380f)) { it } + fadeIn(tween(160)), exit = slideOutVertically(spring(1f, 500f)) { it } + fadeOut(tween(120))
        ) {
            Row(
                Modifier.fillMaxWidth().navigationBarsPadding().padding(16.dp).tourSpot("book_turn"),
                horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically
            ) {
                Floating(CircleShape) { IconAction(Icons.AutoMirrored.Filled.KeyboardArrowLeft, t("doc_prev"), Modifier.size(56.dp).testTag("doc_prev"), enabled = shown > 1) { onPage(shown - 1) } }
                Floating(CircleShape) {
                    Box(Modifier.heightIn(min = 48.dp).clickable(enabled = count > 1, role = Role.Button, onClickLabel = t("book_go_to_page")) { asksPage = true }.padding(horizontal = 24.dp).testTag("doc_page"), contentAlignment = Alignment.Center) {
                        Text("$shown / $count", style = MaterialTheme.typography.titleMedium.tabular)
                    }
                }
                Floating(CircleShape) { IconAction(Icons.AutoMirrored.Filled.KeyboardArrowRight, t("doc_next"), Modifier.size(56.dp).testTag("doc_next"), enabled = shown < count) { onPage(shown + 1) } }
            }
        }
    }
    if (asksPage) {
        var typed by remember { mutableStateOf("$shown") }
        val goal = typed.toIntOrNull()?.takeIf { it in 1..count }
        FormDialog(
            t("book_go_to_page"), t("btn_open"), t("btn_cancel_back"), canSave = goal != null,
            onSave = { if (goal != null) onPage(goal); asksPage = false }, onDismiss = { asksPage = false }
        ) { TextInput(typed, { typed = it.filter(Char::isDigit) }, t("book_page_number").replace("{total}", "$count"), "doc_page_field", number = true) }
    }
}

/** Frosted glass that stays readable over any page. */
@Composable
private fun Floating(shape: Shape, content: @Composable () -> Unit) {
    Surface(Modifier.softShadow(shape), shape = shape, color = MaterialTheme.colorScheme.background, contentColor = MaterialTheme.colorScheme.onSurface) {
        Box(Modifier.frosted().glassLight(shape), contentAlignment = Alignment.Center) { content() }
    }
}

@Composable
private fun Start(context: Context, t: (String) -> String, onPick: () -> Unit, onRecent: (String) -> Unit) {
    val before = remember { recents(context) }
    LazyColumn(Modifier.fillMaxSize(), contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
        item { Text(t("doc_hint"), style = MaterialTheme.typography.bodyLarge, color = mutedText, modifier = Modifier.padding(bottom = 8.dp)) }
        item { PrimaryButton(t("doc_open"), Icons.Default.FileOpen, "doc_open", Modifier.fillMaxWidth(), isMain = true, onClick = onPick) }
        if (before.isNotEmpty()) item { SectionHeading(t("doc_recent"), Modifier.padding(top = 16.dp)) }
        itemsIndexed(before) { i, file ->
            ListRow(file.name, null, "doc_recent_$i", { onRecent(file.uri) }, side = 0.dp, start = { RowIcon(Icons.Default.Description) })
        }
    }
}

@Composable
private fun Words(document: Document, file: File, letters: Float, t: (String) -> String) {
    if (document.blocks.isEmpty()) {
        EmptyStudyPage(t("doc_empty"), Icons.Default.Description)
        return
    }
    // What belongs to one slide stays together on one pane of glass
    val slides = remember(document) {
        if (document.blocks.firstOrNull() !is Block.Page) emptyList()
        else document.blocks.fold(mutableListOf<MutableList<Block>>()) { all, block -> all.also { if (block is Block.Page) all.add(mutableListOf()); all.last().add(block) } }
    }
    SelectionContainer {
        LazyColumn(Modifier.fillMaxSize().testTag("doc_words"), contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 8.dp, bottom = 48.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            if (slides.isEmpty()) itemsIndexed(document.blocks) { _, block -> Piece(block, file, letters, t) }
            else itemsIndexed(slides) { _, slide ->
                StudyCard { Column(verticalArrangement = Arrangement.spacedBy(8.dp)) { slide.forEach { Piece(it, file, letters, t) } } }
            }
            if (document.isCut) item { Text(t("doc_cut"), style = MaterialTheme.typography.bodyMedium, color = mutedText) }
        }
    }
}

@Composable
private fun Piece(block: Block, file: File, letters: Float, t: (String) -> String) {
    when (block) {
        is Block.Paragraph -> Paragraph(block, letters)
        is Block.Grid -> Grid(block.rows, letters)
        is Block.Picture -> Picture(file, block.entry)
        is Block.Page -> Text(t("doc_slide").replace("{n}", "${block.number}").replace("{total}", "${block.count}"), style = MaterialTheme.typography.labelLarge, color = mutedText)
    }
}

@Composable
private fun Paragraph(paragraph: Block.Paragraph, letters: Float) {
    val base = when (paragraph.level) {
        1 -> MaterialTheme.typography.headlineMedium
        2 -> MaterialTheme.typography.titleLarge
        3 -> MaterialTheme.typography.titleMedium
        else -> MaterialTheme.typography.bodyLarge
    }
    val text = buildAnnotatedString {
        if (paragraph.isListed) append("•  ")
        paragraph.runs.forEach { run ->
            withStyle(
                SpanStyle(
                    fontWeight = if (run.bold) FontWeight.Bold else null, fontStyle = if (run.italic) FontStyle.Italic else null,
                    textDecoration = if (run.underline) TextDecoration.Underline else null
                )
            ) { append(run.text) }
        }
    }
    Text(
        text, style = base.copy(fontSize = base.fontSize * letters, lineHeight = base.lineHeight * letters),
        modifier = if (paragraph.level > 0) Modifier.fillMaxWidth().semantics { heading() } else Modifier.fillMaxWidth()
    )
}

/** Each column is as wide as its longest value needs, within reason. */
private fun widthsOf(rows: List<List<String>>): List<Int> =
    (0 until (rows.maxOfOrNull { it.size } ?: 0)).map { column -> (rows.maxOf { it.getOrNull(column)?.length ?: 0 } * 9 + 16).coerceIn(56, 240) }

@Composable
private fun Cells(row: List<String>, widths: List<Int>, letters: Float, isHead: Boolean = false) {
    val style = MaterialTheme.typography.bodyMedium
    Row {
        widths.forEachIndexed { column, width ->
            Text(
                row.getOrNull(column).orEmpty(),
                style = style.copy(fontSize = style.fontSize * letters, lineHeight = style.lineHeight * letters, fontWeight = if (isHead) FontWeight.Bold else style.fontWeight),
                color = if (isHead) mutedText else MaterialTheme.colorScheme.onSurface, maxLines = 6, overflow = TextOverflow.Ellipsis,
                modifier = Modifier.width((width * letters).dp).padding(horizontal = 6.dp, vertical = 8.dp)
            )
        }
    }
}

@Composable
private fun Grid(rows: List<List<String>>, letters: Float) {
    val widths = remember(rows) { widthsOf(rows) }
    Column(Modifier.horizontalScroll(rememberScrollState())) {
        rows.forEach { row ->
            Cells(row, widths, letters)
            HorizontalDivider(Modifier.width((widths.sum() * letters).dp))
        }
    }
}

/** A to Z, then AA, as spreadsheets name their columns. */
private fun columnName(column: Int): String = if (column < 26) "${'A' + column}" else columnName(column / 26 - 1) + columnName(column % 26)

@Composable
private fun Sheets(document: Document, letters: Float, t: (String) -> String) {
    var chosen by rememberSaveable { mutableIntStateOf(0) }
    val sheet = document.sheets[chosen.coerceIn(0, document.sheets.lastIndex)]
    if (document.sheets.size > 1) ChipRow {
        document.sheets.forEachIndexed { i, one -> ChoiceChip(one.name, i == chosen, "doc_sheet_$i") { chosen = i } }
    }
    if (document.isCut) Text(t("doc_cut"), style = MaterialTheme.typography.bodyMedium, color = mutedText, modifier = Modifier.padding(horizontal = 16.dp))
    if (sheet.rows.isEmpty()) {
        EmptyStudyPage(t("doc_empty"), Icons.Default.Description)
        return
    }
    val widths = remember(sheet) { listOf(48) + widthsOf(sheet.rows) }
    val across = rememberScrollState()
    Column(Modifier.fillMaxSize().horizontalScroll(across).padding(horizontal = 12.dp).testTag("doc_sheet")) {
        val wide = Modifier.width((widths.sum() * letters).dp)
        Cells(listOf("") + List(widths.size - 1, ::columnName), widths, letters, isHead = true)
        HorizontalDivider(wide)
        LazyColumn(wide.weight(1f), contentPadding = PaddingValues(bottom = 48.dp)) {
            itemsIndexed(sheet.rows) { i, row ->
                Cells(listOf("${i + 1}") + row, widths, letters)
                HorizontalDivider()
            }
        }
    }
}

/** A picture out of a Word or PowerPoint file, made small enough for the screen. */
@Composable
private fun Picture(file: File, entry: String) {
    var picture by remember(file, entry) { mutableStateOf<Bitmap?>(null) }
    LaunchedEffect(file, entry) {
        picture = withContext(Dispatchers.IO) {
            val bytes = readPicture(file, entry) ?: return@withContext null
            val size = BitmapFactory.Options().apply { inJustDecodeBounds = true }
            BitmapFactory.decodeByteArray(bytes, 0, bytes.size, size)
            var sample = 1
            while (size.outWidth / sample > 1440 || size.outHeight / sample > 2400) sample *= 2
            try {
                BitmapFactory.decodeByteArray(bytes, 0, bytes.size, BitmapFactory.Options().apply { inSampleSize = sample })
            } catch (e: OutOfMemoryError) {
                null
            }
        }
    }
    picture?.let { Image(it.asImageBitmap(), contentDescription = null, contentScale = ContentScale.FillWidth, modifier = Modifier.fillMaxWidth().clip(ControlShape)) }
}
