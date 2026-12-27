package com.example.ui.screens

import android.Manifest
import android.content.ClipData
import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.graphics.Bitmap
import android.net.Uri
import android.provider.Settings
import android.text.format.DateFormat
import androidx.activity.compose.BackHandler
import androidx.activity.compose.LocalActivity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.animateOffsetAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.RotateRight
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathFillType
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.clipPath
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.IntSize
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import androidx.core.content.FileProvider
import androidx.core.net.toUri
import androidx.lifecycle.compose.LifecycleResumeEffect
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.DocumentActivity
import com.example.ui.Effect
import com.example.ui.Effects
import com.example.ui.TranslationManager
import com.example.ui.components.*
import com.example.ui.theme.CardShape
import com.example.ui.theme.brandFill
import com.example.ui.theme.mutedText
import com.example.ui.theme.onBrand
import com.example.ui.tools.scan.*
import java.io.File
import java.util.Date
import kotlin.math.roundToInt
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import kotlinx.coroutines.withTimeoutOrNull

private enum class ScanStep { Start, Camera, Corners, Pages, Saved }

private const val MAX_PAGES = 40

/** Some cameras never answer. Then the student can press again instead of waiting for ever. */
private const val PHOTO_WAIT = 15_000L

/** The outline of the paper, readable on any photo. */
private val outlineGreen = Color(0xFF34D399)

private typealias Words = (String) -> String

