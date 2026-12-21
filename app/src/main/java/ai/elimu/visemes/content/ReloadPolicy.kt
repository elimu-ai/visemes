package ai.elimu.visemes.content

import java.util.concurrent.TimeUnit

/**
 * Decides whether the content should be reloaded when the student returns to the app.
 *
 * The content (and the letter-sound usage counts it is ordered by) may have changed while the app
 * was in the background, e.g. after the student has used other apps. A short interruption (such as
 * pulling down the notification shade) should not reset what the student is looking at.
 */
object ReloadPolicy {

    val BACKGROUND_THRESHOLD_MILLIS: Long = TimeUnit.MINUTES.toMillis(5)

    /**
     * @param stoppedAtMillis When the app was sent to the background, or `null` if that has not
     * happened since the content was last loaded.
     * @param nowMillis The time when the student returned to the app.
     */
    fun shouldReload(
        stoppedAtMillis: Long?,
        nowMillis: Long,
        thresholdMillis: Long = BACKGROUND_THRESHOLD_MILLIS
    ): Boolean {
        if (stoppedAtMillis == null) return false
        return nowMillis - stoppedAtMillis >= thresholdMillis
    }
}
