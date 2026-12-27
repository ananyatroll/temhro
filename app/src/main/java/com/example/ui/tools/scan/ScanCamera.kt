package com.example.ui.tools.scan

import android.content.Context
import android.os.SystemClock
import android.util.Size
import android.view.MotionEvent
import androidx.camera.core.Camera
import androidx.camera.core.CameraSelector
import androidx.camera.core.FocusMeteringAction
import androidx.camera.core.ImageAnalysis
import androidx.camera.core.ImageCapture
import androidx.camera.core.ImageCaptureException
import androidx.camera.core.ImageProxy
import androidx.camera.core.Preview
import androidx.camera.core.resolutionselector.AspectRatioStrategy
import androidx.camera.core.resolutionselector.ResolutionSelector
import androidx.camera.core.resolutionselector.ResolutionStrategy
import androidx.camera.lifecycle.ProcessCameraProvider
import androidx.camera.lifecycle.awaitInstance
import androidx.camera.view.PreviewView
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.Stable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.viewinterop.AndroidView
import androidx.lifecycle.compose.LocalLifecycleOwner
import java.io.File
import java.util.concurrent.Executors
import kotlin.coroutines.resume
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.suspendCancellableCoroutine

/** What the page around the camera needs to know about it. */
@Stable
class Viewfinder(val isCard: Boolean) {
    /** The paper the camera sees at this moment. */
    var seen by mutableStateOf<Corners?>(null)
    /** Null until the camera is ready. Puts the photo in the file and says whether that worked. */
    var take by mutableStateOf<(suspend (File) -> Boolean)?>(null)
    /** Null when this phone has no lamp. */
    var setLight by mutableStateOf<((Boolean) -> Unit)?>(null)
    var hasFailed by mutableStateOf(false)
}

/** The real camera. Tapping makes that spot sharp. */
@Composable
fun CameraView(finder: Viewfinder, modifier: Modifier) {
    val context = LocalContext.current
    val owner = LocalLifecycleOwner.current
    val view = remember { PreviewView(context).apply { implementationMode = PreviewView.ImplementationMode.COMPATIBLE; scaleType = PreviewView.ScaleType.FIT_CENTER } }
    val looking = remember { Executors.newSingleThreadExecutor() }
    val held = remember { arrayOfNulls<ProcessCameraProvider>(1) }
    DisposableEffect(Unit) {
        onDispose {
            finder.take = null
            finder.setLight = null
            held[0]?.unbindAll()
            looking.shutdown()
        }
    }
    LaunchedEffect(finder) {
        try {
            val provider = ProcessCameraProvider.awaitInstance(context)
            held[0] = provider
            val selector = if (provider.hasCamera(CameraSelector.DEFAULT_BACK_CAMERA)) CameraSelector.DEFAULT_BACK_CAMERA else CameraSelector.DEFAULT_FRONT_CAMERA
            fun shape(size: Size?) = ResolutionSelector.Builder().setAspectRatioStrategy(AspectRatioStrategy.RATIO_4_3_FALLBACK_AUTO_STRATEGY)
                .apply { if (size != null) setResolutionStrategy(ResolutionStrategy(size, ResolutionStrategy.FALLBACK_RULE_CLOSEST_LOWER_THEN_HIGHER)) }.build()
            val preview = Preview.Builder().setResolutionSelector(shape(null)).build().apply { surfaceProvider = view.surfaceProvider }
            val capture = ImageCapture.Builder().setResolutionSelector(shape(Size(3264, 2448))).setCaptureMode(ImageCapture.CAPTURE_MODE_MAXIMIZE_QUALITY).setJpegQuality(92).build()
            val analysis = ImageAnalysis.Builder().setResolutionSelector(shape(Size(640, 480))).build()
            analysis.setAnalyzer(looking, PaperWatcher(finder))
            provider.unbindAll()
            val camera = provider.bindToLifecycle(owner, selector, preview, capture, analysis)
            view.sharpenOnTap(camera)
            if (camera.cameraInfo.hasFlashUnit()) finder.setLight = { camera.cameraControl.enableTorch(it) }
            finder.take = { file -> capture.into(file, context) }
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            finder.hasFailed = true
        }
    }
    AndroidView({ view }, modifier)
}

private fun PreviewView.sharpenOnTap(camera: Camera) = setOnTouchListener { touched, event ->
    if (event.action == MotionEvent.ACTION_UP) {
        camera.cameraControl.startFocusAndMetering(FocusMeteringAction.Builder(meteringPointFactory.createPoint(event.x, event.y)).build())
        touched.performClick()
    }
    true
}

private suspend fun ImageCapture.into(file: File, context: Context): Boolean = suspendCancellableCoroutine { waiting ->
    takePicture(ImageCapture.OutputFileOptions.Builder(file).build(), context.mainExecutor(), object : ImageCapture.OnImageSavedCallback {
        override fun onImageSaved(results: ImageCapture.OutputFileResults) { if (waiting.isActive) waiting.resume(true) }
        override fun onError(exception: ImageCaptureException) { if (waiting.isActive) waiting.resume(false) }
    })
}

private fun Context.mainExecutor() = androidx.core.content.ContextCompat.getMainExecutor(this)

/** Looks for the paper a few times a second and rests at least as long as it worked, so a slow phone stays cool. */
private class PaperWatcher(private val finder: Viewfinder) : ImageAnalysis.Analyzer {
    private var nextAt = 0L
    private var misses = 0

    override fun analyze(image: ImageProxy) = image.use {
        val start = SystemClock.elapsedRealtime()
        if (start < nextAt) return
        val plane = image.planes[0]
        val step = (maxOf(image.width, image.height) / 320).coerceAtLeast(1)
        val across = image.width / step
        val down = image.height / step
        val isTurned = image.imageInfo.rotationDegrees % 180 != 0
        val width = if (isTurned) down else across
        val height = if (isTurned) across else down
        val grey = ByteArray(width * height)
        for (y in 0 until down) for (x in 0 until across) {
            val value = plane.buffer.get(y * step * plane.rowStride + x * step * plane.pixelStride)
            val place = when (image.imageInfo.rotationDegrees) {
                90 -> x * width + (width - 1 - y)
                180 -> (height - 1 - y) * width + (width - 1 - x)
                270 -> (height - 1 - x) * width + y
                else -> y * width + x
            }
            grey[place] = value
        }
        val found = findPaper(grey, width, height, finder.isCard)
        misses = if (found == null) misses + 1 else 0
        // One blurred moment should not make the outline blink
        if (found != null || misses > 3) finder.seen = found
        val end = SystemClock.elapsedRealtime()
        nextAt = end + (end - start).coerceIn(120, 1_000)
    }
}
