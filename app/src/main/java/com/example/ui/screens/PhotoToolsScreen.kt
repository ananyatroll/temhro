package com.example.ui.screens

import androidx.compose.foundation.layout.offset
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectDragGesturesAfterLongPress
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.zIndex
import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.selection.toggleable
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.ui.StudyViewModel
import com.example.ui.TranslationManager
import com.example.ui.components.*
import com.example.ui.theme.*
import com.example.ui.tools.PhotoTools
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.io.File

/** The camera and gallery buttons. [onPhotos] gets upright copies; [onFailed] is called when a picture can't be opened. */
@Composable
private fun PhotoButtons(t: (String) -> String, many: Boolean, enabled: Boolean, onPhotos: (List<File>) -> Unit, onFailed: () -> Unit) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    // Kept while the camera app is in front, when Android may close this one
    var cameraFile by rememberSaveable { mutableStateOf("") }

    fun add(uris: List<Uri>) {
        if (uris.isEmpty()) return
        scope.launch {
            val photos = uris.mapNotNull { PhotoTools.import(context, it) }
            if (photos.size < uris.size) onFailed()
            if (photos.isNotEmpty()) onPhotos(photos)
        }
    }
    val camera = rememberLauncherForActivityResult(ActivityResultContracts.TakePicture()) { taken ->
        val file = File(cameraFile)
        if (taken) scope.launch { PhotoTools.makeUpright(file)?.let { onPhotos(listOf(it)) } ?: onFailed() } else file.delete()
    }
    val oneFromGallery = rememberLauncherForActivityResult(ActivityResultContracts.PickVisualMedia()) { add(listOfNotNull(it)) }
    val manyFromGallery = rememberLauncherForActivityResult(ActivityResultContracts.PickMultipleVisualMedia(20)) { add(it) }

    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        PrimaryButton(t("photo_camera"), Icons.Default.PhotoCamera, "photo_camera", Modifier.weight(1f), enabled) {
            val file = PhotoTools.newPhotoFile(context)
            cameraFile = file.path
            runCatching { camera.launch(PhotoTools.uriFor(context, file)) }.onFailure { onFailed() }
        }
        OutlineButton(t("photo_gallery"), Icons.Default.PhotoLibrary, "photo_gallery", Modifier.weight(1f), enabled) {
            val images = PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly)
            runCatching { if (many) manyFromGallery.launch(images) else oneFromGallery.launch(images) }.onFailure { onFailed() }
        }
    }
}

@Composable
private fun PhotoPreview(file: File, label: String, modifier: Modifier, clearer: Boolean = false) {
    val picture by produceState<androidx.compose.ui.graphics.ImageBitmap?>(null, file, clearer) {
        value = withContext(Dispatchers.IO) { PhotoTools.load(file, 500)?.let { if (clearer) PhotoTools.clearer(it) else it }?.asImageBitmap() }
    }
    Box(modifier.clip(ControlShape)) {
        picture?.let { Image(it, contentDescription = label, contentScale = ContentScale.Crop, modifier = Modifier.fillMaxSize()) }
    }
}

@Composable
private fun Problem(text: String) = Text(text, color = MaterialTheme.colorScheme.error, style = MaterialTheme.typography.bodyLarge, modifier = Modifier.testTag("photo_problem"))

