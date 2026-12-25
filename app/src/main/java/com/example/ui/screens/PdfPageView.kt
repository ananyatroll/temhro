package com.example.ui.screens

import android.graphics.Bitmap
import android.graphics.Matrix
import android.graphics.pdf.PdfRenderer
import android.os.ParcelFileDescriptor
import android.util.LruCache
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.AnimationState
import androidx.compose.animation.core.AnimationVector2D
import androidx.compose.animation.core.VectorConverter
import androidx.compose.animation.core.animateDecay
import androidx.compose.animation.core.exponentialDecay
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.awaitEachGesture
import androidx.compose.foundation.gestures.awaitFirstDown
import androidx.compose.foundation.gestures.calculateCentroid
import androidx.compose.foundation.gestures.calculatePan
import androidx.compose.foundation.gestures.calculateZoom
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clipToBounds
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.ColorMatrix
import androidx.compose.ui.graphics.FilterQuality
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.input.pointer.util.VelocityTracker
import androidx.compose.ui.input.pointer.util.addPointerInputChange
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.onClick
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.IntSize
import androidx.compose.ui.unit.dp
import com.example.ui.components.TextSkeleton
import com.example.ui.theme.ReaderBgDark
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import kotlinx.coroutines.withContext
import java.io.File
import kotlin.math.abs
import kotlin.math.roundToInt

/** What draws the pages of a book. Pages start at 1. */
interface PageSource {
    val pageCount: Int
    fun widthOf(page: Int): Int
    fun heightOf(page: Int): Int
    fun draw(page: Int, onto: Bitmap, matrix: Matrix)
    fun close()
}

class PdfFile(file: File) : PageSource {
    private val source = ParcelFileDescriptor.open(file, ParcelFileDescriptor.MODE_READ_ONLY)
    private val renderer = try { PdfRenderer(source) } catch (e: Exception) { source.close(); throw e }

    override val pageCount = renderer.pageCount
    override fun widthOf(page: Int) = renderer.openPage(page - 1).use { it.width }
    override fun heightOf(page: Int) = renderer.openPage(page - 1).use { it.height }
    override fun draw(page: Int, onto: Bitmap, matrix: Matrix) = renderer.openPage(page - 1).use { it.render(onto, null, matrix, PdfRenderer.Page.RENDER_MODE_FOR_DISPLAY) }
    override fun close() = renderer.close()
}

/** A book that stays open while it is read. Android draws one page at a time, so the calls wait for each other. */
class PdfBook(private val source: PageSource) {
    private val lock = Mutex()
    private var isClosed = false
    private val pages = LruCache<Pair<Int, Int>, Bitmap>(3)

    val pageCount = source.pageCount

    fun ready(page: Int, width: Int): Bitmap? = pages.get(page to width)

    /** The whole page, as sharp as the screen is wide. */
    suspend fun wholePage(page: Int, width: Int): Bitmap? =
        ready(page, width) ?: draw(page, width) { scale -> Rect(0f, 0f, width.toFloat(), source.heightOf(page) * scale) }?.also { pages.put(page to width, it) }

    /** Only [area] of a page that is [width] pixels wide. This keeps the letters sharp however far the student zooms in. */
    suspend fun part(page: Int, width: Int, area: Rect): Bitmap? = draw(page, width) { area }

    private suspend fun draw(page: Int, width: Int, area: (scale: Float) -> Rect): Bitmap? = withContext(Dispatchers.IO) {
        lock.withLock {
            if (isClosed) return@withLock null
            try {
                val scale = width.toFloat() / source.widthOf(page)
                val seen = area(scale)
                val bitmap = Bitmap.createBitmap(seen.width.roundToInt().coerceAtLeast(1), seen.height.roundToInt().coerceAtLeast(1), Bitmap.Config.ARGB_8888)
                bitmap.eraseColor(android.graphics.Color.WHITE)
                source.draw(page, bitmap, Matrix().apply { setScale(scale, scale); postTranslate(-seen.left, -seen.top) })
                bitmap
            } catch (e: Exception) {
                null
            } catch (e: OutOfMemoryError) {
                pages.evictAll()
                null
            }
        }
    }

