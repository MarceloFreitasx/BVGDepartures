package dev.marcelofreitas.bvg.core.designsystem.theme

import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color

/** App-specific color roles that Material 3's ColorScheme doesn't have ("custom" rows in the spec). */
@Immutable
data class ExtendedColors(
    /** Next-departure hero card, map pins. */
    val hero: Color,
    /** Secondary text on [hero]. */
    val onHeroVariant: Color,
    val onHeroLive: Color,
    val heroAction: Color,
    /** Live dot, "On time". */
    val live: Color,
    /** "+3" delay chip, offline banner. */
    val delayContainer: Color,
    val onDelayContainer: Color,
)

internal val LightExtendedColors = ExtendedColors(
    hero = Color(0xFF161A2C),
    onHeroVariant = Color(0xFFC4C8D8),
    onHeroLive = Color(0xFF5BD69A),
    heroAction = Color(0xFF2A3150),
    live = Color(0xFF0E7A4F),
    delayContainer = Color(0xFFFFE7C2),
    onDelayContainer = Color(0xFF7A4300),
)

internal val DarkExtendedColors = ExtendedColors(
    hero = Color(0xFF1F2540),
    onHeroVariant = Color(0xFFC4C8D8),
    onHeroLive = Color(0xFF5BD69A),
    heroAction = Color(0xFF2A3150),
    live = Color(0xFF5BD69A),
    delayContainer = Color(0xFF4A2E00),
    onDelayContainer = Color(0xFFFFD597),
)

internal val LocalExtendedColors = staticCompositionLocalOf { LightExtendedColors }
