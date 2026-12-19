package com.fogvale.orbitdesk.desk

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class FocusTimerTest {
    private val t0 = 1_000_000L

    @Test fun countsOnlyWhileRunning() {
        val t = FocusTimer(totalSeconds = 90)
        assertEquals(90, t.remainingSeconds(t0 + 5_000))
        val started = t.start(t0)
        assertEquals(90, started.remainingSeconds(t0))
        assertEquals(89, started.remainingSeconds(t0 + 1_000))
        assertEquals("01:29", started.label(t0 + 1_000))
    }

    @Test fun keepsCountingWithoutTicks() {
        // The Timer window may be closed: no frames, yet the countdown advances with the clock.
        val started = FocusTimer(totalSeconds = 25 * 60).start(t0)
        assertEquals(15 * 60, started.remainingSeconds(t0 + 10 * 60_000))
        assertTrue(started.running(t0 + 10 * 60_000))
    }

    @Test fun partialSecondsRoundUp() {
        val started = FocusTimer(totalSeconds = 10).start(t0)
        assertEquals(10, started.remainingSeconds(t0 + 1))
        assertEquals(1, started.remainingSeconds(t0 + 9_999))
        assertEquals(0, started.remainingSeconds(t0 + 10_000))
    }

    @Test fun stopsAtZeroAndCannotRestartUntilReset() {
        val started = FocusTimer(totalSeconds = 1).start(t0)
        val later = t0 + 60_000
        assertTrue(started.finished(later))
        assertFalse(started.running(later))
        assertEquals(0, started.remainingSeconds(later))
        val paused = started.pause(later)
        assertEquals(paused, paused.start(later))
        assertEquals(FocusTimer(totalSeconds = 1), started.reset())
    }

    @Test fun pauseKeepsRemainingTimeAndResumes() {
        val paused = FocusTimer(totalSeconds = 10).start(t0).pause(t0 + 1_000)
        assertFalse(paused.running(t0 + 60_000))
        assertEquals(9, paused.remainingSeconds(t0 + 60_000))
        val resumed = paused.start(t0 + 60_000)
        assertEquals(7, resumed.remainingSeconds(t0 + 62_000))
    }

    @Test fun startWhileRunningKeepsEndTime() {
        val started = FocusTimer(totalSeconds = 10).start(t0)
        assertEquals(started, started.start(t0 + 3_000))
    }

    @Test fun encodedStateSurvivesARestart() {
        val running = FocusTimer(totalSeconds = 10).start(t0)
        assertEquals(running, FocusTimer.decode(running.encode()))
        val paused = running.pause(t0 + 4_000)
        assertEquals(paused, FocusTimer.decode(paused.encode()))
        // A timer started before the restart has kept counting by the time it is read back.
        assertEquals(3, FocusTimer.decode(running.encode()).remainingSeconds(t0 + 7_000))
    }

    @Test fun malformedSavedStateGivesAFreshTimer() {
        for (raw in listOf(null, "", "garbage", "10,11,", "0,0,", "10,5,abc", "10,5")) {
            assertEquals(raw, FocusTimer(), FocusTimer.decode(raw))
        }
    }
}
