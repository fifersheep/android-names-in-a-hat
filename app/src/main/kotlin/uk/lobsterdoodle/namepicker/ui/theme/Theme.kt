package uk.lobsterdoodle.namepicker.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.staticCompositionLocalOf

/** The Stagecraft tokens for the current theme. Read through [Stagecraft.colors]. */
internal val LocalStagecraftColors = staticCompositionLocalOf { StagecraftLight }

/**
 * The bespoke ("Stagecraft") theme: fixed Top Hat tokens on every device (SD5, no dynamic colour),
 * light and dark following the system. The tokens are provided through [Stagecraft]; a plain
 * [MaterialTheme] underneath keeps Scaffold, sheets, menus and the interim 3.0 screens consistent.
 */
@Composable
fun NamesTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit,
) {
    CompositionLocalProvider(LocalStagecraftColors provides if (darkTheme) StagecraftDark else StagecraftLight) {
        MaterialTheme(
            colorScheme = if (darkTheme) TopHatDark else TopHatLight,
            motionScheme = StagecraftMotionScheme,
            typography = NamesTypography,
            content = content,
        )
    }
}

/** Entry point to the Stagecraft design tokens: `Stagecraft.colors.gold`, `Stagecraft.type.button`, … */
object Stagecraft {
    val colors: StagecraftColors
        @Composable @ReadOnlyComposable
        get() = LocalStagecraftColors.current

    val type: StagecraftType get() = StagecraftType

    val springs: StagecraftSprings get() = StagecraftSprings
}