    fun close() {
        CoroutineScope(Dispatchers.IO).launch {
            lock.withLock {
                isClosed = true
                source.close()
            }
        }
    }
}

/** Where the student has zoomed to. The page can never be pushed off the screen. */
class PageZoom {
    var scale by mutableFloatStateOf(1f)
        private set
    var offset by mutableStateOf(Offset.Zero)
        private set
    var view by mutableStateOf(IntSize.Zero)
    var shape by mutableFloatStateOf(1.4f) // height of the page for a width of 1

    val isZoomed get() = scale > 1.02f

    fun moveTo(newScale: Float, newOffset: Offset) {
        scale = newScale.coerceIn(1f, MAX_ZOOM)
        val width = view.width * scale
        val height = view.width * shape * scale
        offset = Offset(
            newOffset.x.coerceIn(view.width - width, 0f),
            if (height <= view.height) (view.height - height) / 2 else newOffset.y.coerceIn(view.height - height, 0f)
        )
    }

    /** The spot under [point] stays under the finger. */
    fun zoomAt(point: Offset, newScale: Float, pan: Offset = Offset.Zero) {
        val target = newScale.coerceIn(1f, MAX_ZOOM)
        moveTo(target, point - (point - offset) * (target / scale) + pan)
    }

    suspend fun toggleAt(point: Offset) {
        val from = scale
        val to = if (isZoomed) 1f else 2.5f
        Animatable(0f).animateTo(1f, tween(240)) { zoomAt(point, from + (to - from) * value) }
    }

    fun reset() = moveTo(1f, Offset.Zero)

    companion object {
        const val MAX_ZOOM = 6f
    }
}

private class SharpPart(val bitmap: Bitmap, val place: Rect)

/** White paper turns into the dark page of the notes reader, black ink turns light, and other colours keep their hue. */
private val darkPaper: ColorFilter = run {
    val ink = Color(0xFFE2E8F0)
    fun row(paper: Float, ink: Float, r: Float, g: Float, b: Float): List<Float> {
        val span = ink - paper
        return listOf(-span * r, -span * g, -span * b, 0f, 255f * ink)
    }
    ColorFilter.colorMatrix(ColorMatrix((
        row(ReaderBgDark.red, ink.red, -0.574f, 1.43f, 0.144f) +
            row(ReaderBgDark.green, ink.green, 0.426f, 0.43f, 0.144f) +
            row(ReaderBgDark.blue, ink.blue, 0.426f, 1.43f, -0.856f) +
            listOf(0f, 0f, 0f, 1f, 0f)
        ).toFloatArray()))
}