/** Photographs papers and ID cards and makes them a PDF. [viewfinder] and [openBook] are only replaced by tests. */
@Composable
fun ScanScreen(
    lang: String, isDark: Boolean, work: ScanWork = viewModel(), viewfinder: @Composable (Viewfinder, Modifier) -> Unit = { finder, modifier -> CameraView(finder, modifier) },
    openBook: (File) -> PageSource = ::PdfFile, onBack: () -> Unit
) {
    val t: Words = { TranslationManager.get(it, lang) }
    val context = LocalContext.current
    val view = LocalView.current
    val scope = rememberCoroutineScope()
    // The unsaved pages do not outlive the app, so neither may the step that shows them
    var step by remember { mutableStateOf(if (work.pages.isEmpty()) ScanStep.Start else ScanStep.Pages) }
    var page by remember { mutableIntStateOf(1) }
    var savedPath by rememberSaveable { mutableStateOf<String?>(null) }
    var waiting by remember { mutableStateOf<Pair<ScanPage, Boolean>?>(null) } // a new photo whose corners are being checked
    var isBusy by remember { mutableStateOf(false) }
    var problem by remember { mutableStateOf<String?>(null) }
    var asksLeave by remember { mutableStateOf(false) }
    var asksName by remember { mutableStateOf(false) }

    fun begin(card: Boolean) { work.start(card); waiting = null; problem = null; step = ScanStep.Camera }
    fun leave() { work.clear(); waiting = null; problem = null; step = ScanStep.Start }
    fun back() {
        problem = null
        when (step) {
            ScanStep.Start -> onBack()
            ScanStep.Camera -> if (work.pages.isEmpty()) leave() else step = ScanStep.Pages
            ScanStep.Corners -> {
                val isNew = waiting != null
                waiting?.first?.photo?.delete()
                waiting = null
                step = if (isNew) ScanStep.Camera else ScanStep.Pages
            }
            ScanStep.Pages -> if (!isBusy) asksLeave = true
            ScanStep.Saved -> { savedPath = null; step = ScanStep.Start }
        }
    }
    BackHandler(onBack = ::back)

    fun check(photo: File, seen: Corners?) = scope.launch {
        isBusy = true
        val found = work.pageOf(photo, seen)
        isBusy = false
        if (found == null) { photo.delete(); problem = "scan_failed" } else { waiting = found; problem = null; step = ScanStep.Corners }
    }

    fun took(uris: List<Uri>) {
        if (uris.isEmpty()) return
        scope.launch {
            isBusy = true
            val photos = uris.take(MAX_PAGES - work.pages.size).mapNotNull { work.copyOf(it) }
            if (photos.size == 1) { check(photos.single(), null); return@launch }
            val found = photos.mapNotNull { work.pageOf(it)?.first }
            // Where no paper was found the whole picture is most likely the page
            work.pages.addAll(found.map { if (it.corners == Corners.Inset) it.copy(corners = Corners.Whole) else it })
            isBusy = false
            if (found.isEmpty()) problem = "scan_failed" else { page = work.pages.size; problem = null; step = ScanStep.Pages }
        }
    }
    val pickMany = rememberLauncherForActivityResult(ActivityResultContracts.PickMultipleVisualMedia(20)) { took(it) }
    val pickOne = rememberLauncherForActivityResult(ActivityResultContracts.PickVisualMedia()) { took(listOfNotNull(it)) }
    val onPick = {
        val pictures = PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly)
        if (work.isCard) pickOne.launch(pictures) else pickMany.launch(pictures)
    }

    fun accept(corners: Corners) {
        val new = waiting?.first
        if (new != null) { work.pages.add(new.copy(corners = corners)); page = work.pages.size }
        else work.pages.getOrNull(page - 1)?.let { work.pages[page - 1] = it.copy(corners = corners) }
        waiting = null
        // The back of the card comes right after its front
        step = if (new != null && work.isCard && work.pages.size == 1) ScanStep.Camera else ScanStep.Pages
    }

    val title = when (step) {
        ScanStep.Start -> t("tool_scanner")
        ScanStep.Camera -> t(if (work.isCard) "scan_card" else "scan_sheet")
        ScanStep.Corners -> t("scan_corners")
        ScanStep.Pages -> t(if (work.isCard) "scan_card" else "scan_sheet")
        ScanStep.Saved -> savedPath?.let { File(it).nameWithoutExtension }.orEmpty()
    }
    val current = work.pages.getOrNull(page - 1)
    val saved = savedPath?.let(::File)
    var savedPage by remember(savedPath != null) { mutableIntStateOf(1) }

    Box(Modifier.fillMaxSize()) {
        Column(Modifier.fillMaxSize().studyPage().belowClock().testTag("scan_screen")) {
            TopBar(title, ::back, t("btn_back")) {
                if (step == ScanStep.Pages && current != null) {
                    IconAction(Icons.Default.Crop, t("scan_corners"), Modifier.testTag("scan_crop"), enabled = !isBusy) { step = ScanStep.Corners }
                    IconAction(Icons.AutoMirrored.Filled.RotateRight, t("scan_turn"), Modifier.testTag("scan_turn"), enabled = !isBusy) { work.pages[page - 1] = current.copy(quarters = (current.quarters + 1) % 4) }
                    IconAction(Icons.Default.Delete, t("scan_remove"), Modifier.testTag("scan_remove"), enabled = !isBusy) {
                        work.remove(current)
                        page = page.coerceAtMost(work.pages.size).coerceAtLeast(1)
                        if (work.pages.isEmpty()) step = ScanStep.Camera
                    }
                }
                if (step == ScanStep.Saved && saved != null) SavedActions(saved, savedPage, t, onProblem = { problem = it }, onRenamed = { savedPath = it.path }, onDeleted = { savedPath = null; step = ScanStep.Start })
            }
            Reveal(problem != null) { Text(t(problem ?: "scan_failed"), style = MaterialTheme.typography.bodyLarge, color = com.example.ui.theme.dangerText, modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp).testTag("scan_problem")) }
            StepSlider(step, position = { it.ordinal }, modifier = Modifier.weight(1f).fillMaxWidth()) { shown ->
                when (shown) {
                    ScanStep.Start -> StartPage(t, onSheet = { begin(false) }, onCard = { begin(true) }) { problem = null; savedPath = it.path; step = ScanStep.Saved }
                    ScanStep.Camera -> CameraPage(work, t, isBusy, viewfinder, onPick, onBegin = { problem = null }, onTaken = { photo, seen -> Effects.play(view, Effect.Tap); check(photo, seen) }, onFailed = { problem = "scan_failed" }, onSkip = { step = ScanStep.Pages })
                    ScanStep.Corners -> (waiting?.first ?: current)?.let { CornersPage(work, it, wasFound = waiting?.second != false, isNew = waiting != null, t, onAgain = ::back, onDone = ::accept) }
                    ScanStep.Pages -> PagesPage(work, page, t, isBusy, onPage = { page = it }, onAdd = { step = ScanStep.Camera }, onSave = { asksName = true })
                    ScanStep.Saved -> if (saved != null) SavedPage(saved, isDark, savedPage, t, openBook) { savedPage = it }
                }
            }
        }
        val stops = when (step) {
            ScanStep.Start -> listOf("scan_sheet", "scan_card")
            ScanStep.Camera -> listOf("scan_shutter", "scan_gallery")
            ScanStep.Corners -> listOf("scan_corners")
            ScanStep.Pages -> listOf("scan_looks", "scan_add", "scan_save")
            ScanStep.Saved -> listOf("scan_share")
        }
        val part = "scan_${step.name}"
        // Without the camera there is no shutter to show yet
        val isReady = step != ScanStep.Camera || LocalActivity.current == null || hasCamera(context)
        if (isReady && !isBusy && !remember(part) { ReaderTour.isSeen(context, part) }) key(part) {
            var isOver by remember { mutableStateOf(false) }
            if (!isOver) FirstVisit(lang, "", stops, onStop = {}) { ReaderTour.see(context, part); isOver = true }
        }
    }

    if (asksLeave) DangerDialog(t("scan_leave"), t("scan_leave_text"), t("scan_leave_yes"), t("scan_leave_no"), onDanger = { asksLeave = false; leave() }) { asksLeave = false }
    if (asksName) NameDialog(t("scan_save"), "${t(if (work.isCard) "scan_card_name" else "scan_sheet_name")} ${DateFormat.format("yyyy-MM-dd HH.mm", Date())}", t, onDismiss = { asksName = false }) { name ->
        asksName = false
        scope.launch {
            isBusy = true
            val file = work.save(name)
            isBusy = false
            if (file == null) problem = "scan_not_saved"
            else {
                Effects.play(view, Effect.Done)
                problem = null
                savedPath = file.path
                step = ScanStep.Saved
                work.clear()
            }
        }
    }
}

