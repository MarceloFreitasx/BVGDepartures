package dev.marcelofreitas.bvg.core.designsystem.theme

import androidx.compose.material3.ColorScheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.ui.graphics.Color

// Color roles from the design canvas ("Design tokens" board → Color roles).
// Roles the spec doesn't list (secondary*, surfaceVariant, surfaceContainerLow/Lowest/Highest)
// are mapped to the closest spec token so Material 3 components (e.g. FilterChip, which
// uses secondaryContainer) never fall back to the baseline purple.

internal val LightColors: ColorScheme = lightColorScheme(
    primary = Color(0xFF3346D3),
    onPrimary = Color(0xFFFFFFFF),
    primaryContainer = Color(0xFFDFE3FF),
    onPrimaryContainer = Color(0xFF0E1A6B),
    secondary = Color(0xFF3346D3),
    onSecondary = Color(0xFFFFFFFF),
    secondaryContainer = Color(0xFFDFE3FF),
    onSecondaryContainer = Color(0xFF0E1A6B),
    background = Color(0xFFF5F6FA),
    onBackground = Color(0xFF12141C),
    surface = Color(0xFFFFFFFF),
    onSurface = Color(0xFF12141C),
    surfaceVariant = Color(0xFFE1E4EE),
    onSurfaceVariant = Color(0xFF4A5063),
    surfaceTint = Color(0xFF3346D3),
    surfaceContainerLowest = Color(0xFFFFFFFF),
    surfaceContainerLow = Color(0xFFF5F6FA),
    surfaceContainer = Color(0xFFE8EBF3),
    surfaceContainerHigh = Color(0xFFE1E4EE),
    surfaceContainerHighest = Color(0xFFE1E4EE),
    outline = Color(0xFF767C90),
    outlineVariant = Color(0xFFE1E4EE),
    errorContainer = Color(0xFFFFDAD6),
    onErrorContainer = Color(0xFF93000A),
)

internal val DarkColors: ColorScheme = darkColorScheme(
    primary = Color(0xFFB9C3FF),
    onPrimary = Color(0xFF0E1A6B),
    primaryContainer = Color(0xFF2B3478),
    onPrimaryContainer = Color(0xFFDFE3FF),
    secondary = Color(0xFFB9C3FF),
    onSecondary = Color(0xFF0E1A6B),
    secondaryContainer = Color(0xFF2B3478),
    onSecondaryContainer = Color(0xFFDFE3FF),
    background = Color(0xFF0E1017),
    onBackground = Color(0xFFE7E9F2),
    surface = Color(0xFF171A23),
    onSurface = Color(0xFFE7E9F2),
    surfaceVariant = Color(0xFF262B38),
    onSurfaceVariant = Color(0xFFA9AEC2),
    surfaceTint = Color(0xFFB9C3FF),
    surfaceContainerLowest = Color(0xFF0E1017),
    surfaceContainerLow = Color(0xFF171A23),
    surfaceContainer = Color(0xFF1C202B),
    surfaceContainerHigh = Color(0xFF262B38),
    surfaceContainerHighest = Color(0xFF262B38),
    outline = Color(0xFF8A90A6),
    outlineVariant = Color(0xFF2C3140),
    errorContainer = Color(0xFF5C1612),
    onErrorContainer = Color(0xFFFFDAD6),
)
