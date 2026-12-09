package uk.lobsterdoodle.namepicker.ui.theme

import androidx.compose.ui.text.font.FontFamily
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

/** SD11: a name with any letter DM Serif Display lacks is drawn entirely in the system serif. */
class NameFontTest {

    // Against the real coverage set, generated from the bundled font's cmap.

    @Test
    fun `Latin names with European letters stay in DM Serif`() {
        for (name in listOf("Łukasz", "Zoë", "Anaïs", "Søren", "Ines", "Ōta", "Mary-Jane O'Neil")) {
            assertEquals(DmSerifDisplay, nameFontFamily(name), name)
        }
    }

    @Test
    fun `a decomposed name is normalised before checking`() {
        assertEquals(DmSerifDisplay, nameFontFamily("Zoë"))
    }

    @Test
    fun `Cyrillic Greek and Vietnamese names use the system serif`() {
        for (name in listOf("Дмитрий", "Νίκος", "Nguyễn")) {
            assertEquals(FontFamily.Serif, nameFontFamily(name), name)
        }
    }

    @Test
    fun `one uncovered letter sends the whole name to the system serif`() {
        assertEquals(FontFamily.Serif, nameFontFamily("Zoë Дмитрий"))
    }

    @Test
    fun `blank and symbol-only names stay in DM Serif`() {
        assertEquals(DmSerifDisplay, nameFontFamily(""))
        assertEquals(DmSerifDisplay, nameFontFamily("Sam ⭐"))
    }

    // The whole-name rule against a fake coverage set: only A–Z.

    private val upperOnly = intArrayOf('A'.code, 'Z'.code)

    @Test
    fun `every letter must be covered`() {
        assertTrue(lettersCovered("ABC", upperOnly))
        assertFalse(lettersCovered("ABc", upperOnly))
    }

    @Test
    fun `whitespace punctuation and symbols are not checked`() {
        assertTrue(lettersCovered("A-B C.D ⭐", upperOnly))
    }

    @Test
    fun `range edges are inclusive`() {
        assertTrue(lettersCovered("AZ", upperOnly))
    }
}
