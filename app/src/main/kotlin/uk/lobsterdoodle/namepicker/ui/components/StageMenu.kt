package uk.lobsterdoodle.namepicker.ui.components

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import uk.lobsterdoodle.namepicker.R
import uk.lobsterdoodle.namepicker.ui.theme.NamesTheme
import uk.lobsterdoodle.namepicker.ui.theme.Stagecraft

/** Stagecraft menu (bespoke spec "Buttons, snackbar, menus"): `bg2`, 16 dp corners. */
@Composable
fun StageMenu(
    expanded: Boolean,
    onDismissRequest: () -> Unit,
    modifier: Modifier = Modifier,
    content: @Composable ColumnScope.() -> Unit,
) {
    DropdownMenu(
        expanded = expanded,
        onDismissRequest = onDismissRequest,
        modifier = modifier,
        shape = RoundedCornerShape(16.dp),
        containerColor = Stagecraft.colors.bg2,
        content = content,
    )
}

/** A 48 dp menu item with an icon. */
@Composable
fun StageMenuItem(text: String, icon: Painter, onClick: () -> Unit, modifier: Modifier = Modifier) {
    val c = Stagecraft.colors
    DropdownMenuItem(
        text = { Text(text, style = MaterialTheme.typography.bodyLarge, color = c.ink) },
        leadingIcon = { Icon(icon, contentDescription = null, tint = c.head) },
        onClick = onClick,
        modifier = modifier.heightIn(min = 48.dp),
    )
}

@StagePreviews
@Composable
private fun StageMenuPreview() = NamesTheme {
    Box {
        StageMenu(expanded = true, onDismissRequest = {}) {
            StageMenuItem("Sort", painterResource(R.drawable.ic_sort), {})
            StageMenuItem("Delete", painterResource(R.drawable.ic_delete), {})
        }
    }
}
