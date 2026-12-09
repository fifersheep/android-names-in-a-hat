package uk.lobsterdoodle.namepicker.ui.theme

import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Immutable
import androidx.compose.ui.graphics.Color

// The Material scheme under the Stagecraft tokens (bespoke spec "Colour"): the 3.0 Top Hat roles,
// fixed on every device (SD5, no dynamic colour). Light page and containers follow the bespoke
// "nearest 3.0 role" column: background/surface = bg, surfaceContainer(Lowest) = card, so the
// interim 3.0 screens get white cards on the tinted page. background/onBackground still follow
// surface/onSurface so the two never disagree. Dark already matches the tokens.

private val SurfaceLight = Color(0xFFF3EFFA)
private val OnSurfaceLight = Color(0xFF1B1B21)
private val SurfaceDark = Color(0xFF131318)
private val OnSurfaceDark = Color(0xFFE4E1E9)

internal val TopHatLight = lightColorScheme(
    primary = Color(0xFF4D4BB3),
    onPrimary = Color(0xFFFFFFFF),
    primaryContainer = Color(0xFFE2DFFF),
    onPrimaryContainer = Color(0xFF0B006B),
    secondary = Color(0xFF5D5C72),
    onSecondary = Color(0xFFFFFFFF),
    secondaryContainer = Color(0xFFE3E0F9),
    onSecondaryContainer = Color(0xFF1A1A2C),
    tertiary = Color(0xFF7A5900),
    onTertiary = Color(0xFFFFFFFF),
    tertiaryContainer = Color(0xFFFFDEA3),
    onTertiaryContainer = Color(0xFF261900),
    error = Color(0xFFBA1A1A),
    onError = Color(0xFFFFFFFF),
    errorContainer = Color(0xFFFFDAD6),
    onErrorContainer = Color(0xFF410002),
    background = SurfaceLight,
    onBackground = OnSurfaceLight,
    surface = SurfaceLight,
    onSurface = OnSurfaceLight,
    onSurfaceVariant = Color(0xFF47464F),
    surfaceContainerLowest = Color(0xFFFFFFFF),
    surfaceContainerLow = Color(0xFFF6F2FA),
    surfaceContainer = Color(0xFFFFFFFF),
    surfaceContainerHigh = Color(0xFFEAE6F1),
    surfaceContainerHighest = Color(0xFFE4E1E9),
    outline = Color(0xFF787680),
    outlineVariant = Color(0xFFC8C5D0),
    inverseSurface = Color(0xFF303036),
    inverseOnSurface = Color(0xFFF3EFF7),
    inversePrimary = Color(0xFFC3C0FF),
    scrim = Color(0xFF000000),
)

internal val TopHatDark = darkColorScheme(
    primary = Color(0xFFC3C0FF),
    onPrimary = Color(0xFF1F1A86),
    primaryContainer = Color(0xFF35319A),
    onPrimaryContainer = Color(0xFFE2DFFF),
    secondary = Color(0xFFC6C4DD),
    onSecondary = Color(0xFF2F2F42),
    secondaryContainer = Color(0xFF46455A),
    onSecondaryContainer = Color(0xFFE3E0F9),
    tertiary = Color(0xFFF5BE48),
    onTertiary = Color(0xFF402D00),
    tertiaryContainer = Color(0xFF5C4200),
    onTertiaryContainer = Color(0xFFFFDEA3),
    error = Color(0xFFFFB4AB),
    onError = Color(0xFF690005),
    errorContainer = Color(0xFF93000A),
    onErrorContainer = Color(0xFFFFDAD6),
    background = SurfaceDark,
    onBackground = OnSurfaceDark,
    surface = SurfaceDark,
    onSurface = OnSurfaceDark,
    onSurfaceVariant = Color(0xFFC8C5D0),
    surfaceContainerLowest = Color(0xFF0E0E13),
    surfaceContainerLow = Color(0xFF1B1B21),
    surfaceContainer = Color(0xFF1F1F25),
    surfaceContainerHigh = Color(0xFF2A292F),
    surfaceContainerHighest = Color(0xFF35343A),
    outline = Color(0xFF928F99),
    outlineVariant = Color(0xFF47464F),
    inverseSurface = Color(0xFFE4E1E9),
    inverseOnSurface = Color(0xFF303036),
    inversePrimary = Color(0xFF4D4BB3),
    scrim = Color(0xFF000000),
)

/** A ticket stub colour pair (spec "Colour", stub colours cycle by position). */
@Immutable
data class StubColors(val fill: Color, val on: Color)

/**
 * The Stagecraft tokens (bespoke spec "Colour" plus the extra pairs defined in
 * `docs/design/bespoke-checks/contrast.py`). Read them through [Stagecraft.colors]. Several have no
 * Material role (dock, stage, stamp, paper…), which is why they live here and not in `ColorScheme`.
 */
