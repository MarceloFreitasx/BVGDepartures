package dev.marcelofreitas.bvg.feature.departures.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import dev.marcelofreitas.bvg.core.designsystem.components.BadgeSize
import dev.marcelofreitas.bvg.core.designsystem.components.ChipStatus
import dev.marcelofreitas.bvg.core.designsystem.components.Countdown
import dev.marcelofreitas.bvg.core.designsystem.components.LineBadge
import dev.marcelofreitas.bvg.core.designsystem.components.StatusChip
import dev.marcelofreitas.bvg.core.designsystem.theme.BVGDeparturesTheme
import dev.marcelofreitas.bvg.core.designsystem.theme.Spacing
import dev.marcelofreitas.bvg.feature.departures.model.DepartureStatus
import dev.marcelofreitas.bvg.feature.departures.model.DepartureUi
import java.time.LocalTime
import java.time.format.DateTimeFormatter

private val timeFormatter = DateTimeFormatter.ofPattern("HH:mm")

@Composable
fun DepartureRow(
    departure: DepartureUi,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val isCancelled = departure.status == DepartureStatus.Cancelled

    Row(
        modifier = modifier
            .clickable(onClick = onClick)
            .heightIn(min = 60.dp)
            .padding(horizontal = Spacing.large, vertical = 10.dp),
        horizontalArrangement = Arrangement.spacedBy(Spacing.medium),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        LineBadge(departure.line, size = BadgeSize.Normal)
        Column(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(2.dp),
        ) {
            Text(
                departure.destination,
                color = if (isCancelled) {
                    MaterialTheme.colorScheme.onSurfaceVariant
                } else {
                    MaterialTheme.colorScheme.onSurface
                },
                style = MaterialTheme.typography.titleSmall,
                textDecoration = if (isCancelled) TextDecoration.LineThrough else null,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
            Text(
                departureDetails(departure),
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                style = MaterialTheme.typography.bodyMedium,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
        }
        DepartureTrailing(departure)
    }
}

private fun departureDetails(departure: DepartureUi) = buildAnnotatedString {
    val planned = departure.plannedTime.format(timeFormatter)
    departure.platform?.let { append("Platform $it") }

    when (val status = departure.status) {
        DepartureStatus.Planned -> Unit
        is DepartureStatus.OnTime -> {
            if (departure.platform != null) append(" · ")
            append(planned)
        }
        is DepartureStatus.Delayed -> {
            if (departure.platform != null) append(" · ")
            withStyle(SpanStyle(textDecoration = TextDecoration.LineThrough)) { append(planned) }
            append(" ")
            append(departure.plannedTime.plusMinutes(status.delayMinutes.toLong()).format(timeFormatter))
        }
        DepartureStatus.Cancelled -> {
            if (departure.platform != null) append(" · ")
            withStyle(SpanStyle(textDecoration = TextDecoration.LineThrough)) { append(planned) }
        }
    }
}

@Composable
private fun DepartureTrailing(departure: DepartureUi) {
    when (val status = departure.status) {
        is DepartureStatus.OnTime -> Countdown(status.minutesUntil)
        is DepartureStatus.Delayed -> Row(
            horizontalArrangement = Arrangement.spacedBy(6.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            StatusChip(ChipStatus.Delayed(status.delayMinutes))
            Countdown(status.minutesUntil)
        }
        DepartureStatus.Cancelled -> StatusChip(ChipStatus.Cancelled)
        DepartureStatus.Planned -> Column(
            horizontalAlignment = Alignment.End,
            verticalArrangement = Arrangement.spacedBy(2.dp),
        ) {
            Text(
                departure.plannedTime.format(timeFormatter),
                style = MaterialTheme.typography.titleSmall.copy(
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    fontFeatureSettings = "tnum",
                ),
            )
            Text(
                "planned",
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                style = MaterialTheme.typography.labelMedium,
            )
        }
    }
}

private val previewDepartures = listOf(
    DepartureUi("U5", "Hönow", "2", LocalTime.of(12, 33), DepartureStatus.OnTime(3)),
    DepartureUi("S7", "Potsdam Hbf", "4", LocalTime.of(12, 35), DepartureStatus.Delayed(8, 3)),
    DepartureUi("RE1", "Brandenburg Hbf", "5", LocalTime.of(12, 44), DepartureStatus.Cancelled),
    DepartureUi("U8", "Wittenau", "3", LocalTime.of(12, 40), DepartureStatus.Planned),
    DepartureUi(
        "M10",
        "S+U Hauptbahnhof via Nordbahnhof und Warschauer Straße",
        null,
        LocalTime.of(12, 41),
        DepartureStatus.OnTime(12),
    ),
)

@Preview(showBackground = true)
@Composable
private fun DepartureRowPreview() {
    BVGDeparturesTheme {
        Column(
            modifier = Modifier.background(MaterialTheme.colorScheme.surface)
        ) {
            previewDepartures.forEach { DepartureRow(it, onClick = {}) }
        }
    }
}

@Preview(showBackground = true, fontScale = 2f)
@Composable
private fun DepartureRowFontScalePreview() {
    BVGDeparturesTheme {
        Column(
            modifier = Modifier.background(MaterialTheme.colorScheme.surface)
        ) {
            DepartureRow(previewDepartures[1], onClick = {})
        }
    }
}
