package ai.elimu.visemes.content

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class ReloadPolicyTest {

    private val threshold = ReloadPolicy.BACKGROUND_THRESHOLD_MILLIS

    @Test
    fun doesNotReloadIfTheAppWasNeverSentToTheBackground() {
        assertFalse(ReloadPolicy.shouldReload(stoppedAtMillis = null, nowMillis = 1_000_000))
    }

    @Test
    fun doesNotReloadAfterAShortInterruption() {
        assertFalse(ReloadPolicy.shouldReload(stoppedAtMillis = 0, nowMillis = threshold - 1))
    }

    @Test
    fun reloadsAfterSeveralMinutesInTheBackground() {
        assertTrue(ReloadPolicy.shouldReload(stoppedAtMillis = 0, nowMillis = threshold))
        assertTrue(ReloadPolicy.shouldReload(stoppedAtMillis = 0, nowMillis = threshold * 10))
    }
}
