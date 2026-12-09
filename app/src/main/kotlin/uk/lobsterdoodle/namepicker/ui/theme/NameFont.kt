package uk.lobsterdoodle.namepicker.ui.theme

import androidx.compose.ui.text.font.FontFamily
import java.text.Normalizer

/**
 * The font family to draw [name] in (bespoke spec SD11): DM Serif Display if it has every letter
 * of the name, otherwise the system serif for the **whole** name, so one name never mixes fonts.
 *
 * Coverage comes from [DmSerifCoverage], generated from the bundled font's cmap, not from
 * `Paint.hasGlyph`: that checks the whole fallback chain and would say yes to Cyrillic on a device.
 * Results are cached per string.
 */
fun nameFontFamily(name: String): FontFamily =
    synchronized(cache) {
        cache.getOrPut(name) { if (lettersCovered(name, DmSerifCoverage)) DmSerifDisplay else FontFamily.Serif }
    }

private const val CACHE_SIZE = 512

private val cache = object : LinkedHashMap<String, FontFamily>(CACHE_SIZE, 0.75f, true) {
    override fun removeEldestEntry(eldest: MutableMap.MutableEntry<String, FontFamily>?) = size > CACHE_SIZE
}

/**
 * True if every letter, digit and combining mark of [text] (after NFC normalisation) is inside
 * [coverage], a sorted array of inclusive `start, end` code-point pairs. Whitespace, punctuation and
 * symbols (emoji included) are not checked: SD11 is about letters, and the system draws those anyway.
 */
internal fun lettersCovered(text: String, coverage: IntArray): Boolean =
    Normalizer.normalize(text, Normalizer.Form.NFC).codePoints().allMatch { cp ->
        !needsGlyph(cp) || inRanges(cp, coverage)
    }

private fun needsGlyph(cp: Int): Boolean =
    Character.isLetterOrDigit(cp) || when (Character.getType(cp).toByte()) {
        Character.NON_SPACING_MARK, Character.COMBINING_SPACING_MARK, Character.ENCLOSING_MARK -> true
        else -> false
    }

private fun inRanges(cp: Int, ranges: IntArray): Boolean {
    var lo = 0
    var hi = ranges.size / 2 - 1
    while (lo <= hi) {
        val mid = (lo + hi) ushr 1
        when {
            cp < ranges[2 * mid] -> hi = mid - 1
            cp > ranges[2 * mid + 1] -> lo = mid + 1
            else -> return true
        }
    }
    return false
}