@Composable
fun PhotoPdfScreen(viewModel: StudyViewModel, onBack: () -> Unit) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val lang by viewModel.currentLanguage.collectAsState()
    val name by viewModel.studentName.collectAsState()
    val progress by viewModel.userProgress.collectAsState()
    val photos by viewModel.pdfPhotos.collectAsState()
    var clearer by rememberSaveable { mutableStateOf(true) }
    var busy by remember { mutableStateOf(false) }
    var problem by remember { mutableStateOf("") }
    val list = rememberLazyListState()
    val haptics = LocalHapticFeedback.current
    var dragged by remember { mutableStateOf<File?>(null) }
    var dragY by remember { mutableFloatStateOf(0f) }
    var asked by remember { mutableStateOf<File?>(null) }
    fun t(key: String) = TranslationManager.get(key, lang)

    fun move(from: Int, to: Int) {
        val now = viewModel.pdfPhotos.value
        if (from in now.indices && to in now.indices) viewModel.pdfPhotos.value = now.toMutableList().apply { add(to, removeAt(from)) }
    }

    /** The other pages step aside as soon as the dragged one is over them. */
    fun drag(file: File, by: Float) {
        dragY += by
        val rows = list.layoutInfo.visibleItemsInfo
        val mine = rows.firstOrNull { it.key == file.path } ?: return
        val middle = mine.offset + dragY + mine.size / 2f
        val over = rows.firstOrNull { it.key != file.path && middle.toInt() in it.offset..(it.offset + it.size) } ?: return
        val pages = viewModel.pdfPhotos.value
        val to = pages.indexOfFirst { it.path == over.key }
        if (to < 0) return
        move(pages.indexOf(file), to)
        dragY += mine.offset - over.offset
        haptics.performHapticFeedback(HapticFeedbackType.TextHandleMove)
    }

    fun make(target: suspend () -> Unit) {
        busy = true
        problem = ""
        scope.launch {
            runCatching { target() }.onFailure {
                android.util.Log.e("PhotoPdf", "PDF not made", it)
                problem = "pdf_failed"
            }
            busy = false
        }
    }
    val saver = rememberLauncherForActivityResult(ActivityResultContracts.CreateDocument("application/pdf")) { uri ->
        if (uri != null) make {
            PhotoTools.makePdf(photos, clearer, checkNotNull(context.contentResolver.openOutputStream(uri)))
            viewModel.successMessage.value = "pdf_saved"
        }
    }

    Column(Modifier.fillMaxSize().studyPage().testTag("photo_pdf_screen")) {
        TopBar(
            t("tool_photo_pdf"), onBack, t("btn_back"),
            subtitle = personal(t("pdf_hint"), name)
        )
        LazyColumn(contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(16.dp), modifier = Modifier.weight(1f), state = list) {
            item { PhotoButtons(::t, many = true, enabled = !busy, onPhotos = { problem = ""; viewModel.pdfPhotos.value += it; if (it.isNotEmpty()) viewModel.confirm("done_photos") }) { problem = "photo_failed" } }
            if (problem.isNotEmpty()) item { Problem(t(problem)) }
            if (photos.isEmpty()) item { EmptyStudyPage(t("pdf_empty"), Icons.Default.PictureAsPdf) }
            else item {
                StudyCard {
                    Row(
                        Modifier.fillMaxWidth().toggleable(clearer, role = Role.Switch) { clearer = it }.testTag("pdf_clearer"),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(Modifier.weight(1f)) {
                            Text(t("pdf_clearer"), style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.SemiBold))
                            Text(t("pdf_clearer_note"), style = MaterialTheme.typography.bodyMedium, color = mutedText)
                        }
                        Switch(clearer, onCheckedChange = null, colors = SwitchDefaults.colors(checkedTrackColor = brandFill))
                    }
                }
            }
            if (photos.size > 1) item { Text(t("pdf_drag_hint"), style = MaterialTheme.typography.bodyMedium, color = mutedText) }
            itemsIndexed(photos, key = { _, file -> file.path }) { index, file ->
                val isDragged = dragged == file
                val lift by animateFloatAsState(if (isDragged) 1.03f else 1f, spring(0.6f), label = "lift")
                StudyCard(
                    (if (isDragged) Modifier.zIndex(1f) else Modifier.animateItem())
                        .graphicsLayer { translationY = if (isDragged) dragY else 0f; scaleX = lift; scaleY = lift }
                        .then(if (isDragged) Modifier.softShadow(CardShape).background(cardColor, CardShape) else Modifier)
                        .pointerInput(file, busy) {
                            if (!busy) detectDragGesturesAfterLongPress(
                                onDragStart = { dragged = file; dragY = 0f; haptics.performHapticFeedback(HapticFeedbackType.LongPress) },
                                onDragEnd = { dragged = null; dragY = 0f }, onDragCancel = { dragged = null; dragY = 0f }
                            ) { change, by -> change.consume(); drag(file, by.y) }
                        }.testTag("pdf_page_$index")
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        val label = t("pdf_page").replace("{n}", "${index + 1}")
                        PhotoPreview(file, label, Modifier.size(64.dp, 84.dp), clearer)
                        Text(label, style = MaterialTheme.typography.bodyLarge, modifier = Modifier.weight(1f).padding(start = 16.dp))
                        Icon(Icons.Default.DragHandle, contentDescription = null, tint = mutedText)
                        IconAction(Icons.Default.MoreVert, t("more_actions"), modifier = Modifier.testTag("pdf_more_$index"), enabled = !busy) { asked = file }
                    }
                }
            }
        }
        if (photos.isNotEmpty()) {
            if (busy) LinearProgressIndicator(Modifier.fillMaxWidth(), color = EmeraldPrimary, trackColor = lineColor)
            Row(Modifier.padding(16.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlineButton(t("btn_share"), Icons.Default.Share, "pdf_share", Modifier.weight(1f), !busy) {
                    make {
                        val file = File(context.cacheDir, "Temhiro.pdf")
                        PhotoTools.makePdf(photos, clearer, file.outputStream())
                        PhotoTools.share(context, file, "application/pdf")
                    }
                }
                PrimaryButton(t("pdf_save"), Icons.Default.Download, "pdf_save", Modifier.weight(1f), !busy) {
                    runCatching { saver.launch("Temhiro.pdf") }.onFailure { problem = "pdf_failed" }
                }
            }
        }
    }
    asked?.let { file ->
        val index = photos.indexOf(file)
        ActionSheet(
            t("pdf_page").replace("{n}", "${index + 1}"), t("btn_cancel"),
            listOfNotNull(
                MenuAction(Icons.Default.ArrowUpward, t("pdf_up"), "pdf_up_$index") { move(index, index - 1) }.takeIf { index > 0 },
                MenuAction(Icons.Default.ArrowDownward, t("pdf_down"), "pdf_down_$index") { move(index, index + 1) }.takeIf { index < photos.lastIndex },
                MenuAction(Icons.Default.DeleteOutline, t("btn_delete"), "pdf_delete_$index", isDanger = true) { viewModel.removePdfPhoto(file) }
            )
        ) { asked = null }
    }
}

