package dev.tomng.alarme.feature.missions.ui

import android.content.Context
import android.os.VibrationAttributes
import android.os.VibrationEffect
import android.os.Vibrator
import androidx.compose.runtime.Composable
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext

/**
 * Mission feedback buzzes. They use the alarm usage so the system touch-feedback setting does not
 * mute them while the alarm is ringing.
 */
/** Set by the host from the user's setting; mission screens buzz only while this is true. */
val LocalMissionHapticsEnabled = compositionLocalOf { true }

class MissionHaptics(context: Context, private val enabled: Boolean = true) {

    private val vibrator = context.getSystemService(Vibrator::class.java)
    private val attributes = VibrationAttributes.createForUsage(VibrationAttributes.USAGE_ALARM)

    fun success() = buzz(SUCCESS_MILLIS)

    fun error() = buzz(ERROR_MILLIS)

    private fun buzz(millis: Long) {
        if (!enabled) return
        vibrator?.vibrate(
            VibrationEffect.createOneShot(millis, VibrationEffect.DEFAULT_AMPLITUDE),
            attributes,
        )
    }

    private companion object {
        const val SUCCESS_MILLIS = 60L
        const val ERROR_MILLIS = 400L
    }
}

@Composable
fun rememberMissionHaptics(): MissionHaptics {
    val context = LocalContext.current
    val enabled = LocalMissionHapticsEnabled.current
    return remember(context, enabled) { MissionHaptics(context, enabled) }
}
