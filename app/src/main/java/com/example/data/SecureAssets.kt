package com.example.data

import android.content.Context
import com.example.BuildConfig
import java.io.DataInputStream
import java.io.InputStream
import java.util.zip.GZIPInputStream
import javax.crypto.Cipher
import javax.crypto.CipherInputStream
import javax.crypto.spec.IvParameterSpec
import javax.crypto.spec.SecretKeySpec

/**
 * The lessons are locked in the app file, so opening it as a zip shows nothing readable (see LockContentTask in app/build.gradle.kts).
 * The key has to be in the app because lessons open offline: this stops copying with a file manager, not an expert.
 */
internal object SecureAssets {
    private val key by lazy {
        val a = bytes(BuildConfig.PART_A)
        val b = bytes(BuildConfig.PART_B)
        SecretKeySpec(ByteArray(a.size) { (a[it].toInt() xor b[it].toInt()).toByte() }, "AES")
    }

    private fun bytes(hex: String) = ByteArray(hex.length / 2) { hex.substring(it * 2, it * 2 + 2).toInt(16).toByte() }

    /** [path] is the name before locking, such as "lessons/index.json". */
    fun open(context: Context, path: String): InputStream {
        val file = context.assets.open("$path.enc")
        val start = ByteArray(16).also { DataInputStream(file).readFully(it) }
        val cipher = Cipher.getInstance("AES/CTR/NoPadding").apply { init(Cipher.DECRYPT_MODE, key, IvParameterSpec(start)) }
        return GZIPInputStream(CipherInputStream(file, cipher), 16 * 1024)
    }
}
