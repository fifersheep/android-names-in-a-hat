package uk.lobsterdoodle.namepicker.ui.theme

import android.annotation.SuppressLint
import android.media.AudioAttributes
import android.os.Build
import android.os.VibrationAttributes
import android.os.VibrationEffect
import android.os.Vibrator
import android.os.VibratorManager
import android.provider.Settings
import android.view.HapticFeedbackConstants
import android.view.View
import androidx.annotation.RequiresApi
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalView

/** The moments that play a haptic (bespoke spec "Haptics", SD6). */
enum class HapticMoment {
    SlipToggle,
    PutBack,
    /** Count − / +. */
    CountStep,
    /** "Draw: shake" in the spec table. Shake to draw is dropped for now (SD2); kept for whoever needs it. */
    Shake,
    FirstSlipOut,
    StampLands,
    Delete,
}

/** What to play for a moment on a given API level. */
sealed interface HapticEffect {
    /** `View.performHapticFeedback(constant)`, [repeat] times about [REPEAT_GAP_MS] apart. */
    data class Feedback(val constant: Int, val repeat: Int = 1) : HapticEffect

    /** `VibrationEffect.EFFECT_HEAVY_CLICK` through the Vibrator (API 29+). */
    data object HeavyClick : HapticEffect

    data object None : HapticEffect
}

internal const val REPEAT_GAP_MS = 60L

/**
 * The spec's table, with its fallbacks below API 29, 30 and 34. Lint can't see that [sdkInt] gates the
 * newer constants (it's a parameter, for testing), hence the suppression.
 */
@SuppressLint("InlinedApi")
fun hapticFor(moment: HapticMoment, sdkInt: Int): HapticEffect = when (moment) {
    HapticMoment.SlipToggle, HapticMoment.PutBack -> HapticEffect.Feedback(HapticFeedbackConstants.CLOCK_TICK)
    HapticMoment.CountStep -> HapticEffect.Feedback(
        if (sdkInt >= Build.VERSION_CODES.UPSIDE_DOWN_CAKE) HapticFeedbackConstants.SEGMENT_TICK else HapticFeedbackConstants.CLOCK_TICK,
    )
    HapticMoment.Shake -> HapticEffect.Feedback(HapticFeedbackConstants.CLOCK_TICK, repeat = 3)
    HapticMoment.FirstSlipOut -> HapticEffect.Feedback(
        if (sdkInt >= Build.VERSION_CODES.R) HapticFeedbackConstants.CONFIRM else HapticFeedbackConstants.LONG_PRESS,
    )
    HapticMoment.StampLands ->
        if (sdkInt >= Build.VERSION_CODES.Q) HapticEffect.HeavyClick else HapticEffect.Feedback(HapticFeedbackConstants.LONG_PRESS)
    HapticMoment.Delete ->
        if (sdkInt >= Build.VERSION_CODES.R) HapticEffect.Feedback(HapticFeedbackConstants.REJECT) else HapticEffect.None
}

/** Plays [HapticMoment]s on [view], respecting the user's touch-feedback setting. */
class Haptics(private val view: View) {

    fun perform(moment: HapticMoment) {
        when (val effect = hapticFor(moment, Build.VERSION.SDK_INT)) {
            is HapticEffect.Feedback -> repeat(effect.repeat) { i ->
                if (i == 0) {
                    view.performHapticFeedback(effect.constant)
                } else {
                    view.postDelayed({ view.performHapticFeedback(effect.constant) }, i * REPEAT_GAP_MS)
                }
            }
            HapticEffect.HeavyClick -> if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) heavyClick()
            HapticEffect.None -> Unit
        }
    }

    /**
     * The Vibrator doesn't go through `performHapticFeedback`, so the touch-feedback setting is applied
     * here: on API 33+ by `USAGE_TOUCH`, which the system scales by the user's setting; on 29–32 by
     * reading the setting ourselves.
     */
    @RequiresApi(Build.VERSION_CODES.Q)
    private fun heavyClick() {
        if (!view.isHapticFeedbackEnabled) return
        val context = view.context
        val vibrator = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
            context.getSystemService(VibratorManager::class.java)?.defaultVibrator
        } else {
            context.getSystemService(Vibrator::class.java)
        } ?: return
        if (!vibrator.hasVibrator()) return
        val effect = VibrationEffect.createPredefined(VibrationEffect.EFFECT_HEAVY_CLICK)
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            vibrator.vibrate(effect, VibrationAttributes.createForUsage(VibrationAttributes.USAGE_TOUCH))
        } else {
            @Suppress("DEPRECATION")
            val enabled = Settings.System.getInt(context.contentResolver, Settings.System.HAPTIC_FEEDBACK_ENABLED, 1) != 0
            if (!enabled) return
            val attributes = AudioAttributes.Builder()
                .setUsage(AudioAttributes.USAGE_ASSISTANCE_SONIFICATION)
                .setContentType(AudioAttributes.CONTENT_TYPE_SONIFICATION)
                .build()
            @Suppress("DEPRECATION")
            vibrator.vibrate(effect, attributes)
        }
    }
}

/** The [Haptics] player for the current view. */
@Composable
fun rememberHaptics(): Haptics {
    val view = LocalView.current
    return remember(view) { Haptics(view) }
}