private fun hasCamera(context: Context) = ContextCompat.checkSelfPermission(context, Manifest.permission.CAMERA) == PackageManager.PERMISSION_GRANTED

@Composable
private fun NameDialog(title: String, start: String, t: Words, onDismiss: () -> Unit, onSave: (String) -> Unit) {
    var name by remember { mutableStateOf(start) }
    FormDialog(title, t("btn_save"), t("btn_cancel_back"), canSave = Scans.cleanName(name).isNotEmpty(), onSave = { onSave(name) }, onDismiss = onDismiss) {
        TextInput(name, { name = it }, t("scan_name"), "scan_name")
    }
}

@Composable
private fun StartPage(t: Words, onSheet: () -> Unit, onCard: () -> Unit, onOpen: (File) -> Unit) {
    val context = LocalContext.current
    val before = remember { Scans.all(context) }
    LazyColumn(Modifier.fillMaxSize(), contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
        item { Text(t("scan_hint"), style = MaterialTheme.typography.bodyLarge, color = mutedText, modifier = Modifier.padding(bottom = 8.dp)) }
        item { PrimaryButton(t("scan_sheet"), Icons.Default.DocumentScanner, "scan_sheet", Modifier.fillMaxWidth().tourSpot("scan_sheet"), isMain = true, onClick = onSheet) }
        item { OutlineButton(t("scan_card"), Icons.Default.Badge, "scan_card", Modifier.fillMaxWidth().tourSpot("scan_card"), onClick = onCard) }
        if (before.isNotEmpty()) item { SectionHeading(t("scan_before"), Modifier.padding(top = 16.dp)) }
        itemsIndexed(before, key = { _, file -> file.name }) { i, file ->
            ListRow(file.nameWithoutExtension, DateFormat.getDateFormat(context).format(Date(file.lastModified())), "scan_before_$i", { onOpen(file) }, side = 0.dp, start = { RowIcon(Icons.Default.PictureAsPdf) })
        }
        item { Spacer(Modifier.navigationBarsPadding()) }
    }
}

