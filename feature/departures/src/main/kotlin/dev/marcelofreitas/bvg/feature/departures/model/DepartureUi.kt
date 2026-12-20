package dev.marcelofreitas.bvg.feature.departures.model

import java.time.LocalTime

data class DepartureUi(
    val line: String,
    val destination: String,
    val platform: String?,
    val plannedTime: LocalTime,
    val status: DepartureStatus,
)

sealed interface DepartureStatus {
    data class OnTime(val minutesUntil: Int) : DepartureStatus
    data class Delayed(val minutesUntil: Int, val delayMinutes: Int) : DepartureStatus
    data object Cancelled : DepartureStatus
    data object Planned : DepartureStatus
}
