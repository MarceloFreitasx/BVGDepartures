package dev.marcelofreitas.bvg.core.designsystem.theme

import androidx.compose.runtime.Immutable
import androidx.compose.ui.graphics.Color

/** Badge colors for one line. [content] is picked per line so the label keeps ≥ 4.5:1 contrast. */
@Immutable
data class LineColor(val container: Color, val content: Color)

/** Line colors from the spec ("Line colours" table). Same in light and dark theme. */
object LineColors {
    private val White = Color(0xFFFFFFFF)
    private val Ink = Color(0xFF111111)

    private val byLine: Map<String, LineColor> = mapOf(
        "U1" to LineColor(Color(0xFF7DAD4C), Ink),
        "U2" to LineColor(Color(0xFFC8391A), White),
        "U5" to LineColor(Color(0xFF7E5330), White),
        "U6" to LineColor(Color(0xFF7D5FA0), White),
        "U8" to LineColor(Color(0xFF224F86), White),
        "S3" to LineColor(Color(0xFF0A4C99), White),
        "S5" to LineColor(Color(0xFFFF5900), Ink),
        "S7" to LineColor(Color(0xFF6F4E9C), White),
        "S41" to LineColor(Color(0xFFA23B1E), White),
        "M4" to LineColor(Color(0xFFBE1414), White),
        "100" to LineColor(Color(0xFFA5027D), White),
        "RE1" to LineColor(Color(0xFF4D5563), White),
    )

    /** Used for any line the spec doesn't list (same as the regional grey). */
    val Default = LineColor(Color(0xFF4D5563), White)

    fun forLine(name: String): LineColor = byLine[name] ?: Default
}