@Composable
private fun CameraPage(
    work: ScanWork, t: Words, isBusy: Boolean, viewfinder: @Composable (Viewfinder, Modifier) -> Unit,
    onPick: () -> Unit, onBegin: () -> Unit, onTaken: (File, Corners?) -> Unit, onFailed: () -> Unit, onSkip: () -> Unit
) {
    val context = LocalContext.current
    val activity = LocalActivity.current
    var isAllowed by remember { mutableStateOf(hasCamera(context)) }
    var wasAsked by rememberSaveable { mutableStateOf(false) }
    val ask = rememberLauncherForActivityResult(ActivityResultContracts.RequestPermission()) { isAllowed = it; wasAsked = true }
    // The student may have allowed it in the settings of the phone meanwhile
    LifecycleResumeEffect(Unit) { isAllowed = hasCamera(context); onPauseOrDispose { } }
    LaunchedEffect(Unit) { if (!isAllowed && !wasAsked) ask.launch(Manifest.permission.CAMERA) }
    // A camera that lost a photo keeps waiting for it, so after a failure it is opened anew
    var opening by remember { mutableIntStateOf(0) }
    val finder = remember(opening) { Viewfinder(work.isCard) }

    if (!isAllowed || finder.hasFailed) {
        Column(Modifier.fillMaxSize(), verticalArrangement = Arrangement.Center, horizontalAlignment = Alignment.CenterHorizontally) {
            EmptyStudyPage(t(if (isAllowed) "scan_no_camera" else "scan_allow"), Icons.Default.PhotoCamera, Modifier.testTag("scan_allow"), if (isAllowed) null else t("scan_allow_yes")) {
                val canAsk = activity != null && androidx.core.app.ActivityCompat.shouldShowRequestPermissionRationale(activity, Manifest.permission.CAMERA)
                if (canAsk || !wasAsked) ask.launch(Manifest.permission.CAMERA)
                else context.startActivity(Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS, "package:${context.packageName}".toUri()))
            }
            OutlineButton(t("scan_gallery"), Icons.Default.PhotoLibrary, "scan_gallery", enabled = !isBusy, onClick = onPick)
        }
        return
    }

    val scope = rememberCoroutineScope()
    var isTaking by remember { mutableStateOf(false) }
    var hasLight by remember { mutableStateOf(false) }
    val isBack = work.isCard && work.pages.isNotEmpty()
    Column(Modifier.fillMaxSize().navigationBarsPadding().padding(bottom = 16.dp), horizontalAlignment = Alignment.CenterHorizontally) {
        Text(
            t(if (!work.isCard) "scan_aim" else if (isBack) "scan_aim_back" else "scan_aim_front"), style = MaterialTheme.typography.titleMedium, textAlign = TextAlign.Center,
            modifier = Modifier.fillMaxWidth().padding(horizontal = 24.dp, vertical = 8.dp).testTag("scan_aim")
        )
        Box(Modifier.weight(1f).padding(horizontal = 16.dp), contentAlignment = Alignment.Center) {
            Box(Modifier.aspectRatio(3f / 4f).clip(CardShape).background(Color.Black)) {
                key(opening) { viewfinder(finder, Modifier.fillMaxSize()) }
                Outline(finder.seen)
                if (isTaking || isBusy) Box(Modifier.fillMaxSize().background(Color.Black.copy(alpha = 0.5f)), contentAlignment = Alignment.Center) {
                    Text(t("scan_wait"), style = MaterialTheme.typography.titleMedium, color = Color.White)
                }
            }
        }
        if (isBack) QuietButton(t("scan_one_side"), "scan_one_side", Modifier.padding(top = 8.dp), onClick = onSkip)
        Row(Modifier.fillMaxWidth().padding(horizontal = 32.dp).padding(top = 16.dp), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
            Floating(CircleShape) { IconAction(Icons.Default.PhotoLibrary, t("scan_gallery"), Modifier.size(56.dp).tourSpot("scan_gallery").testTag("scan_gallery"), enabled = !isBusy && !isTaking, onClick = onPick) }
            Shutter(t("scan_shutter"), finder.take != null && !isBusy && !isTaking) {
                val take = finder.take ?: return@Shutter
                val photo = work.newPhoto()
                val seen = finder.seen
                scope.launch {
                    onBegin()
                    isTaking = true
                    val isTaken = withTimeoutOrNull(PHOTO_WAIT) { take(photo) } == true
                    isTaking = false
                    if (isTaken) onTaken(photo, seen) else { photo.delete(); hasLight = false; opening++; onFailed() }
                }
            }
            val setLight = finder.setLight
            if (setLight == null) Spacer(Modifier.size(56.dp))
            else Floating(CircleShape) {
                IconAction(if (hasLight) Icons.Default.FlashOn else Icons.Default.FlashOff, t(if (hasLight) "scan_light_off" else "scan_light_on"), Modifier.size(56.dp).testTag("scan_light")) { hasLight = !hasLight; setLight(hasLight) }
            }
        }
    }
}

