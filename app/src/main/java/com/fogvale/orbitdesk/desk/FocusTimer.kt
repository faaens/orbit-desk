package com.fogvale.orbitdesk.desk

/**
 * Pure countdown logic for the focus timer window.
 *
 * A running timer stores its end time, not a tick count, so it keeps counting while the
 * Timer window is closed and does not drift when UI frames are late. Callers pass the clock.
 */
data class FocusTimer(
    val totalSeconds: Int = 25 * 60,
    val pausedSeconds: Int = totalSeconds,
    val endsAtMillis: Long? = null,
) {
    fun remainingSeconds(nowMillis: Long): Int =
        endsAtMillis?.let { ((it - nowMillis + 999) / 1000).toInt().coerceIn(0, totalSeconds) } ?: pausedSeconds

    fun finished(nowMillis: Long): Boolean = remainingSeconds(nowMillis) == 0
    fun running(nowMillis: Long): Boolean = endsAtMillis != null && !finished(nowMillis)

    fun start(nowMillis: Long) =
        if (endsAtMillis != null || finished(nowMillis)) this else copy(endsAtMillis = nowMillis + pausedSeconds * 1000L)

    fun pause(nowMillis: Long) = copy(pausedSeconds = remainingSeconds(nowMillis), endsAtMillis = null)
    fun reset() = FocusTimer(totalSeconds)

    /** Remaining time as mm:ss. */
    fun label(nowMillis: Long): String {
        val left = remainingSeconds(nowMillis)
        return "%02d:%02d".format(left / 60, left % 60)
    }
}
