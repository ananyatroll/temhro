package com.example.ui.screens

import android.annotation.SuppressLint
import android.graphics.Color
import android.view.GestureDetector
import android.view.MotionEvent
import android.view.ViewGroup
import android.webkit.RenderProcessGoneDetail
import android.webkit.WebChromeClient
import android.webkit.WebResourceRequest
import android.webkit.WebResourceResponse
import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.viewinterop.AndroidView
import com.example.ui.tools.docs.DocKind
import java.io.ByteArrayInputStream
import java.io.File
import java.io.InputStream
import kotlin.math.abs

private const val PLACE = "https://reader.invalid/"

// Nothing in a document can run, and nothing can reach the internet
private const val RULES = "default-src 'none'; script-src https://reader.invalid; connect-src https://reader.invalid; style-src 'unsafe-inline' blob: data:; img-src data: blob:; font-src data: blob:"

/** How far the page is zoomed in, and which one is asked for. 1 is the whole width of the paper. */
class DrawnZoom {
    internal var view: WebView? = null
    private var first = 0f
    var scale by mutableFloatStateOf(1f)
        private set
    val isZoomed get() = scale > 1.05f

    internal fun changed(from: Float, to: Float) {
        if (first == 0f) first = from
        scale = to / first
    }

    fun toggle() {
        view?.zoomBy(if (isZoomed) (1 / scale).coerceIn(0.02f, 1f) else 2.5f)
    }

    fun show(page: Int) {
        if (isZoomed) toggle()
        view?.evaluateJavascript("show($page)", null)
    }
}

/** Taps and swipes as on a PDF page. Moving around in a page that is made bigger stays with the browser. */
private class PageTouch(private val zoom: DrawnZoom, private val far: Float, private val onTap: () -> Unit, private val onTurn: (Int) -> Unit) : GestureDetector.SimpleOnGestureListener() {
    var hadTwoFingers = false

    override fun onSingleTapConfirmed(e: MotionEvent): Boolean { onTap(); return false }

    override fun onDoubleTap(e: MotionEvent): Boolean { zoom.toggle(); return false }

    override fun onFling(e1: MotionEvent?, e2: MotionEvent, velocityX: Float, velocityY: Float): Boolean {
        val across = e2.x - (e1?.x ?: return false)
        if (!zoom.isZoomed && !hadTwoFingers && abs(across) > far && abs(across) > abs(e2.y - e1.y) * 1.5f) onTurn(if (across < 0) 1 else -1)
        return false
    }
}

/** Draws a Word or PowerPoint file as it was made, with the page in assets/reader. That page is built in tools/reader. */
@SuppressLint("SetJavaScriptEnabled", "ClickableViewAccessibility") // only the scripts of the app itself, see RULES. The buttons do all that the touches do
@Composable
fun DrawnPages(file: File, kind: DocKind, isDark: Boolean, zoom: DrawnZoom, onDone: (pages: Int) -> Unit, onTap: () -> Unit, onTurn: (Int) -> Unit, modifier: Modifier = Modifier) {
    val done by rememberUpdatedState(onDone)
    val tap by rememberUpdatedState(onTap)
    val turn by rememberUpdatedState(onTurn)
    AndroidView(
        modifier = modifier,
        factory = { context ->
            WebView(context).apply {
                layoutParams = ViewGroup.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT)
                setBackgroundColor(Color.TRANSPARENT)
                settings.apply {
                    javaScriptEnabled = true
                    allowFileAccess = false
                    allowContentAccess = false
                    useWideViewPort = true // the page says itself that it is as wide as the phone
                    setSupportZoom(true)
                    builtInZoomControls = true
                    displayZoomControls = false
                    textZoom = 100 // bigger letters would push the words off the slides
                    minimumFontSize = 1 // the paper is laid out in full size and made smaller afterwards
                    minimumLogicalFontSize = 1
                }
                webChromeClient = object : WebChromeClient() {
                    override fun onReceivedTitle(view: WebView, title: String?) {
                        if (title == "failed") done(0)
                        else if (title?.startsWith("ready ") == true) done(title.substringAfter(' ').toIntOrNull() ?: 0)
                    }
                }
                webViewClient = object : WebViewClient() {
                    override fun shouldOverrideUrlLoading(view: WebView, request: WebResourceRequest) = true

                    override fun shouldInterceptRequest(view: WebView, request: WebResourceRequest): WebResourceResponse {
                        val name = request.url.path.orEmpty().removePrefix("/")
                        return try {
                            check(request.url.host == "reader.invalid")
                            when (name) {
                                "file" -> answer("application/octet-stream", file.inputStream())
                                "index.html", "start.js", "word.js", "slides.js", "rtf.js" -> answer(if (name.endsWith("html")) "text/html" else "text/javascript", context.assets.open("reader/$name"))
                                else -> nothing()
                            }
                        } catch (e: Exception) {
                            nothing()
                        }
                    }

                    override fun onPageFinished(view: WebView, url: String?) {
                        // Without a title nothing has started: the browser part of this phone is too old for the script
                        view.evaluateJavascript("document.title") { if (it == null || it == "\"\"" || it == "null") done(0) }
                    }

                    override fun onScaleChanged(view: WebView, oldScale: Float, newScale: Float) {
                        zoom.changed(oldScale, newScale)
                    }

                    // Too much for the memory: only the document closes, not the app
                    override fun onRenderProcessGone(view: WebView, detail: RenderProcessGoneDetail): Boolean {
                        done(0)
                        return true
                    }
                }
                zoom.view = this
                isHorizontalScrollBarEnabled = false
                val touch = PageTouch(zoom, 56 * resources.displayMetrics.density, { tap() }, { turn(it) })
                val gestures = GestureDetector(context, touch)
                setOnTouchListener { _, event ->
                    if (event.actionMasked == MotionEvent.ACTION_DOWN) touch.hadTwoFingers = false
                    if (event.pointerCount > 1) touch.hadTwoFingers = true
                    gestures.onTouchEvent(event)
                    false
                }
                val script = when (kind) { DocKind.Slides, DocKind.OldSlides -> "slides"; DocKind.RichText -> "rtf"; else -> "word" }
                loadUrl("${PLACE}index.html?kind=${kind.page}&script=$script&dark=${if (isDark) 1 else 0}")
            }
        },
        onRelease = { zoom.view = null; it.destroy() }
    )
}

private fun answer(type: String, data: InputStream) = WebResourceResponse(type, "utf-8", 200, "OK", mapOf("Content-Security-Policy" to RULES, "Cache-Control" to "no-store"), data)

private fun nothing() = WebResourceResponse("text/plain", "utf-8", 404, "Not Found", emptyMap(), ByteArrayInputStream(ByteArray(0)))
