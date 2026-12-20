package dev.marcelofreitas.bvg.feature.departures.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.em
import androidx.compose.ui.unit.sp
import dev.marcelofreitas.bvg.core.designsystem.components.BadgeSize
import dev.marcelofreitas.bvg.core.designsystem.components.ChipStatus
import dev.marcelofreitas.bvg.core.designsystem.components.Countdown
import dev.marcelofreitas.bvg.core.designsystem.components.CountdownSize
import dev.marcelofreitas.bvg.core.designsystem.components.LineBadge
import dev.marcelofreitas.bvg.core.designsystem.components.LiveIndicator
import dev.marcelofreitas.bvg.core.designsystem.components.LiveStatus
import dev.marcelofreitas.bvg.core.designsystem.components.StatusChip
import dev.marcelofreitas.bvg.core.designsystem.components.rememberShimmer
import dev.marcelofreitas.bvg.core.designsystem.components.shimmer
import dev.marcelofreitas.bvg.core.designsystem.theme.BVGDeparturesTheme
import dev.marcelofreitas.bvg.core.designsystem.theme.BvgIcons
import dev.marcelofreitas.bvg.core.designsystem.theme.Spacing
import dev.marcelofreitas.bvg.core.designsystem.theme.extendedColors
import dev.marcelofreitas.bvg.feature.departures.model.DepartureStatus
import dev.marcelofreitas.bvg.feature.departures.model.DepartureUi
import java.time.LocalTime
import java.time.format.DateTimeFormatter

private val heroTimeFormatter = DateTimeFormatter.ofPattern("HH:mm")
private val heroShape = RoundedCornerShape(28.dp)

@Composable
fun NextDepartureCard(
    departure: DepartureUi,
    following: List<DepartureUi>,
    onRemindClick: () -> Unit,
    modifier: Modifier = Modifier,
    savedAt: LocalTime? = null,
) {
    val status = departure.status
    val isLive = status is DepartureStatus.OnTime || status is DepartureStatus.Delayed

    Column(
        modifier = modifier
            .semantics(mergeDescendants = true) {}
            .background(MaterialTheme.extendedColors.hero, heroShape)
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp),
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Text(
                "Next departure".uppercase(),
                color = MaterialTheme.extendedColors.onHeroVariant,
                style = MaterialTheme.typography.labelSmall.copy(letterSpacing = 0.06.em),
            )
            HeroStatus(status, savedAt)
        }
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(Spacing.medium),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            LineBadge(departure.line, size = BadgeSize.Large)
            Text(
                departure.destination,
                modifier = Modifier.weight(1f),
                color = Color.White,
                style = MaterialTheme.typography.titleMedium.copy(lineHeight = 26.sp),
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
        }
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.Bottom,
        ) {
            HeroTime(departure)
            if (isLive) {
                RemindButton(onRemindClick)
            }
        }
        Text(
            heroFooter(departure, following),
            color = MaterialTheme.extendedColors.onHeroVariant,
            style = MaterialTheme.typography.bodyMedium,
        )
    }
}

@Composable
private fun HeroStatus(status: DepartureStatus, savedAt: LocalTime?) {
    when (status) {
        is DepartureStatus.OnTime -> LiveIndicator(LiveStatus.OnTime)
        is DepartureStatus.Delayed -> StatusChip(ChipStatus.Delayed(status.delayMinutes))
        DepartureStatus.Cancelled -> StatusChip(ChipStatus.Cancelled)
        DepartureStatus.Planned -> savedAt?.let { LiveIndicator(LiveStatus.Saved(it)) }
    }
}

@Composable
private fun HeroTime(departure: DepartureUi) {
    when (val status = departure.status) {
        is DepartureStatus.OnTime ->
            Countdown(status.minutesUntil, size = CountdownSize.Large, color = Color.White)
        is DepartureStatus.Delayed ->
            Countdown(status.minutesUntil, size = CountdownSize.Large, color = Color.White)
        DepartureStatus.Planned, DepartureStatus.Cancelled -> Row(
            horizontalArrangement = Arrangement.spacedBy(Spacing.small),
        ) {
            val isCancelled = status == DepartureStatus.Cancelled
            Text(
                departure.plannedTime.format(heroTimeFormatter),
                modifier = Modifier.alignByBaseline(),
                color = Color.White,
                style = MaterialTheme.typography.displayLarge.copy(
                    fontSize = 56.sp,
                    lineHeight = 56.sp,
                    letterSpacing = (-0.03).em,
                ),
                textDecoration = if (isCancelled) TextDecoration.LineThrough else null,
            )
            Text(
                if (isCancelled) "cancelled" else "planned",
                modifier = Modifier.alignByBaseline(),
                color = MaterialTheme.extendedColors.onHeroVariant,
                style = MaterialTheme.typography.titleSmall,
            )
        }
    }
}

