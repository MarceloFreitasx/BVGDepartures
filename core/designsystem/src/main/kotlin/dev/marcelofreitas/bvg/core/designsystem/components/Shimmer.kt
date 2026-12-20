package dev.marcelofreitas.bvg.core.designsystem.components

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.State
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.BlendMode
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.CompositingStrategy
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.luminance

@Composable
fun rememberShimmer(durationMillis: Int = 1200): State<Float> {
    val transition = rememberInfiniteTransition(label = "shimmer")
    return transition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(tween(durationMillis, easing = LinearEasing)),
        label = "shimmer",
    )
}

@Composable
fun shimmerHighlight(): Color {
    val isLight = MaterialTheme.colorScheme.surface.luminance() > 0.5f
    return Color.White.copy(alpha = if (isLight) 0.7f else 0.08f)
}

fun Modifier.shimmer(progress: State<Float>, highlight: Color): Modifier = this
    .graphicsLayer(compositingStrategy = CompositingStrategy.Offscreen)
    .drawWithContent {
        drawContent()
        val band = size.width * 0.4f
        val center = -band + (size.width + 2 * band) * progress.value
        drawRect(
            brush = Brush.linearGradient(
                colors = listOf(Color.Transparent, highlight, Color.Transparent),
                start = Offset(center - band, 0f),
                end = Offset(center + band, 0f),
            ),
            blendMode = BlendMode.SrcAtop,
        )
    }