@Composable
private fun Shutter(label: String, enabled: Boolean, onClick: () -> Unit) {
    Box(
        Modifier.tourSpot("scan_shutter").then(if (enabled) Modifier.pressBounce(0.9f) else Modifier).focusRing(CircleShape).softShadow(CircleShape).size(80.dp).clip(CircleShape)
            .clickable(enabled, role = Role.Button, onClick = onClick).background(brandFill.copy(alpha = if (enabled) 1f else 0.4f)).glassLight(CircleShape, 0.4f).padding(6.dp).border(3.dp, onBrand, CircleShape)
            .semantics { contentDescription = label }.testTag("scan_shutter"),
        contentAlignment = Alignment.Center
    ) { androidx.compose.material3.Icon(Icons.Default.PhotoCamera, contentDescription = null, tint = onBrand, modifier = Modifier.size(28.dp)) }
}

/** Glides after the paper the camera sees. */
@Composable
private fun Outline(seen: Corners?) {
    var last by remember { mutableStateOf(Corners.Inset) }
    LaunchedEffect(seen) { if (seen != null) last = seen }
    val shown by animateFloatAsState(if (seen != null) 1f else 0f, tween(180), label = "outline")
    val spots = last.spots.map { animateOffsetAsState(Offset(it.x, it.y), spring(1f, 500f), label = "corner") }
    Canvas(Modifier.fillMaxSize().graphicsLayer { alpha = shown }) {
        val shape = outlineOf(spots.map { Offset(it.value.x * size.width, it.value.y * size.height) })
        drawPath(shape, outlineGreen.copy(alpha = 0.18f))
        drawPath(shape, outlineGreen, style = Stroke(3.dp.toPx(), join = StrokeJoin.Round))
    }
}

private fun outlineOf(spots: List<Offset>) = Path().apply { spots.forEachIndexed { i, it -> if (i == 0) moveTo(it.x, it.y) else lineTo(it.x, it.y) }; close() }

