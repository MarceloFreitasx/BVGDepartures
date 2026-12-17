package dev.marcelofreitas.bvg.core.designsystem.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import dev.marcelofreitas.bvg.core.designsystem.theme.BVGDeparturesTheme
import dev.marcelofreitas.bvg.core.designsystem.theme.Spacing
import dev.marcelofreitas.bvg.core.designsystem.theme.extendedColors

sealed interface ChipStatus {
    data class Delayed(val minutes: Int) : ChipStatus
    data object Cancelled : ChipStatus
}

private data class ChipStyle(
    val container: Color,
    val content: Color,
    val horizontalPadding: Dp,
)

@Composable
fun StatusChip(
    status: ChipStatus,
    modifier: Modifier = Modifier,
) {
    val style = when (status) {
        is ChipStatus.Delayed -> ChipStyle(
            container = MaterialTheme.extendedColors.delayContainer,
            content = MaterialTheme.extendedColors.onDelayContainer,
            horizontalPadding = 6.dp,
        )

        ChipStatus.Cancelled -> ChipStyle(
            container = MaterialTheme.colorScheme.errorContainer,
            content = MaterialTheme.colorScheme.onErrorContainer,
            horizontalPadding = Spacing.small,
        )
    }
    val label = when (status) {
        is ChipStatus.Delayed -> "+${status.minutes}"
        ChipStatus.Cancelled -> "Cancelled"
    }
    Box(
        modifier = modifier
            .background(color = style.container, shape = RoundedCornerShape(6.dp))
            .padding(horizontal = style.horizontalPadding),
        contentAlignment = Alignment.Center,
    ) {
        Text(
            label,
            color = style.content,
            style = MaterialTheme.typography.labelSmall.copy(fontFeatureSettings = "tnum"),
            maxLines = 1,
        )
    }
}

@Preview
@Composable
private fun StatusChipPreview() {
    BVGDeparturesTheme {
        Column(
            verticalArrangement = Arrangement.spacedBy(Spacing.small)
        ) {
            StatusChip(ChipStatus.Delayed(minutes = 3))
            StatusChip(ChipStatus.Delayed(minutes = 12))
            StatusChip(ChipStatus.Cancelled)
        }
    }
}

@Preview
@Composable
private fun StatusChipDarkPreview() {
    BVGDeparturesTheme(
        darkTheme = true
    ) {
        Column(
            verticalArrangement = Arrangement.spacedBy(Spacing.small)
        ) {
            StatusChip(ChipStatus.Delayed(minutes = 3))
            StatusChip(ChipStatus.Delayed(minutes = 12))
            StatusChip(ChipStatus.Cancelled)
        }
    }
}
