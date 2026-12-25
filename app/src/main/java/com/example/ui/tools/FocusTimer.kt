package com.example.ui.tools

/**
 * The study timer. It keeps the moment it ends, not a count that ticks down, so it stays right
 * when the student leaves the page, locks the phone, or the app is closed.
 */
data class FocusTimer(
    val subject: String = "",
    val minutes: Int = 25,
    val leftMs: Long = minutes * 60_000L,
    val endsAt: Long? = null
) {
    val isRunning: Boolean get() = endsAt != null
    val isStarted: Boolean get() = isRunning || leftMs < minutes * 60_000L

    fun leftAt(now: Long): Long = (if (endsAt != null) endsAt - now else leftMs).coerceIn(0L, minutes * 60_000L)
    fun start(now: Long) = if (isRunning) this else copy(endsAt = now + leftMs)
    fun pause(now: Long) = copy(leftMs = leftAt(now), endsAt = null)
    fun reset() = copy(leftMs = minutes * 60_000L, endsAt = null)
    fun isDone(now: Long): Boolean = endsAt != null && endsAt <= now
}

/** "24:59". Rounds up, so a fresh timer shows its full time and 00:00 means it is over. */
fun clockText(ms: Long): String {
    val seconds = (ms + 999) / 1000
    return String.format(java.util.Locale.US, "%02d:%02d", seconds / 60, seconds % 60)
}
