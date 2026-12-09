package uk.lobsterdoodle.namepicker.ui.theme

import androidx.compose.animation.core.FiniteAnimationSpec
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.SpringSpec
import androidx.compose.animation.core.spring
import androidx.compose.material3.MotionScheme

/**
 * Named Stagecraft springs (bespoke spec "Motion"). Only springs the spec gives numbers for live here;
 * the count peek, hat squash, deal and sheet springs belong to the tickets that build them (S4–S6),
 * which tune them against the spec's duration targets on a device.
 */
object StagecraftSprings {
    /** Slip toggle and put back: scale 0.86 → 1.07 → 1, about 380 ms. */
    const val TOGGLE_DAMPING = 0.55f
    const val TOGGLE_STIFFNESS = 700f

    fun <T> toggle(visibilityThreshold: T? = null): SpringSpec<T> =
        spring(TOGGLE_DAMPING, TOGGLE_STIFFNESS, visibilityThreshold)

    /** Colour and alpha changes: critically damped, so they never overshoot. */
    fun <T> effect(): SpringSpec<T> = spring(Spring.DampingRatioNoBouncy, Spring.StiffnessMediumLow)
}

/**
 * Replaces 3.0's expressive motion scheme so Material components and the interim screens that read
 * `MaterialTheme.motionScheme` keep a springy feel. Default spatial is the toggle spring; fast and slow
 * are a little more damped so quick moves and long travels settle without a wobble. Interim note for
 * S4/S6: this is bouncier than 3.0's (0.8, 380), so `animateContentSize` and the reveal overshoot more.
 * Effects specs are critically damped (as in M3's own schemes), so colours and fades don't overshoot.
 */
internal object StagecraftMotionScheme : MotionScheme {
    override fun <T> fastSpatialSpec(): FiniteAnimationSpec<T> = spring(0.6f, 1400f)

    override fun <T> defaultSpatialSpec(): FiniteAnimationSpec<T> = StagecraftSprings.toggle()

    override fun <T> slowSpatialSpec(): FiniteAnimationSpec<T> = spring(0.65f, 300f)

    override fun <T> fastEffectsSpec(): FiniteAnimationSpec<T> = spring(Spring.DampingRatioNoBouncy, 3800f)

    override fun <T> defaultEffectsSpec(): FiniteAnimationSpec<T> = spring(Spring.DampingRatioNoBouncy, 1600f)

    override fun <T> slowEffectsSpec(): FiniteAnimationSpec<T> = spring(Spring.DampingRatioNoBouncy, 800f)
}
