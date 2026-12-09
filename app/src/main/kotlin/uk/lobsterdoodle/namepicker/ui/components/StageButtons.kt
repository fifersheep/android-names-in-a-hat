package uk.lobsterdoodle.namepicker.ui.components

import androidx.compose.animation.core.animateDpAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.Text
import androidx.compose.material3.ripple
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import uk.lobsterdoodle.namepicker.R
import uk.lobsterdoodle.namepicker.ui.theme.NamesTheme
import uk.lobsterdoodle.namepicker.ui.theme.Stagecraft

/** Height of the hard bottom edge under gold and ink buttons (bespoke spec "Shape and material"). */
private val Edge = 4.dp

/** How far the face moves down when pressed. */
private val PressDepth = 3.dp

/** Minimum height of a button face. */
val StageButtonHeight = 56.dp

/**
 * A full-pill Stagecraft button. Gold and ink have a hard bottom edge that the face presses down onto.
 * The edge is drawn with [drawBehind], not elevation, so it doesn't vary with Android's shadows. The
 * layout reserves the edge's height in every variant, so swapping variants doesn't shift the layout.
 */
@Composable
private fun PressableButton(
    onClick: () -> Unit,
    fill: Color,
    content: Color,
    edge: Color?,
    outline: Color?,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    label: @Composable RowScope.() -> Unit,
) {
    val interaction = remember { MutableInteractionSource() }
    val pressed by interaction.collectIsPressedAsState()
    val depth by animateDpAsState(if (pressed && enabled) PressDepth else 0.dp, Stagecraft.springs.effect(), label = "press")
    Box(
        modifier
            .alpha(if (enabled) 1f else 0.38f)
            .drawBehind {
                if (edge == null) return@drawBehind
                val e = Edge.toPx()
                val h = size.height - e
                drawRoundRect(edge, topLeft = Offset(0f, e), size = Size(size.width, h), cornerRadius = CornerRadius(h / 2))
            }
            .padding(bottom = Edge),
        // The caller's fill/weight/height reaches the face, so face and edge are always the same size.
        propagateMinConstraints = true,
    ) {
        Row(
            Modifier
                .offset { IntOffset(0, depth.roundToPx()) }
                .defaultMinSize(minHeight = StageButtonHeight)
                .clip(CircleShape)
                .background(fill)
                .then(if (outline != null) Modifier.border(2.dp, outline, CircleShape) else Modifier)
                .clickable(interaction, ripple(color = content), enabled = enabled, role = Role.Button, onClick = onClick)
                .padding(horizontal = 24.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp, Alignment.CenterHorizontally),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            CompositionLocalProvider(LocalContentColor provides content) { label() }
        }
    }
}

@Composable
private fun ButtonLabel(text: String, icon: Painter?, color: Color) {
    if (icon != null) Icon(icon, contentDescription = null, tint = color, modifier = Modifier.size(22.dp))
    Text(text, style = Stagecraft.type.button, color = color)
}

/** Gold button: New list, Add names, Put back in the hat, Draw n more. */
@Composable
fun GoldButton(text: String, onClick: () -> Unit, modifier: Modifier = Modifier, icon: Painter? = null, enabled: Boolean = true) {
    val c = Stagecraft.colors
    PressableButton(onClick, fill = c.gold, content = c.onGold, edge = c.brass, outline = null, modifier, enabled) {
        ButtonLabel(text, icon, c.onGold)
    }
}

/** Ink button: Done on Edit list. */
@Composable
fun InkButton(text: String, onClick: () -> Unit, modifier: Modifier = Modifier, icon: Painter? = null, enabled: Boolean = true) {
    val c = Stagecraft.colors
    PressableButton(onClick, fill = c.head, content = c.bg2, edge = InkEdge, outline = null, modifier, enabled) {
        ButtonLabel(text, icon, c.bg2)
    }
}

/**
 * Ghost button: a 2 dp outline in the text colour. Cancel; Done on the stage (pass
 * `color = Stagecraft.colors.dockOn` there).
 */
@Composable
fun GhostButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    color: Color = Stagecraft.colors.head,
    icon: Painter? = null,
    enabled: Boolean = true,
) {
    PressableButton(onClick, fill = Color.Transparent, content = color, edge = null, outline = color, modifier, enabled) {
        ButtonLabel(text, icon, color)
    }
}

/** 35% black, the ink button's edge. */
private val InkEdge = Color.Black.copy(alpha = 0.35f)

@StagePreviews
@Composable
private fun StageButtonsPreview() = NamesTheme {
    Column(
        Modifier.background(Stagecraft.colors.bg).padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        GoldButton("New list", {}, icon = painterResource(R.drawable.ic_add))
        GoldButton("Draw 2 more", {}, enabled = false)
        InkButton("Done", {})
        GhostButton("Cancel", {})
    }
}

/** Ghost on the stage, where the text colour is dockOn. */
@StagePreviews
@Composable
private fun GhostOnStagePreview() = NamesTheme {
    Box(Modifier.background(Stagecraft.colors.stage).padding(16.dp)) {
        GhostButton("Done", {}, color = Stagecraft.colors.dockOn)
    }
}
