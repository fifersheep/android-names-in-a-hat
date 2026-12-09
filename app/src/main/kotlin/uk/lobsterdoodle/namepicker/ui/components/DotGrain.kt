package uk.lobsterdoodle.namepicker.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawWithCache
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PointMode
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import uk.lobsterdoodle.namepicker.ui.theme.NamesTheme
import uk.lobsterdoodle.namepicker.ui.theme.Stagecraft

/**
 * The page's dot grain (bespoke spec "Colour"): [dot] dots every [spacing] in [color]
 * (`Stagecraft.colors.grain`). Decoration only: it adds no semantics. The points are built once per
 * size and drawn in one call.
 */
fun Modifier.dotGrain(color: Color, spacing: Dp = 16.dp, dot: Dp = 1.dp): Modifier = drawWithCache {
    val step = spacing.toPx()
    val half = step / 2
    val (width, height) = size
    val points = buildList {
        var y = half
        while (y < height) {
            var x = half
            while (x < width) {
                add(Offset(x, y))
                x += step
            }
            y += step
        }
    }
    val stroke = dot.toPx()
    onDrawBehind { drawPoints(points, PointMode.Points, color, strokeWidth = stroke, cap = StrokeCap.Round) }
}

@StagePreviews
@Composable
private fun DotGrainPreview() = NamesTheme {
    Box(Modifier.size(160.dp).background(Stagecraft.colors.bg).dotGrain(Stagecraft.colors.grain))
}
