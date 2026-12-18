package dev.marcelofreitas.bvg.core.designsystem.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import dev.marcelofreitas.bvg.core.designsystem.theme.BVGDeparturesTheme
import dev.marcelofreitas.bvg.core.designsystem.theme.BvgIcons
import dev.marcelofreitas.bvg.core.designsystem.theme.Spacing
import dev.marcelofreitas.bvg.core.designsystem.theme.extendedColors
import java.time.LocalTime
import java.time.format.DateTimeFormatter

private val savedTimeFormatter = DateTimeFormatter.ofPattern("HH:mm")

sealed interface LiveStatus {
    data object Live : LiveStatus
    data object OnTime : LiveStatus
    data class Saved(val time: LocalTime) : LiveStatus
}

@Composable
fun LiveIndicator(
    status: LiveStatus,
    modifier: Modifier = Modifier
) {
    when (status) {
        LiveStatus.Live -> LiveBadge("Live", MaterialTheme.extendedColors.live, modifier)
        LiveStatus.OnTime -> LiveBadge("On time", MaterialTheme.extendedColors.onHeroLive, modifier)
        is LiveStatus.Saved -> SavedBadge(modifier, status.time)
    }
}

@Composable
private fun LiveBadge(label: String, color: Color, modifier: Modifier) {
    Row(
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(2.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Box(
            modifier = Modifier
                .size(13.dp)
                .background(
                    color.copy(alpha = 0.2f),
                    CircleShape
                ),
            contentAlignment = Alignment.Center
        ) {
            Box(
                modifier = Modifier
                    .size(8.dp)
                    .background(
                        color,
                        CircleShape
                    )
            )
        }
        Text(
            label.uppercase(),
            color = color,
            style = MaterialTheme.typography.labelSmall
        )
    }
}

@Composable
private fun SavedBadge(modifier: Modifier, time: LocalTime) {
    Row(
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(Spacing.extraSmall),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Icon(
            painter = painterResource(BvgIcons.WifiOff),
            contentDescription = null,
            tint = MaterialTheme.extendedColors.onHeroVariant,
            modifier = Modifier.size(14.dp),
        )
        Text(
            "Saved ${time.format(savedTimeFormatter)}".uppercase(),
            color = MaterialTheme.extendedColors.onHeroVariant,
            style = MaterialTheme.typography.labelSmall
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun LiveIndicatorPreview() {
    BVGDeparturesTheme {
        Column(
            verticalArrangement = Arrangement.spacedBy(Spacing.extraSmall)
        ) {
            LiveIndicator(LiveStatus.Live)
            Box(
                modifier = Modifier
                    .background(
                        MaterialTheme.extendedColors.hero,
                        shape = RoundedCornerShape(12.dp)
                    )
                    .padding(horizontal = 14.dp, vertical = 12.dp)
            ) {
                Column(
                    verticalArrangement = Arrangement.spacedBy(Spacing.small)
                ) {
                    LiveIndicator(LiveStatus.OnTime)
                    LiveIndicator(LiveStatus.Saved(LocalTime.NOON))
                }
            }
        }
    }
}
