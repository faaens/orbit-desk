package com.fogvale.orbitdesk.desk

/** Pure countdown logic for the focus timer window; the UI ticks it once per second. */
data class FocusTimer(
    val totalSeconds: Int = 25 * 60,
    val remainingSeconds: Int = totalSeconds,
    val running: Boolean = false,
) {
    val finished: Boolean get() = remainingSeconds == 0

    fun start() = if (finished) this else copy(running = true)
    fun pause() = copy(running = false)
    fun reset() = copy(remainingSeconds = totalSeconds, running = false)
    fun tick() = if (!running) this else {
        val left = (remainingSeconds - 1).coerceAtLeast(0)
        copy(remainingSeconds = left, running = left > 0)
    }

    /** Remaining time as mm:ss. */
    fun label(): String = "%02d:%02d".format(remainingSeconds / 60, remainingSeconds % 60)
}
