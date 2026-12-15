package com.fogvale.orbitdesk.desk

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class FocusTimerTest {
    @Test fun ticksOnlyWhileRunning() {
        val t = FocusTimer(totalSeconds = 90)
        assertEquals(90, t.tick().remainingSeconds)
        assertEquals(89, t.start().tick().remainingSeconds)
        assertEquals("01:29", t.start().tick().label())
    }

    @Test fun stopsAtZeroAndCannotRestartUntilReset() {
        val done = FocusTimer(totalSeconds = 1).start().tick()
        assertTrue(done.finished)
        assertFalse(done.running)
        assertFalse(done.start().running)
        assertEquals(FocusTimer(totalSeconds = 1), done.reset())
    }

    @Test fun pauseKeepsRemainingTime() {
        val t = FocusTimer(totalSeconds = 10).start().tick().pause().tick()
        assertEquals(9, t.remainingSeconds)
        assertFalse(t.running)
    }
}
