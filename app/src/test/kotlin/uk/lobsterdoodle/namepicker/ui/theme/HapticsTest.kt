package uk.lobsterdoodle.namepicker.ui.theme

import android.view.HapticFeedbackConstants.CLOCK_TICK
import android.view.HapticFeedbackConstants.CONFIRM
import android.view.HapticFeedbackConstants.LONG_PRESS
import android.view.HapticFeedbackConstants.REJECT
import android.view.HapticFeedbackConstants.SEGMENT_TICK
import kotlin.test.Test
import kotlin.test.assertEquals
import uk.lobsterdoodle.namepicker.ui.theme.HapticEffect.Feedback
import uk.lobsterdoodle.namepicker.ui.theme.HapticEffect.HeavyClick
import uk.lobsterdoodle.namepicker.ui.theme.HapticEffect.None
import uk.lobsterdoodle.namepicker.ui.theme.HapticMoment.CountStep
import uk.lobsterdoodle.namepicker.ui.theme.HapticMoment.Delete
import uk.lobsterdoodle.namepicker.ui.theme.HapticMoment.FirstSlipOut
import uk.lobsterdoodle.namepicker.ui.theme.HapticMoment.PutBack
import uk.lobsterdoodle.namepicker.ui.theme.HapticMoment.Shake
import uk.lobsterdoodle.namepicker.ui.theme.HapticMoment.SlipToggle
import uk.lobsterdoodle.namepicker.ui.theme.HapticMoment.StampLands

/** Bespoke spec "Haptics" (SD6): every moment, at each API level where a fallback changes. */
class HapticsTest {

    private val expected: Map<Int, Map<HapticMoment, HapticEffect>> = mapOf(
        26 to mapOf(
            SlipToggle to Feedback(CLOCK_TICK), PutBack to Feedback(CLOCK_TICK), CountStep to Feedback(CLOCK_TICK),
            Shake to Feedback(CLOCK_TICK, repeat = 3), FirstSlipOut to Feedback(LONG_PRESS),
            StampLands to Feedback(LONG_PRESS), Delete to None,
        ),
        29 to mapOf(
            SlipToggle to Feedback(CLOCK_TICK), PutBack to Feedback(CLOCK_TICK), CountStep to Feedback(CLOCK_TICK),
            Shake to Feedback(CLOCK_TICK, repeat = 3), FirstSlipOut to Feedback(LONG_PRESS),
            StampLands to HeavyClick, Delete to None,
        ),
        30 to mapOf(
            SlipToggle to Feedback(CLOCK_TICK), PutBack to Feedback(CLOCK_TICK), CountStep to Feedback(CLOCK_TICK),
            Shake to Feedback(CLOCK_TICK, repeat = 3), FirstSlipOut to Feedback(CONFIRM),
            StampLands to HeavyClick, Delete to Feedback(REJECT),
        ),
        34 to mapOf(
            SlipToggle to Feedback(CLOCK_TICK), PutBack to Feedback(CLOCK_TICK), CountStep to Feedback(SEGMENT_TICK),
            Shake to Feedback(CLOCK_TICK, repeat = 3), FirstSlipOut to Feedback(CONFIRM),
            StampLands to HeavyClick, Delete to Feedback(REJECT),
        ),
    )

    @Test
    fun `every moment maps to the spec effect at each API level`() {
        for ((sdk, table) in expected) {
            assertEquals(HapticMoment.entries.toSet(), table.keys, "API $sdk covers every moment")
            for ((moment, effect) in table) {
                assertEquals(effect, hapticFor(moment, sdk), "$moment at API $sdk")
            }
        }
    }

    @Test
    fun `fallbacks switch exactly at their API level`() {
        assertEquals(Feedback(CLOCK_TICK), hapticFor(CountStep, 33))
        assertEquals(Feedback(LONG_PRESS), hapticFor(StampLands, 28))
        assertEquals(Feedback(LONG_PRESS), hapticFor(FirstSlipOut, 29))
        assertEquals(None, hapticFor(Delete, 29))
    }
}
