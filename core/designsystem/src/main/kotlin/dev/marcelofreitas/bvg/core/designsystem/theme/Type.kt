package dev.marcelofreitas.bvg.core.designsystem.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontVariation
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.em
import androidx.compose.ui.unit.sp
import dev.marcelofreitas.bvg.core.designsystem.R

// Inter is one variable font file (res/font/inter.ttf, license in licenses/Inter-OFL.txt).
// Each weight below is the same file with its "wght" axis set.
private fun inter(weight: FontWeight) = Font(
    resId = R.font.inter,
    weight = weight,
    variationSettings = FontVariation.Settings(FontVariation.weight(weight.weight)),
)

val InterFontFamily = FontFamily(
    inter(FontWeight.Normal),
    inter(FontWeight.Medium),
    inter(FontWeight.SemiBold),
    inter(FontWeight.Bold),
    inter(FontWeight.ExtraBold),
)

/** Digits keep the same width, so countdowns don't jump as they change. */
private const val TabularNumbers = "tnum"

private val Default = Typography()

private fun TextStyle.inter() = copy(fontFamily = InterFontFamily)

// Type scale from the design canvas ("Design tokens" board → Type scale · Inter).
// Styles the spec doesn't list keep Material's sizes, in Inter.
val Typography = Typography(
    // Hero minutes
    displayLarge = TextStyle(
        fontFamily = InterFontFamily,
        fontWeight = FontWeight.ExtraBold,
        fontSize = 64.sp,
        lineHeight = 64.sp,
        letterSpacing = (-0.04).em,
        fontFeatureSettings = TabularNumbers,
    ),
    displayMedium = Default.displayMedium.inter(),
    displaySmall = Default.displaySmall.inter(),
    headlineLarge = Default.headlineLarge.inter(),
    headlineMedium = Default.headlineMedium.inter(),
    // Home title
    headlineSmall = TextStyle(
        fontFamily = InterFontFamily,
        fontWeight = FontWeight.ExtraBold,
        fontSize = 28.sp,
        lineHeight = 34.sp,
    ),
    // Empty and error titles, minutes in rows
    titleLarge = TextStyle(
        fontFamily = InterFontFamily,
        fontWeight = FontWeight.Bold,
        fontSize = 22.sp,
        lineHeight = 28.sp,
        fontFeatureSettings = TabularNumbers,
    ),
    // Top app bar, hero destination
    titleMedium = TextStyle(
        fontFamily = InterFontFamily,
        fontWeight = FontWeight.Bold,
        fontSize = 20.sp,
        lineHeight = 28.sp,
    ),
    // Row destination, stop names
    titleSmall = TextStyle(
        fontFamily = InterFontFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize = 15.sp,
        lineHeight = 20.sp,
    ),
    // Search field, body
    bodyLarge = TextStyle(
        fontFamily = InterFontFamily,
        fontWeight = FontWeight.Normal,
        fontSize = 16.sp,
        lineHeight = 24.sp,
    ),
    // Platform, planned time, captions
    bodyMedium = TextStyle(
        fontFamily = InterFontFamily,
        fontWeight = FontWeight.Normal,
        fontSize = 13.sp,
        lineHeight = 18.sp,
        fontFeatureSettings = TabularNumbers,
    ),
    bodySmall = Default.bodySmall.inter(),
    // Buttons, chips
    labelLarge = TextStyle(
        fontFamily = InterFontFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize = 14.sp,
        lineHeight = 20.sp,
    ),
    labelMedium = Default.labelMedium.inter(),
    // Group headers, "Next departure" (write the text in caps where it's used)
    labelSmall = TextStyle(
        fontFamily = InterFontFamily,
        fontWeight = FontWeight.Bold,
        fontSize = 12.sp,
        lineHeight = 16.sp,
        letterSpacing = 0.04.em,
    ),
)
