package uk.lobsterdoodle.namepicker.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SnackbarData
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import uk.lobsterdoodle.namepicker.ui.theme.NamesTheme
import uk.lobsterdoodle.namepicker.ui.theme.Stagecraft

/**
 * The Stagecraft snackbar (bespoke spec "Buttons, snackbar, menus"): a `head` ticket with `bg2` text and
 * a gold mono Undo pill. Same messages and durations as 3.0. Use as `SnackbarHost(state) { TicketSnackbar(it) }`.
 */
@Composable
fun TicketSnackbar(data: SnackbarData, modifier: Modifier = Modifier) {
    TicketSnackbar(
        message = data.visuals.message,
        actionLabel = data.visuals.actionLabel,
        onAction = data::performAction,
        modifier = modifier,
    )
}

/** Stateless form of [TicketSnackbar], for previews and tests. */
@Composable
fun TicketSnackbar(message: String, actionLabel: String?, onAction: () -> Unit, modifier: Modifier = Modifier) {
    val c = Stagecraft.colors
    Row(
        modifier
            .padding(12.dp)
            .fillMaxWidth()
            .heightIn(min = 56.dp)
            .clip(SnackbarShape)
            .background(c.head)
            .padding(start = 20.dp, end = 8.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text(
            message,
            style = MaterialTheme.typography.bodyMedium,
            color = c.bg2,
            modifier = Modifier.weight(1f).padding(vertical = 14.dp),
        )
        if (actionLabel != null) {
            // The pill is drawn small; the 48 dp touch target surrounds it. Capitals are visual only:
            // TalkBack (and tests) get the label as written, so "Undo" isn't spelt out.
            Box(
                Modifier
                    .minimumInteractiveComponentSize()
                    .semantics { contentDescription = actionLabel }
                    .clickable(role = Role.Button, onClick = onAction),
                contentAlignment = Alignment.Center,
            ) {
                Text(
                    actionLabel.uppercase(),
                    style = Stagecraft.type.monoLabel,
                    color = c.onGold,
                    modifier = Modifier
                        .clearAndSetSemantics {}
                        .clip(CircleShape)
                        .background(c.gold)
                        .padding(horizontal = 14.dp, vertical = 8.dp),
                )
            }
        }
    }
}

private val SnackbarShape = RoundedCornerShape(16.dp)

@StagePreviews
@Composable
private fun TicketSnackbarPreview() = NamesTheme {
    Box(Modifier.background(Stagecraft.colors.bg)) {
        TicketSnackbar(message = "Year 4 deleted", actionLabel = "Undo", onAction = {})
    }
}
