package com.example.ui

import android.content.Context
import android.media.AudioAttributes
import android.media.SoundPool
import android.os.Build
import android.view.HapticFeedbackConstants
import android.view.View
import com.example.R
import kotlin.concurrent.thread

/** What the student hears and feels at the moments that matter. A phone on silent stays silent. */
enum class Effect(val sound: Int?, val volume: Float = 1f) {
    Tap(null), Right(R.raw.sound_right), Wrong(R.raw.sound_wrong), Done(R.raw.sound_done), Streak(R.raw.sound_streak), Unlock(R.raw.sound_unlock), Flip(R.raw.sound_flip, 0.8f)
}

object Effects {
    @Volatile var hasSound = true
    @Volatile var hasTouch = true

    private var pool: SoundPool? = null
    private val sounds = java.util.concurrent.ConcurrentHashMap<Effect, Int>()

    /** Loads the sounds beside the start of the app, so that the first one comes without a wait. */
    fun prepare(context: Context) {
        val prefs = context.getSharedPreferences("offline_study_local_cache", Context.MODE_PRIVATE)
        hasSound = prefs.getBoolean("effects_sound", true)
        hasTouch = prefs.getBoolean("effects_touch", true)
        if (pool != null) return
        val app = context.applicationContext
        val made = SoundPool.Builder().setMaxStreams(3).setAudioAttributes(
            AudioAttributes.Builder().setUsage(AudioAttributes.USAGE_ASSISTANCE_SONIFICATION).setContentType(AudioAttributes.CONTENT_TYPE_SONIFICATION).build()
        ).build()
        pool = made
        thread(name = "sounds") {
            Effect.entries.forEach { effect -> effect.sound?.let { file -> runCatching { sounds[effect] = made.load(app, file, 1) } } }
        }
    }

    fun play(view: View, effect: Effect) {
        if (hasSound) sounds[effect]?.let { pool?.play(it, effect.volume, effect.volume, 1, 0, 1f) }
        if (hasTouch) touch(view, effect)
    }

    private fun touch(view: View, effect: Effect) {
        val isNew = Build.VERSION.SDK_INT >= Build.VERSION_CODES.R
        when (effect) {
            Effect.Tap, Effect.Flip -> view.performHapticFeedback(HapticFeedbackConstants.CONTEXT_CLICK)
            Effect.Right, Effect.Done -> view.performHapticFeedback(if (isNew) HapticFeedbackConstants.CONFIRM else HapticFeedbackConstants.VIRTUAL_KEY)
            Effect.Wrong -> view.performHapticFeedback(if (isNew) HapticFeedbackConstants.REJECT else HapticFeedbackConstants.LONG_PRESS)
            // Two beats, the second with the highest note
            Effect.Streak, Effect.Unlock -> {
                view.performHapticFeedback(HapticFeedbackConstants.LONG_PRESS)
                view.postDelayed({ view.performHapticFeedback(if (isNew) HapticFeedbackConstants.CONFIRM else HapticFeedbackConstants.LONG_PRESS) }, 330)
            }
        }
    }
}