@Composable
fun PhotoTextScreen(viewModel: StudyViewModel, onBack: () -> Unit) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val clipboard = LocalClipboardManager.current
    val lang by viewModel.currentLanguage.collectAsState()
    val name by viewModel.studentName.collectAsState()
    val progress by viewModel.userProgress.collectAsState()
    val saved by viewModel.savedTexts.collectAsState()
    var text by rememberSaveable { mutableStateOf("") }
    var busy by remember { mutableStateOf(false) }
    var problem by remember { mutableStateOf("") }
    fun t(key: String) = TranslationManager.get(key, lang)

    fun read(file: File) {
        busy = true
        problem = ""
        scope.launch {
            runCatching { PhotoTools.readText(file) }
                .onSuccess { if (it.isEmpty()) problem = "text_none" else text = it }
                .onFailure {
                    android.util.Log.e("PhotoText", "Text not read", it)
                    problem = "text_failed"
                }
            file.delete()
            busy = false
        }
    }

    Column(Modifier.fillMaxSize().studyPage().testTag("photo_text_screen")) {
        TopBar(
            t("tool_photo_text"), onBack, t("btn_back"),
            subtitle = personal(t("text_hint"), name)
        )
        LazyColumn(contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(16.dp), modifier = Modifier.fillMaxSize().imePadding()) {
            item { PhotoButtons(::t, many = false, enabled = !busy, onPhotos = { read(it.first()) }) { problem = "photo_failed" } }
            item { Text(t("text_letters"), style = MaterialTheme.typography.bodyMedium, color = mutedText) }
            if (problem.isNotEmpty()) item { Problem(t(problem)) }
            if (busy) item { TextSkeleton(lines = 6, dark = isDarkSurface) }
            else if (text.isNotEmpty()) item {
                StudyCard {
                    TextInput(text, { text = it }, t("text_result"), "text_result", singleLine = false)
                    Row(Modifier.fillMaxWidth().padding(top = 8.dp), horizontalArrangement = Arrangement.spacedBy(4.dp), verticalAlignment = Alignment.CenterVertically) {
                        IconAction(Icons.Default.ContentCopy, t("btn_copy"), modifier = Modifier.testTag("text_copy")) { clipboard.setText(AnnotatedString(text)); viewModel.confirm("text_copied") }
                        IconAction(Icons.Default.Share, t("btn_share")) { runCatching { PhotoTools.shareText(context, text) } }
                        IconAction(Icons.Default.Close, t("btn_clear"), modifier = Modifier.testTag("text_clear")) { text = "" }
                        Spacer(Modifier.weight(1f))
                        PrimaryButton(t("text_save"), null, "text_save") {
                            viewModel.saveText(text.lineSequence().first { it.isNotBlank() }.trim().take(60), text)
                            viewModel.successMessage.value = "text_saved"
                            text = ""
                        }
                    }
                }
            }
            if (saved.isNotEmpty()) item { SectionHeading(t("text_saved_title"), Modifier.padding(top = 8.dp)) }
            else if (text.isEmpty() && !busy) item { EmptyStudyPage(t("text_empty"), Icons.Default.TextSnippet) }
            items(saved, key = { it.id }) { document ->
                StudyCard(Modifier.animateItem()) {
                    Text(document.title, style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.SemiBold), maxLines = 1, overflow = TextOverflow.Ellipsis)
                    Text(document.extractedText, style = MaterialTheme.typography.bodyMedium, color = mutedText, maxLines = 3, overflow = TextOverflow.Ellipsis)
                    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                        IconAction(Icons.Default.DeleteOutline, t("btn_delete"), modifier = Modifier.offset(x = (-12).dp), tint = mutedText) { viewModel.deleteSavedText(document) }
                        TextButton(onClick = { text = document.extractedText }, modifier = Modifier.testTag("text_open")) { Text(t("btn_open"), color = accentText, fontWeight = FontWeight.Bold) }
                    }
                }
            }
        }
    }
}