@Composable
private fun CornersPage(work: ScanWork, page: ScanPage, wasFound: Boolean, isNew: Boolean, t: Words, onAgain: () -> Unit, onDone: (Corners) -> Unit) {
    var corners by remember(page.id) { mutableStateOf(page.corners) }
    var photo by remember(page.id) { mutableStateOf<Bitmap?>(null) }
    LaunchedEffect(page.id) { photo = work.photo(page) }
    Column(Modifier.fillMaxSize().navigationBarsPadding().padding(bottom = 16.dp)) {
        Text(t(if (wasFound) "scan_corners_hint" else "scan_corners_none"), style = MaterialTheme.typography.bodyLarge, color = mutedText, modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp))
        Box(Modifier.weight(1f).fillMaxWidth().padding(horizontal = 32.dp, vertical = 16.dp), contentAlignment = Alignment.Center) {
            photo?.let { CornerPicture(it, corners, t) { moved -> corners = moved } }
        }
        QuietButton(t("scan_whole"), "scan_whole", Modifier.align(Alignment.CenterHorizontally)) { corners = Corners.Whole }
        Row(Modifier.fillMaxWidth().padding(horizontal = 16.dp).padding(top = 8.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            if (isNew) OutlineButton(t("scan_again"), Icons.Default.PhotoCamera, "scan_again", Modifier.weight(1f), onClick = onAgain)
            PrimaryButton(t("scan_use"), Icons.Default.Check, "scan_use", Modifier.weight(1f), enabled = photo != null) { onDone(corners) }
        }
    }
}

@Composable
private fun CornerPicture(photo: Bitmap, corners: Corners, t: Words, onChange: (Corners) -> Unit) {
    var size by remember { mutableStateOf(IntSize.Zero) }
    var held by remember { mutableIntStateOf(-1) }
    val picture = remember(photo) { photo.asImageBitmap() }
    val now by rememberUpdatedState(corners)
    val change by rememberUpdatedState(onChange)
    Box(Modifier.aspectRatio(photo.width / photo.height.toFloat()).onSizeChanged { size = it }.tourSpot("scan_corners")) {
        Image(picture, contentDescription = null, contentScale = ContentScale.FillBounds, modifier = Modifier.fillMaxSize())
        Canvas(Modifier.fillMaxSize()) {
            val sheet = outlineOf(corners.spots.map { Offset(it.x * this.size.width, it.y * this.size.height) })
            drawPath(Path().apply { fillType = PathFillType.EvenOdd; addRect(androidx.compose.ui.geometry.Rect(Offset.Zero, this@Canvas.size)); addPath(sheet) }, Color.Black.copy(alpha = 0.45f))
            drawPath(sheet, outlineGreen, style = Stroke(2.5.dp.toPx(), join = StrokeJoin.Round))
        }
        corners.spots.forEachIndexed { i, spot ->
            Box(
                Modifier.graphicsLayer { translationX = spot.x * size.width - 24.dp.toPx(); translationY = spot.y * size.height - 24.dp.toPx() }.size(48.dp)
                    .pointerInput(i, size) {
                        detectDragGestures(onDragStart = { held = i }, onDragEnd = { held = -1 }, onDragCancel = { held = -1 }) { input, by ->
                            input.consume()
                            if (size.width == 0) return@detectDragGestures
                            val from = now.spots[i]
                            val moved = now.with(i, Spot((from.x + by.x / size.width).coerceIn(0f, 1f), (from.y + by.y / size.height).coerceIn(0f, 1f)))
                            if (moved.isUsable) change(moved)
                        }
                    }.semantics { contentDescription = t("scan_corner").replace("{n}", "${i + 1}") }.testTag("scan_corner_$i"),
                contentAlignment = Alignment.Center
            ) { Box(Modifier.size(24.dp).background(Color.White, CircleShape).border(4.dp, outlineGreen, CircleShape)) }
        }
        // The finger covers the corner, so it is shown bigger where the finger is not
        if (held >= 0) corners.spots[held].let { spot ->
            val atRight = spot.x < 0.5f
            Canvas(Modifier.align(if (atRight) Alignment.TopEnd else Alignment.TopStart).padding(8.dp).size(112.dp)) {
                val round = Path().apply { addOval(androidx.compose.ui.geometry.Rect(Offset.Zero, this@Canvas.size)) }
                drawPath(round, Color.Black)
                val scale = 2.5f * size.width / photo.width
                clipPath(round) {
                    val left = center.x - spot.x * photo.width * scale
                    val top = center.y - spot.y * photo.height * scale
                    drawImage(picture, dstOffset = androidx.compose.ui.unit.IntOffset(left.roundToInt(), top.roundToInt()), dstSize = IntSize((photo.width * scale).roundToInt(), (photo.height * scale).roundToInt()))
                    drawPath(outlineOf(corners.spots.map { Offset(left + it.x * photo.width * scale, top + it.y * photo.height * scale) }), outlineGreen, style = Stroke(2.dp.toPx()))
                }
                drawPath(round, Color.White, style = Stroke(3.dp.toPx()))
            }
        }
    }
}

