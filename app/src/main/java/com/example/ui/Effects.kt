package com.example.ui

import android.content.Context
import android.media.AudioAttributes
import android.media.AudioManager
import android.media.SoundPool
import android.os.Build
import android.os.VibrationAttributes
import android.os.VibrationEffect
import android.os.VibrationEffect.Composition.PRIMITIVE_CLICK
import android.os.VibrationEffect.Composition.PRIMITIVE_TICK
import android.os.Vibrator
import android.os.VibratorManager
import android.view.View
import androidx.annotation.RequiresApi
import com.example.R
import kotlin.concurrent.thread

/** One beat in the hand: when it starts after the one before, and how strong it is (0 to 1). */
class Beat(val pauseMs: Int, val strength: Float)

/** What the student hears and feels at the moments that matter. A phone on silent stays silent. */
enum class Effect(val sound: Int?, val volume: Float, vararg val beats: Beat) {
    Tick(null, 0f, Beat(0, 0.3f)),
    Tap(null, 0f, Beat(0, 0.6f)),
    Hold(null, 0f, Beat(0, 1f)),
    Flip(R.raw.sound_flip, 0.8f, Beat(0, 0.5f)),
    Right(R.raw.sound_right, 1f, Beat(0, 0.5f), Beat(90, 1f)),
    Wrong(R.raw.sound_wrong, 1f, Beat(0, 1f), Beat(70, 1f), Beat(70, 1f)),
    Done(R.raw.sound_done, 1f, Beat(0, 0.6f), Beat(100, 1f)),
    Streak(R.raw.sound_streak, 1f, Beat(0, 0.6f), Beat(110, 0.8f), Beat(110, 1f)),
    Unlock(R.raw.sound_unlock, 1f, Beat(0, 0.6f), Beat(110, 0.8f), Beat(110, 1f)),

    /** A package or the free trial was opened. The two beats fall on the two notes. */
    Paid(R.raw.sound_paid, 1f, Beat(0, 0.8f), Beat(110, 1f))
}

object Effects {
    @Volatile var hasSound = true
    @Volatile var hasTouch = true

    private var pool: SoundPool? = null
    private var paidPool: SoundPool? = null
    private val sounds = java.util.concurrent.ConcurrentHashMap<Effect, Int>()

    /** Loads the sounds beside the start of the app, so that the first one comes without a wait. */
    fun prepare(context: Context) {
        val prefs = context.getSharedPreferences("offline_study_local_cache", Context.MODE_PRIVATE)
        hasSound = prefs.getBoolean("effects_sound", true)
        hasTouch = prefs.getBoolean("effects_touch", true)
        if (pool != null) return
        val app = context.applicationContext
        val small = poolFor(AudioAttributes.USAGE_ASSISTANCE_SONIFICATION)
        // The volume of small sounds is off on many phones. This one has to be heard, so it follows the volume of music.
        val paid = poolFor(AudioAttributes.USAGE_MEDIA)
        pool = small
        paidPool = paid
        thread(name = "sounds") {
            Effect.entries.forEach { effect ->
                effect.sound?.let { file -> runCatching { sounds[effect] = (if (effect == Effect.Paid) paid else small).load(app, file, 1) } }
            }
        }
    }

    private fun poolFor(usage: Int) = SoundPool.Builder().setMaxStreams(3).setAudioAttributes(
        AudioAttributes.Builder().setUsage(usage).setContentType(AudioAttributes.CONTENT_TYPE_SONIFICATION).build()
    ).build()

    fun play(view: View, effect: Effect) {
        if (hasSound) sounds[effect]?.let { sound ->
            if (effect != Effect.Paid) pool?.play(sound, effect.volume, effect.volume, 1, 0, 1f)
            else if (!isSilenced(view.context)) paidPool?.play(sound, effect.volume, effect.volume, 1, 0, 1f)
        }
        // A phone maker's own vibration service may refuse; the app goes on without it
        if (hasTouch) runCatching { vibrate(view.context, effect) }
    }

    private fun isSilenced(context: Context) =
        (context.getSystemService(Context.AUDIO_SERVICE) as? AudioManager)?.ringerMode != AudioManager.RINGER_MODE_NORMAL

    // The ready-made button vibration of Android is missing or hardly felt on many phones, so the motor is asked directly.
    private fun vibrate(context: Context, effect: Effect) {
        val motor = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) context.getSystemService(VibratorManager::class.java).defaultVibrator
        else @Suppress("DEPRECATION") (context.getSystemService(Context.VIBRATOR_SERVICE) as Vibrator)
        if (!motor.hasVibrator()) return
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.O) {
            @Suppress("DEPRECATION") motor.vibrate(timesOf(effect), -1)
            return
        }
        val feeling = feelingOf(motor, effect)
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            motor.vibrate(feeling, VibrationAttributes.createForUsage(VibrationAttributes.USAGE_MEDIA))
        } else {
            @Suppress("DEPRECATION")
            motor.vibrate(feeling, AudioAttributes.Builder().setUsage(AudioAttributes.USAGE_GAME).build())
        }
    }

    /** The sharpest thing the phone can do: real clicks on a good motor, else very short pulses. */
    @RequiresApi(Build.VERSION_CODES.O)
    private fun feelingOf(motor: Vibrator, effect: Effect): VibrationEffect {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R && motor.areAllPrimitivesSupported(PRIMITIVE_CLICK, PRIMITIVE_TICK)) {
            return VibrationEffect.startComposition().apply {
                effect.beats.forEach { addPrimitive(if (it.strength < 0.5f) PRIMITIVE_TICK else PRIMITIVE_CLICK, it.strength, it.pauseMs) }
            }.compose()
        }
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q && effect.beats.size == 1) {
            return VibrationEffect.createPredefined(
                when { effect.beats[0].strength < 0.6f -> VibrationEffect.EFFECT_TICK; effect.beats[0].strength < 1f -> VibrationEffect.EFFECT_CLICK; else -> VibrationEffect.EFFECT_HEAVY_CLICK }
            )
        }
        val strengths = effect.beats.flatMap { listOf(0, (it.strength * 255).toInt()) }.toIntArray()
        return if (motor.hasAmplitudeControl()) VibrationEffect.createWaveform(timesOf(effect), strengths, -1) else VibrationEffect.createWaveform(timesOf(effect), -1)
    }

    /** Pause and pulse in turn. A simple motor needs about 20 ms to be felt; a longer pulse feels like a buzz. */
    internal fun timesOf(effect: Effect): LongArray = effect.beats.flatMap { listOf(it.pauseMs.toLong(), (12 + 18 * it.strength).toLong()) }.toLongArray()
}
