package dev.marcelofreitas.bvg.core.designsystem.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.sizeIn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import dev.marcelofreitas.bvg.core.designsystem.theme.BVGDeparturesTheme
import dev.marcelofreitas.bvg.core.designsystem.theme.LineColors
import dev.marcelofreitas.bvg.core.designsystem.theme.Spacing

enum class BadgeSize(val minWidth: Dp, val height: Dp) {
    Small(34.dp, height = 22.dp),
    Normal(44.dp, height = 28.dp),
    Large(60.dp, height = 40.dp)
}

enum class BadgeShape(val shape: Shape) {
    Square(RoundedCornerShape(4.dp)),
    Pill(CircleShape),
    Rounded(RoundedCornerShape(8.dp))
}

@Composable
fun LineBadge(
    line: String,
    modifier: Modifier = Modifier,
    size: BadgeSize = BadgeSize.Normal,
    shape: BadgeShape = BadgeShape.Square,
) {
    val lineColor = LineColors.forLine(line)
    val textStyle = when (size) {
        BadgeSize.Small -> MaterialTheme.typography.labelSmall
        BadgeSize.Normal -> MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold)
        BadgeSize.Large -> MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.ExtraBold)
    }

    Box(
        modifier = modifier
            .height(size.height)
            .sizeIn(minWidth = size.minWidth)
            .background(
                color = lineColor.container, shape = shape.shape
            )
            .padding(horizontal = Spacing.small),

        contentAlignment = Alignment.Center
    ) {
        Text(
            line,
            color = lineColor.content,
            style = textStyle,
            maxLines = 1
        )
    }
}

@Preview
@Composable
private fun LineBadgePreview() {
    BVGDeparturesTheme {
        Column(
            verticalArrangement = Arrangement.spacedBy(Spacing.extraSmall)
        ) {
            LineBadge("U1", size = BadgeSize.Small)
            LineBadge("U2")
            LineBadge("U3", size = BadgeSize.Large)
            LineBadge("S5", shape = BadgeShape.Pill)
            LineBadge("S41", shape = BadgeShape.Pill, size = BadgeSize.Large)
            LineBadge("M4", shape = BadgeShape.Rounded)
            LineBadge("100", shape = BadgeShape.Rounded)
            LineBadge("RE1", shape = BadgeShape.Rounded)
        }
    }
}