/** One page over the full width. Two fingers or a double tap zoom into the touched spot, a swipe turns the page. */
@Composable
fun PdfPageView(book: PdfBook, page: Int, isDark: Boolean, zoom: PageZoom, label: String, onTap: () -> Unit, onTurn: (Int) -> Unit, modifier: Modifier = Modifier) {
    val scope = rememberCoroutineScope()
    val tap by rememberUpdatedState(onTap)
    val turn by rememberUpdatedState(onTurn)
    val glide = remember { arrayOfNulls<Job>(1) }
    val width = zoom.view.width
    val sharpWidth = width.coerceIn(1, 2160)
    var whole by remember(book, page) { mutableStateOf(book.ready(page, sharpWidth)) }
    var part by remember(book, page) { mutableStateOf<SharpPart?>(null) }

    LaunchedEffect(book, page, width) {
        if (width == 0) return@LaunchedEffect
        whole = book.wholePage(page, sharpWidth) ?: book.wholePage(page, sharpWidth) // when the memory was full, it is empty now
        // The next page is drawn ahead, so turning is instant
        for (near in listOf(page + 1, page - 1)) if (near in 1..book.pageCount) book.wholePage(near, sharpWidth)
    }
    LaunchedEffect(page, whole, zoom.view) {
        whole?.let { zoom.shape = it.height.toFloat() / it.width }
        zoom.moveTo(zoom.scale, zoom.offset)
    }
    LaunchedEffect(page) {
        glide[0]?.cancel()
        zoom.reset()
    }
    LaunchedEffect(book, page, zoom.view) {
        snapshotFlow { zoom.scale to zoom.offset }.collectLatest { (scale, offset) ->
            if (!zoom.isZoomed) {
                part = null
                return@collectLatest
            }
            delay(120) // the fingers have to stand still first
            val pageWidth = zoom.view.width * scale
            val seen = Rect(
                -offset.x, (-offset.y).coerceAtLeast(0f),
                -offset.x + zoom.view.width, (-offset.y + zoom.view.height).coerceAtMost(pageWidth * zoom.shape)
            )
            if (seen.width < 1f || seen.height < 1f) return@collectLatest
            book.part(page, pageWidth.roundToInt(), seen)?.let { part = SharpPart(it, Rect(seen.left / scale, seen.top / scale, seen.right / scale, seen.bottom / scale)) }
        }
    }

    Box(
        modifier
            .fillMaxSize()
            .clipToBounds()
            .onSizeChanged { zoom.view = it }
            .semantics {
                contentDescription = label
                onClick { tap(); true }
            }
            .testTag("book_page_view")
            .pointerInput(book, page) {
                awaitEachGesture {
                    val down = awaitFirstDown(requireUnconsumed = false)
                    glide[0]?.cancel()
                    val speed = VelocityTracker()
                    speed.addPointerInputChange(down)
                    var moved = Offset.Zero
                    var isMoving = false
                    var hadTwoFingers = false
                    while (true) {
                        val event = awaitPointerEvent()
                        val fingers = event.changes.count { it.pressed }
                        if (fingers == 0) break
                        if (fingers > 1) hadTwoFingers = true
                        event.changes.firstOrNull { it.id == down.id }?.let(speed::addPointerInputChange)
                        val pan = event.calculatePan()
                        moved += pan
                        if (hadTwoFingers || moved.getDistance() > viewConfiguration.touchSlop) isMoving = true
                        if (isMoving) {
                            val middle = event.calculateCentroid(useCurrent = false)
                            if (middle != Offset.Unspecified) zoom.zoomAt(middle, zoom.scale * event.calculateZoom(), pan)
                            event.changes.forEach { it.consume() }
                        }
                    }
                    if (!isMoving || hadTwoFingers) return@awaitEachGesture
                    if (!zoom.isZoomed && abs(moved.x) > 56.dp.toPx() && abs(moved.x) > abs(moved.y) * 1.5f) {
                        turn(if (moved.x < 0) 1 else -1)
                    } else {
                        val velocity = speed.calculateVelocity()
                        glide[0] = scope.launch {
                            AnimationState(Offset.VectorConverter, zoom.offset, AnimationVector2D(velocity.x, velocity.y)).animateDecay(exponentialDecay(1.5f)) { zoom.moveTo(zoom.scale, value) }
                        }
                    }
                }
            }
            .pointerInput(book, page) { detectTapGestures(onDoubleTap = { point -> glide[0] = scope.launch { zoom.toggleAt(point) } }, onTap = { tap() }) },
        contentAlignment = Alignment.Center
    ) {
        val shown = whole
        if (shown == null) {
            TextSkeleton(lines = 18, modifier = Modifier.background(if (isDark) ReaderBgDark else Color.White).padding(24.dp), dark = isDark)
        } else Canvas(Modifier.fillMaxSize()) {
            val filter = if (isDark) darkPaper else null
            fun put(bitmap: Bitmap, place: Rect) = drawImage(
                bitmap.asImageBitmap(),
                dstOffset = IntOffset((zoom.offset.x + place.left * zoom.scale).roundToInt(), (zoom.offset.y + place.top * zoom.scale).roundToInt()),
                dstSize = IntSize((place.width * zoom.scale).roundToInt(), (place.height * zoom.scale).roundToInt()),
                colorFilter = filter, filterQuality = FilterQuality.High
            )
            put(shown, Rect(0f, 0f, size.width, size.width * shown.height / shown.width))
            part?.let { put(it.bitmap, it.place) }
        }
    }
}