@Composable
private fun RemindButton(onClick: () -> Unit) {
    Button(
        onClick = onClick,
        colors = ButtonDefaults.buttonColors(
            containerColor = MaterialTheme.extendedColors.heroAction,
            contentColor = Color.White,
        ),
        contentPadding = PaddingValues(horizontal = 14.dp),
    ) {
        Icon(
            painter = painterResource(BvgIcons.Notifications),
            contentDescription = null,
            modifier = Modifier.size(18.dp),
        )
        Box(Modifier.width(6.dp))
        Text("Remind me", style = MaterialTheme.typography.labelLarge)
    }
}

private fun heroFooter(departure: DepartureUi, following: List<DepartureUi>): String {
    val platform = departure.platform?.let { "Platform $it" }

    return when (val status = departure.status) {
        is DepartureStatus.OnTime, is DepartureStatus.Delayed -> {
            val delay = (status as? DepartureStatus.Delayed)?.delayMinutes ?: 0
            val expected = departure.plannedTime.plusMinutes(delay.toLong()).format(heroTimeFormatter)
            val nextMinutes = following.mapNotNull {
                when (val next = it.status) {
                    is DepartureStatus.OnTime -> next.minutesUntil
                    is DepartureStatus.Delayed -> next.minutesUntil
                    else -> null
                }
            }
            val then = nextMinutes.takeIf { it.isNotEmpty() }
                ?.joinToString(" · ", prefix = "then ", postfix = " min")
            listOfNotNull(expected, platform, then).joinToString(" · ")
        }
        DepartureStatus.Planned, DepartureStatus.Cancelled -> {
            val then = following.takeIf { it.isNotEmpty() }
                ?.joinToString(" · ", prefix = "then ") { it.plannedTime.format(heroTimeFormatter) }
            listOfNotNull(platform, then).joinToString(" · ")
        }
    }
}

@Composable
fun NextDepartureCardPlaceholder(modifier: Modifier = Modifier) {
    val block = MaterialTheme.extendedColors.heroAction
    val shimmer = rememberShimmer()

    Column(
        modifier = modifier
            .clearAndSetSemantics {}
            .background(MaterialTheme.extendedColors.hero, heroShape)
            .shimmer(shimmer, Color.White.copy(alpha = 0.08f))
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(Spacing.large),
    ) {
        PlaceholderBlock(block, 110.dp, 12.dp, 6.dp)
        Row(
            horizontalArrangement = Arrangement.spacedBy(Spacing.medium),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            PlaceholderBlock(block, 60.dp, 40.dp, 8.dp)
            PlaceholderBlock(block, 150.dp, 20.dp, 6.dp)
        }
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.Bottom,
        ) {
            PlaceholderBlock(block, 96.dp, 56.dp, 12.dp)
            PlaceholderBlock(block, 120.dp, 40.dp, 20.dp)
        }
    }
}

@Composable
private fun PlaceholderBlock(color: Color, width: Dp, height: Dp, radius: Dp) {
    Box(
        Modifier
            .size(width = width, height = height)
            .background(color, RoundedCornerShape(radius))
    )
}

private val previewFollowing = listOf(
    DepartureUi("U2", "S+U Pankow", "1", LocalTime.of(12, 37), DepartureStatus.OnTime(7)),
    DepartureUi("U2", "S+U Pankow", "1", LocalTime.of(12, 42), DepartureStatus.OnTime(12)),
)

@Preview(showBackground = true)
@Composable
private fun NextDepartureCardPreview() {
    BVGDeparturesTheme {
        Column(
            modifier = Modifier.padding(Spacing.large),
            verticalArrangement = Arrangement.spacedBy(Spacing.large),
        ) {
            NextDepartureCard(
                departure = DepartureUi(
                    "U2",
                    "S+U Pankow",
                    "1",
                    LocalTime.of(12, 32),
                    DepartureStatus.OnTime(2)
                ),
                following = previewFollowing,
                onRemindClick = {},
            )
            NextDepartureCard(
                departure = DepartureUi(
                    "U2",
                    "S+U Pankow",
                    "1",
                    LocalTime.of(12, 32),
                    DepartureStatus.Planned
                ),
                following = previewFollowing.map { it.copy(status = DepartureStatus.Planned) },
                onRemindClick = {},
                savedAt = LocalTime.of(12, 30),
            )
            NextDepartureCardPlaceholder(Modifier.fillMaxWidth())
        }
    }
}

@Preview(showBackground = true, fontScale = 2f)
@Composable
private fun NextDepartureCardFontScalePreview() {
    BVGDeparturesTheme {
        NextDepartureCard(
            departure = DepartureUi(
                "U2",
                "S+U Pankow",
                "1",
                LocalTime.of(12, 35),
                DepartureStatus.Delayed(5, 3)
            ),
            following = previewFollowing,
            onRemindClick = {},
            modifier = Modifier.padding(Spacing.large),
        )
    }
}