@Composable
private fun PagesPage(work: ScanWork, page: Int, t: Words, isBusy: Boolean, onPage: (Int) -> Unit, onAdd: () -> Unit, onSave: () -> Unit) {
    val current = work.pages.getOrNull(page - 1) ?: return
    Column(Modifier.fillMaxSize()) {
        ChipRow(Modifier.tourSpot("scan_looks")) {
            Look.entries.forEach { look -> ChoiceChip(t("scan_look_${look.name.lowercase()}"), current.look == look, "scan_look_${look.name.lowercase()}") { if (!isBusy) work.pages[page - 1] = current.copy(look = look) } }
        }
        Box(Modifier.weight(1f).fillMaxWidth().consumeWindowInsets(WindowInsets.navigationBars)) {
            Paged(page, work.pages.size, showsButtons = work.pages.size > 1 && !isBusy, t, onPage) { Preview(work, current, page, hasButtons = work.pages.size > 1, t) }
            if (isBusy) Box(Modifier.fillMaxSize().background(MaterialTheme.colorScheme.background.copy(alpha = 0.7f)), contentAlignment = Alignment.Center) { Text(t("scan_wait"), style = MaterialTheme.typography.titleMedium) }
        }
        Row(Modifier.fillMaxWidth().navigationBarsPadding().padding(horizontal = 16.dp).padding(top = 8.dp, bottom = 16.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            val isFull = work.pages.size >= if (work.isCard) 2 else MAX_PAGES
            if (!isFull) OutlineButton(t(if (work.isCard) "scan_other_side" else "scan_add"), Icons.Default.AddAPhoto, "scan_add", Modifier.weight(1f).tourSpot("scan_add"), enabled = !isBusy, onClick = onAdd)
            PrimaryButton(t("scan_save"), Icons.Default.PictureAsPdf, "scan_save", Modifier.weight(1f).tourSpot("scan_save"), enabled = !isBusy, onClick = onSave)
        }
    }
}

@Composable
private fun Preview(work: ScanWork, page: ScanPage, number: Int, hasButtons: Boolean, t: Words) {
    // The last picture stays until the new one is ready, so changing the look does not blink
    var picture by remember(page.id) { mutableStateOf<Bitmap?>(null) }
    LaunchedEffect(page) { work.preview(page)?.let { picture = it } }
    val shown by animateFloatAsState(if (picture != null) 1f else 0f, tween(200), label = "page")
    Box(Modifier.fillMaxSize().padding(16.dp).padding(bottom = if (hasButtons) 72.dp else 0.dp), contentAlignment = Alignment.Center) {
        picture?.let {
            Image(
                it.asImageBitmap(), contentDescription = t("book_page").replace("{n}", "$number"), contentScale = ContentScale.Fit,
                modifier = Modifier.aspectRatio(it.width / it.height.toFloat()).graphicsLayer { alpha = shown }.softShadow(androidx.compose.ui.graphics.RectangleShape).testTag("scan_page")
            )
        }
    }
}

@Composable
private fun SavedPage(file: File, isDark: Boolean, page: Int, t: Words, openBook: (File) -> PageSource, onPage: (Int) -> Unit) {
    val book = remember(file) { runCatching { PdfBook(openBook(file)) }.getOrNull() }
    DisposableEffect(book) { onDispose { book?.close() } }
    if (book == null) { EmptyStudyPage(t("doc_failed"), Icons.Default.ErrorOutline); return }
    val zoom = remember(book) { PageZoom() }
    Paged(page, book.pageCount, showsButtons = book.pageCount > 1, t, onPage) {
        // A scan is a photo, so its colours stay as they are in the dark theme too
        PdfPageView(book, page, isDark = false, zoom, t("book_page").replace("{n}", "$page"), onTap = {}, onTurn = { onPage((page + it).coerceIn(1, book.pageCount)) }, modifier = Modifier.testTag("scan_saved"))
    }
}

@Composable
private fun SavedActions(file: File, page: Int, t: Words, onProblem: (String?) -> Unit, onRenamed: (File) -> Unit, onDeleted: () -> Unit) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    var isOpen by remember { mutableStateOf(false) }
    var asksDelete by remember { mutableStateOf(false) }
    var asksName by remember { mutableStateOf(false) }
    var picture by rememberSaveable { mutableIntStateOf(0) }
    val pictures by produceState(0 to 0, file) { value = withContext(Dispatchers.IO) { runCatching { file.readBytes().let { picturesIn(it).size to pageCountOf(it) } }.getOrDefault(0 to 0) } }

    fun put(uri: Uri?, bytes: () -> ByteArray) {
        if (uri == null) return
        scope.launch {
            val isDone = withContext(Dispatchers.IO) { runCatching { context.contentResolver.openOutputStream(uri, "wt")!!.use { it.write(bytes()) } }.isSuccess }
            onProblem(if (isDone) null else "scan_not_saved")
        }
    }
    val savePdf = rememberLauncherForActivityResult(ActivityResultContracts.CreateDocument("application/pdf")) { put(it) { file.readBytes() } }
    val savePicture = rememberLauncherForActivityResult(ActivityResultContracts.CreateDocument("image/jpeg")) { put(it) { picturesIn(file.readBytes())[picture] } }
    fun pictureAction(index: Int, label: String) = MenuAction(Icons.Default.Image, t(label), "scan_picture_$index") { picture = index; savePicture.launch("${file.nameWithoutExtension} ${index + 1}.jpg") }

    IconAction(Icons.Default.Share, t("scan_share"), Modifier.tourSpot("scan_share").testTag("scan_share")) { share(context, file) }
    Box {
        IconAction(Icons.Default.MoreVert, t("scan_more"), Modifier.testTag("scan_more")) { isOpen = true }
        // Both sides of a card share one page
        val isCard = pictures.first > pictures.second
        ContextMenu(isOpen, { isOpen = false }, listOfNotNull(
            MenuAction(Icons.Default.SaveAlt, t("scan_to_phone"), "scan_to_phone") { savePdf.launch(file.name) },
            if (isCard) pictureAction(0, "scan_front_picture") else if (page <= pictures.first) pictureAction(page - 1, "scan_picture") else null,
            if (isCard) pictureAction(1, "scan_back_picture") else null,
            MenuAction(Icons.Default.Edit, t("scan_rename"), "scan_rename") { asksName = true },
            MenuAction(Icons.Default.Delete, t("btn_delete"), "scan_delete", isDanger = true) { asksDelete = true }
        ))
    }
    if (asksName) NameDialog(t("scan_rename"), file.nameWithoutExtension, t, onDismiss = { asksName = false }) { asksName = false; onRenamed(Scans.rename(context, file, it)) }
    if (asksDelete) DangerDialog(t("scan_delete"), t("scan_delete_text"), t("btn_delete"), t("scan_keep"), onDanger = { asksDelete = false; file.delete(); onDeleted() }) { asksDelete = false }
}

private fun share(context: Context, file: File) {
    val uri = FileProvider.getUriForFile(context, "${context.packageName}.scans", file)
    val send = Intent(Intent.ACTION_SEND).setType("application/pdf").putExtra(Intent.EXTRA_STREAM, uri).addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
    send.clipData = ClipData.newRawUri(null, uri)
    // The scan is already in Temhiro
    context.startActivity(Intent.createChooser(send, null).putExtra(Intent.EXTRA_EXCLUDE_COMPONENTS, arrayOf(ComponentName(context, DocumentActivity::class.java))))
}
