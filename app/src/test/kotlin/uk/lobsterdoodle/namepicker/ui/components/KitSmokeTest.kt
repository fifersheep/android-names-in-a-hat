package uk.lobsterdoodle.namepicker.ui.components

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.test.assertHeightIsAtLeast
import androidx.compose.ui.test.assertIsNotEnabled
import androidx.compose.ui.test.assertWidthIsEqualTo
import androidx.compose.ui.test.hasClickAction
import androidx.compose.ui.test.hasContentDescription
import androidx.compose.ui.test.hasText
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.unit.dp
import kotlin.test.assertEquals
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import uk.lobsterdoodle.namepicker.R
import uk.lobsterdoodle.namepicker.ui.theme.NamesTheme
import uk.lobsterdoodle.namepicker.ui.theme.Stagecraft

/** NAM-15 AC4: every kit part composes in light and dark, at its minimum sizes, and its actions fire. */
@RunWith(RobolectricTestRunner::class)
class KitSmokeTest {
    @get:Rule
    val compose = createComposeRule()

    private val clicks = mutableListOf<String>()

    private fun showKit(dark: Boolean) = compose.setContent {
        NamesTheme(darkTheme = dark) {
            Column {
                GoldButton("New list", { clicks += "gold" }, icon = painterResource(R.drawable.ic_add))
                GoldButton("Draw 2 more", { clicks += "disabled" }, enabled = false)
                InkButton("Done", { clicks += "ink" })
                GhostButton("Cancel", { clicks += "ghost" })
                TicketSnackbar(message = "Year 4 deleted", actionLabel = "Undo", onAction = { clicks += "undo" })
                Box(Modifier.size(64.dp).dotGrain(Stagecraft.colors.grain))
                StageMenu(expanded = true, onDismissRequest = {}) {
                    StageMenuItem("Sort", painterResource(R.drawable.ic_sort), { clicks += "menu" })
                }
            }
        }
    }

    private fun button(text: String) = compose.onNode(hasText(text) and hasClickAction())

    private fun checkKit(dark: Boolean) {
        showKit(dark)
        for (text in listOf("New list", "Done", "Cancel")) {
            button(text).assertHeightIsAtLeast(56.dp).performClick()
        }
        button("Draw 2 more").assertIsNotEnabled()
        compose.onNode(hasContentDescription("Undo") and hasClickAction()).assertHeightIsAtLeast(48.dp).performClick()
        compose.onNodeWithText("UNDO").assertDoesNotExist()
        compose.onNodeWithText("Year 4 deleted").assertExists()
        button("Sort").assertHeightIsAtLeast(48.dp).performClick()
        assertEquals(listOf("gold", "ink", "ghost", "undo", "menu"), clicks)
    }

    @Test
    fun `a fill-width button stretches its face not just its edge`() {
        compose.setContent {
            NamesTheme {
                Box(Modifier.width(320.dp)) {
                    GoldButton("Put back in the hat", {}, Modifier.fillMaxWidth())
                }
            }
        }
        button("Put back in the hat").assertWidthIsEqualTo(320.dp)
    }

    @Test
    fun `the kit works in light`() = checkKit(dark = false)

    @Test
    fun `the kit works in dark`() = checkKit(dark = true)
}
