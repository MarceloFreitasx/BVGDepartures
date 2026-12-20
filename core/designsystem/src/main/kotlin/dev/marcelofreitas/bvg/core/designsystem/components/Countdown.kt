package dev.marcelofreitas.bvg.core.designsystem.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.em
import androidx.compose.ui.unit.sp
import dev.marcelofreitas.bvg.core.designsystem.theme.BVGDeparturesTheme
import dev.marcelofreitas.bvg.core.designsystem.theme.Spacing
import dev.marcelofreitas.bvg.core.designsystem.theme.extendedColors

enum class CountdownSize(
    val numberSize: TextUnit,
    val unitSize: TextUnit,
    val unitWeight: FontWeight,
    val letterSpacing: TextUnit,
) {
    Large(64.sp, 20.sp, FontWeight.Bold, (-0.04).em),
    Medium(28.sp, 14.sp, FontWeight.SemiBold, (-0.02).em),
    Small(20.sp, 12.sp, FontWeight.SemiBold, (-0.02).em),
}

@Composable
fun Countdown(
    minutes: Int,
    modifier: Modifier = Modifier,
    size: CountdownSize = CountdownSize.Small,
    color: Color = MaterialTheme.colorScheme.onSurface,
) {
    val numberStyle = MaterialTheme.typography.displayLarge.copy(
        fontSize = size.numberSize,
        lineHeight = size.numberSize,
        letterSpacing = size.letterSpacing,
    )
    val description = if (minutes < 1) "Now" else "in $minutes minutes"

    Row(
        modifier = modifier.clearAndSetSemantics { contentDescription = description },
        horizontalArrangement = Arrangement.spacedBy(Spacing.extraSmall),
    ) {
        if (minutes < 1) {
            Text(
                "Now",
                modifier = Modifier.alignByBaseline(),
                color = color,
                style = numberStyle,
            )
        } else {
            Text(
                "$minutes",
                modifier = Modifier.alignByBaseline(),
                color = color,
                style = numberStyle,
            )
            Text(
                "min",
                modifier = Modifier.alignByBaseline(),
                color = color,
                style = MaterialTheme.typography.labelLarge.copy(
                    fontSize = size.unitSize,
                    fontWeight = size.unitWeight,
                ),
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun CountdownPreview() {
    BVGDeparturesTheme {
        Column(
            verticalArrangement = Arrangement.spacedBy(Spacing.small)
        ) {
            Box(
                modifier = Modifier
                    .background(
                        MaterialTheme.extendedColors.hero,
                        shape = RoundedCornerShape(8.dp)
                    )
                    .padding(Spacing.small)
            ) {
                Countdown(2, size = CountdownSize.Large, color = Color.White)
            }
            Countdown(8, size = CountdownSize.Medium)
            Countdown(3, size = CountdownSize.Small)
            Countdown(0, size = CountdownSize.Small)
        }
    }
}

@Preview(showBackground = true, fontScale = 2f)
@Composable
private fun CountdownFontScalePreview() {
    BVGDeparturesTheme {
        Countdown(12, size = CountdownSize.Small)
    }
}
