package uk.lobsterdoodle.namepicker.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontVariation
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.em
import androidx.compose.ui.unit.sp
import uk.lobsterdoodle.namepicker.R

// Bespoke spec "Type" and "Fonts". All OFL and bundled (licences in assets/licenses).

/** DM Serif Display: names, titles, the counter numeral. One upright weight. Names go through [nameFontFamily]. */
internal val DmSerifDisplay = FontFamily(Font(R.font.dm_serif_display, FontWeight.Normal))

/**
 * Bricolage Grotesque, instanced to its weight axis (`font_cost.py`). One file, four weights through
 * [FontVariation]; 500 is declared so Material's Medium roles don't fall back to 400.
 */
internal val BricolageGrotesque = FontFamily(
    listOf(400, 500, 600, 700).map { w ->
        Font(R.font.bricolage_grotesque, FontWeight(w), variationSettings = FontVariation.Settings(FontVariation.weight(w)))
    },
)

/** DM Mono 400 and 500: counts, labels, the stamp. Set in capitals by the caller. */
internal val DmMono = FontFamily(
    Font(R.font.dm_mono_regular, FontWeight.Normal),
    Font(R.font.dm_mono_medium, FontWeight.Medium),
)

/**
 * The M3 type scale: DM Serif Display for display* and headlineLarge–Medium, Bricolage for everything
 * else (headlineSmall included, as M3 dialog titles use it), so the interim 3.0 screens use two faces.
 * The material3 1.5 `*Emphasized` styles are left alone: nothing uses them.
 */
internal val NamesTypography: Typography = Typography().run {
    copy(
        displayLarge = displayLarge.copy(fontFamily = DmSerifDisplay),
        displayMedium = displayMedium.copy(fontFamily = DmSerifDisplay),
        displaySmall = displaySmall.copy(fontFamily = DmSerifDisplay),
        headlineLarge = headlineLarge.copy(fontFamily = DmSerifDisplay),
        headlineMedium = headlineMedium.copy(fontFamily = DmSerifDisplay),
        headlineSmall = headlineSmall.copy(fontFamily = BricolageGrotesque),
        titleLarge = titleLarge.copy(fontFamily = BricolageGrotesque),
        titleMedium = titleMedium.copy(fontFamily = BricolageGrotesque),
        titleSmall = titleSmall.copy(fontFamily = BricolageGrotesque),
        bodyLarge = bodyLarge.copy(fontFamily = BricolageGrotesque),
        bodyMedium = bodyMedium.copy(fontFamily = BricolageGrotesque),
        bodySmall = bodySmall.copy(fontFamily = BricolageGrotesque),
        labelLarge = labelLarge.copy(fontFamily = BricolageGrotesque),
        labelMedium = labelMedium.copy(fontFamily = BricolageGrotesque),
        labelSmall = labelSmall.copy(fontFamily = BricolageGrotesque),
    )
}

/** Stagecraft text styles with no Material role. Read through [Stagecraft.type]. */
object StagecraftType {
    /** Gold, ink and ghost button labels: 17 sp bold. */
    val button = TextStyle(fontFamily = BricolageGrotesque, fontWeight = FontWeight.Bold, fontSize = 17.sp, lineHeight = 22.sp)

    /** Mono labels and counts: DM Mono 500, 0.12 em tracking. The caller sets the text in capitals. */
    val monoLabel = TextStyle(fontFamily = DmMono, fontWeight = FontWeight.Medium, fontSize = 11.sp, letterSpacing = 0.12.em)
}