@Immutable
data class StagecraftColors(
    val isDark: Boolean,
    /** Page, with the dot grain. */
    val bg: Color,
    /** Icon buttons, stamp fill, sheets. */
    val bg2: Color,
    /** Tickets, register sheet. */
    val card: Color,
    /** In slips, reveal slips. */
    val paper: Color,
    /** Text on [paper]. */
    val slipInk: Color,
    val ink: Color,
    /** Secondary text, mono labels, placeholders. */
    val ink2: Color,
    /** Out slip edge, empty ring, field underline. */
    val line: Color,
    /** Dividers, ticket perforation. */
    val hair: Color,
    /** Titles, ink buttons, snackbar. */
    val head: Color,
    val accent: Color,
    val onAccent: Color,
    /** Sort pill, tonal box, count badge. */
    val lilac: Color,
    val gold: Color,
    val onGold: Color,
    /** Gold button edge, light stamp, "No. n". */
    val brass: Color,
    val dock: Color,
    val dockOn: Color,
    val dockKnob: Color,
    /** Add bar placeholder on [dock]. */
    val dockHint: Color,
    val reset: Color,
    val drawnBg: Color,
    val drawnFg: Color,
    val stamp: Color,
    /** Reveal backdrop. */
    val stage: Color,
    /** Tabletop reveal, below the hinge. */
    val floor: Color,
    /** Curtain stripes and pelmet, in spec order. */
    val velvet1: Color,
    val velvet2: Color,
    val velvet3: Color,
    /** Lists strip in two-pane layouts, and its soft label colour. */
    val pane: Color,
    val paneSoft: Color,
    /** Tabletop control table and its soft label colour. */
    val table: Color,
    val tableSoft: Color,
    val sheet: Color,
    val link: Color,
    val fieldHint: Color,
    val error: Color,
    /** Dot grain: 1 dp dots every 16 dp on [bg]. */
    val grain: Color,
    /** Ticket stubs, cycled by position: indigo, gold, lilac, ink. */
    val stubs: List<StubColors>,
)

internal val StagecraftLight = StagecraftColors(
    isDark = false,
    bg = Color(0xFFF3EFFA), bg2 = Color(0xFFFCF8FF), card = Color(0xFFFFFFFF),
    paper = Color(0xFFFFFFFF), slipInk = Color(0xFF1B1B21),
    ink = Color(0xFF1B1B21), ink2 = Color(0xFF47464F), line = Color(0xFF787680), hair = Color(0xFFC8C5D0),
    head = Color(0xFF1F1A86), accent = Color(0xFF4D4BB3), onAccent = Color(0xFFFFFFFF), lilac = Color(0xFFE2DFFF),
    gold = Color(0xFFF5BE48), onGold = Color(0xFF261900), brass = Color(0xFF7A5900),
    dock = Color(0xFF1F1A86), dockOn = Color(0xFFE2DFFF), dockKnob = Color(0xFF35319A), dockHint = Color(0xFFC3C0FF),
    reset = Color(0xFFE2DFFF), drawnBg = Color(0xFFE4E1E9), drawnFg = Color(0xFF47464F), stamp = Color(0xFF7A5900),
    stage = Color(0xFF1F1A86), floor = Color(0xFF0B006B),
    velvet1 = Color(0xFF35319A), velvet2 = Color(0xFF2A2690), velvet3 = Color(0xFF403CAA),
    pane = Color(0xFF1F1A86), paneSoft = Color(0xFFC3C0FF), table = Color(0xFF1F1A86), tableSoft = Color(0xFFC3C0FF),
    sheet = Color(0xFFFCF8FF), link = Color(0xFF4D4BB3), fieldHint = Color(0xFF47464F), error = Color(0xFFBA1A1A),
    grain = Color(0x214D4BB3), // rgba(77,75,179,.13)
    stubs = listOf(
        StubColors(Color(0xFF4D4BB3), Color(0xFFFFFFFF)),
        StubColors(Color(0xFFF5BE48), Color(0xFF261900)),
        StubColors(Color(0xFFE2DFFF), Color(0xFF1F1A86)),
        StubColors(Color(0xFF1F1A86), Color(0xFFFFDEA3)),
    ),
)

internal val StagecraftDark = StagecraftColors(
    isDark = true,
    bg = Color(0xFF131318), bg2 = Color(0xFF1F1F25), card = Color(0xFF1F1F25),
    paper = Color(0xFFE2DFFF), slipInk = Color(0xFF0B006B),
    ink = Color(0xFFE4E1E9), ink2 = Color(0xFFC8C5D0), line = Color(0xFF928F99), hair = Color(0xFF47464F),
    head = Color(0xFFE2DFFF), accent = Color(0xFFC3C0FF), onAccent = Color(0xFF1F1A86), lilac = Color(0xFF35319A),
    gold = Color(0xFFF5BE48), onGold = Color(0xFF261900), brass = Color(0xFF7A5900),
    dock = Color(0xFF35319A), dockOn = Color(0xFFE2DFFF), dockKnob = Color(0xFF4D4BB3), dockHint = Color(0xFFC3C0FF),
    reset = Color(0xFFE2DFFF), drawnBg = Color(0xFF2A292F), drawnFg = Color(0xFFC8C5D0), stamp = Color(0xFFF5BE48),
    stage = Color(0xFF0B006B), floor = Color(0xFF06003D),
    velvet1 = Color(0xFF2A2690), velvet2 = Color(0xFF1F1A86), velvet3 = Color(0xFF35319A),
    pane = Color(0xFF0E0E13), paneSoft = Color(0xFFC3C0FF), table = Color(0xFF35319A), tableSoft = Color(0xFFE2DFFF),
    sheet = Color(0xFF1F1F25), link = Color(0xFFC3C0FF), fieldHint = Color(0xFFC8C5D0), error = Color(0xFFFFB4AB),
    grain = Color(0x12C3C0FF), // rgba(195,192,255,.07)
    stubs = listOf(
        StubColors(Color(0xFF4D4BB3), Color(0xFFFFFFFF)),
        StubColors(Color(0xFFF5BE48), Color(0xFF261900)),
        StubColors(Color(0xFF35319A), Color(0xFFE2DFFF)),
        StubColors(Color(0xFFE2DFFF), Color(0xFF1F1A86)),
    ),
)
