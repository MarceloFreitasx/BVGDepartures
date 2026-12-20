package dev.marcelofreitas.bvg.feature.departures.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import dev.marcelofreitas.bvg.core.designsystem.components.rememberShimmer
import dev.marcelofreitas.bvg.core.designsystem.components.shimmer
import dev.marcelofreitas.bvg.core.designsystem.components.shimmerHighlight
import dev.marcelofreitas.bvg.core.designsystem.theme.BVGDeparturesTheme
import dev.marcelofreitas.bvg.core.designsystem.theme.Spacing

@Composable
fun DepartureRowPlaceholder(modifier: Modifier = Modifier) {
    val strong = MaterialTheme.colorScheme.outlineVariant
    val soft = MaterialTheme.colorScheme.surfaceContainer
    val shimmer = rememberShimmer()

    Row(
        modifier = modifier
            .clearAndSetSemantics {}
            .shimmer(shimmer, shimmerHighlight())
            .heightIn(min = 60.dp)
            .padding(horizontal = Spacing.large, vertical = 10.dp),
        horizontalArrangement = Arrangement.spacedBy(Spacing.medium),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Box(
            Modifier
                .size(width = 44.dp, height = 28.dp)
                .background(strong, RoundedCornerShape(6.dp))
        )
        Column(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(6.dp),
        ) {
            Box(
                Modifier
                    .fillMaxWidth(0.7f)
                    .height(14.dp)
                    .background(strong, RoundedCornerShape(8.dp))
            )
            Box(
                Modifier
                    .fillMaxWidth(0.4f)
                    .height(12.dp)
                    .background(soft, RoundedCornerShape(6.dp))
            )
        }
        Box(
            Modifier
                .size(width = 44.dp, height = 22.dp)
                .background(strong, RoundedCornerShape(8.dp))
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun DepartureRowPlaceholderPreview() {
    BVGDeparturesTheme {
        Column(
            modifier = Modifier.background(MaterialTheme.colorScheme.surface)
        ) {
            repeat(3) { DepartureRowPlaceholder() }
        }
    }
}
