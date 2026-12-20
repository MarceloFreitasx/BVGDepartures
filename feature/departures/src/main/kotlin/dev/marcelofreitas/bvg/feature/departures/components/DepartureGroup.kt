package dev.marcelofreitas.bvg.feature.departures.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.em
import dev.marcelofreitas.bvg.core.designsystem.theme.BVGDeparturesTheme
import dev.marcelofreitas.bvg.core.designsystem.theme.Spacing
import dev.marcelofreitas.bvg.feature.departures.model.DepartureStatus
import dev.marcelofreitas.bvg.feature.departures.model.DepartureUi
import java.time.LocalTime

@Composable
fun DepartureGroup(
    title: String,
    departures: List<DepartureUi>,
    onDepartureClick: (DepartureUi) -> Unit,
    modifier: Modifier = Modifier,
    detail: String? = null,
) {
    Column(modifier = modifier) {
        Row(
            modifier = Modifier
                .heightIn(min = 36.dp)
                .padding(horizontal = Spacing.extraSmall)
                .semantics { heading() },
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Text(
                title.uppercase(),
                modifier = Modifier.weight(1f),
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                style = MaterialTheme.typography.labelSmall.copy(letterSpacing = 0.06.em),
            )
            if (detail != null) {
                Text(
                    detail,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    style = MaterialTheme.typography.labelSmall.copy(
                        fontWeight = FontWeight.SemiBold,
                        letterSpacing = 0.02.em,
                    ),
                )
            }
        }
        Surface(
            shape = RoundedCornerShape(20.dp),
            color = MaterialTheme.colorScheme.surface,
        ) {
            Column {
                departures.forEachIndexed { index, departure ->
                    if (index > 0) {
                        HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
                    }
                    DepartureRow(departure, onClick = { onDepartureClick(departure) })
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun DepartureGroupPreview() {
    BVGDeparturesTheme {
        Column(
            modifier = Modifier
                .background(MaterialTheme.colorScheme.background)
                .padding(Spacing.large),
            verticalArrangement = Arrangement.spacedBy(Spacing.large),
        ) {
            DepartureGroup(
                title = "U-Bahn",
                detail = "Platforms 1–3",
                departures = listOf(
                    DepartureUi(
                        "U5",
                        "Hönow",
                        "2",
                        LocalTime.of(12, 33),
                        DepartureStatus.OnTime(3)
                    ),
                    DepartureUi(
                        "U8",
                        "Wittenau",
                        "3",
                        LocalTime.of(12, 40),
                        DepartureStatus.OnTime(10)
                    ),
                ),
                onDepartureClick = {},
            )
            DepartureGroup(
                title = "Tram",
                departures = listOf(
                    DepartureUi(
                        "M4",
                        "S Hackescher Markt",
                        null,
                        LocalTime.of(12, 36),
                        DepartureStatus.Delayed(6, 2)
                    ),
                ),
                onDepartureClick = {},
            )
        }
    }
}

@Preview(showBackground = true, uiMode = android.content.res.Configuration.UI_MODE_NIGHT_YES)
@Composable
private fun DepartureGroupDarkPreview() {
    BVGDeparturesTheme(darkTheme = true) {
        Column(
            modifier = Modifier
                .background(MaterialTheme.colorScheme.background)
                .padding(Spacing.large),
        ) {
            DepartureGroup(
                title = "S-Bahn",
                detail = "Platforms 4–5",
                departures = listOf(
                    DepartureUi(
                        "S7",
                        "Potsdam Hbf",
                        "4",
                        LocalTime.of(12, 35),
                        DepartureStatus.Delayed(8, 3)
                    ),
                    DepartureUi(
                        "S5",
                        "Strausberg Nord",
                        "5",
                        LocalTime.of(12, 44),
                        DepartureStatus.Cancelled
                    ),
                ),
                onDepartureClick = {},
            )
        }
    }
}
