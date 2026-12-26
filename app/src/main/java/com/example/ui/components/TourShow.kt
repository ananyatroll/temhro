package com.example.ui.components

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.setValue
import androidx.compose.ui.geometry.Offset
import com.example.ui.StudyViewModel
import kotlinx.coroutines.delay

/** Where the colours of the tour roll out from, because no finger touched the screen. */
internal var tourWaveStart: Offset? = null
    private set

/**
 * While the tour is at [id], the page shows by itself what the thing does. The student may go on at any moment, which stops
 * [steps], so whatever they change for the show has to be put back in a finally.
 */
@Composable
fun TourPlay(stop: String?, id: String, steps: suspend () -> Unit) {
    val show by rememberUpdatedState(steps)
    LaunchedEffect(stop == id) {
        if (stop != id) return@LaunchedEffect
        delay(1_000) // the light and the words come first
        try {
            tourWaveStart = spotBounds(id)?.center
            show()
        } finally {
            tourWaveStart = null
        }
    }
}

/** Glides over [stops] and rests a moment at each. */
suspend fun glide(stops: List<Float>, onMove: (Float) -> Unit) {
    val place = Animatable(stops.first())
    for (stop in stops.drop(1)) {
        place.animateTo(stop, tween(1_100, easing = FastOutSlowInEasing)) { onMove(value) }
        delay(450)
    }
}

/** True for a moment: the button [id] looks used, and nothing is saved. */
@Composable
fun tourTries(stop: String?, id: String): Boolean {
    var isOn by remember { mutableStateOf(false) }
    TourPlay(stop, id) {
        try {
            isOn = true
            delay(1_600)
        } finally {
            isOn = false
        }
    }
    return isOn
}

/** The app changes between light and dark and back, without saving it. */
@Composable
fun TourTheme(stop: String?, id: String, viewModel: StudyViewModel) {
    val wave = LocalThemeWave.current
    TourPlay(stop, id) {
        val own = viewModel.isDarkTheme.value
        var isOn = true // the wave makes the change a little later, when the student may have gone on
        try {
            for (isDark in listOf(!own, own)) {
                wave { if (isOn) viewModel.isDarkTheme.value = isDark }
                delay(2_200)
            }
        } finally {
            isOn = false
            viewModel.isDarkTheme.value = own
        }
    }
}
