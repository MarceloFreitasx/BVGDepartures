package dev.marcelofreitas.bvg.core.designsystem.components

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import dev.marcelofreitas.bvg.core.designsystem.theme.BVGDeparturesTheme
import dev.marcelofreitas.bvg.core.designsystem.theme.Spacing

enum class ProductType(val label: String, val color: Color) {
    S("S", Color(0xFF007734)),
    U("U", Color(0xFF115D91)),
    Tram("Tram", Color(0xFFBE1414)),
    Bus("Bus", Color(0xFFA5027D))
}

@Composable
fun ProductTag(
    type: ProductType,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .border(1.5.dp, color = type.color, shape = RoundedCornerShape(6.dp))
            .padding(horizontal = 6.dp, vertical = Spacing.extraSmall)
    ) {
        Text(
            type.label,
            color = MaterialTheme.colorScheme.onSurface,
            style = MaterialTheme.typography.labelSmall.copy(fontSize = 11.sp)
        )
    }
}

@Preview
@Composable
private fun ProductTagPreview() {
    BVGDeparturesTheme {
        Column(
            verticalArrangement = Arrangement.spacedBy(Spacing.extraSmall)
        ) {
            ProductTag(ProductType.S)
            ProductTag(ProductType.U)
            ProductTag(ProductType.Tram)
            ProductTag(ProductType.Bus)
        }
    }
}

@Preview
@Composable
private fun ProductTagDarkPreview() {
    BVGDeparturesTheme(
        darkTheme = true
    ) {
        Column(
            verticalArrangement = Arrangement.spacedBy(Spacing.extraSmall)
        ) {
            ProductTag(ProductType.S)
            ProductTag(ProductType.U)
            ProductTag(ProductType.Tram)
            ProductTag(ProductType.Bus)
        }
    }
}