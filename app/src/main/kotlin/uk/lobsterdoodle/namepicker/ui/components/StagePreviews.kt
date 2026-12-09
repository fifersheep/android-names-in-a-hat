package uk.lobsterdoodle.namepicker.ui.components

import android.content.res.Configuration
import androidx.compose.ui.tooling.preview.Preview

/** Light and dark previews of a Stagecraft kit part. `NamesTheme` follows the preview's ui mode. */
@Preview(name = "Light")
@Preview(name = "Dark", uiMode = Configuration.UI_MODE_NIGHT_YES)
annotation class StagePreviews
