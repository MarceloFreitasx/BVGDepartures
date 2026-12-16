package dev.marcelofreitas.bvg.feature.departures

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import dev.marcelofreitas.bvg.core.designsystem.theme.BVGDeparturesTheme

/** Stateful entry point: wires the ViewModel. */
@Composable
fun DeparturesRoute(
    modifier: Modifier = Modifier,
    viewModel: DeparturesViewModel = hiltViewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    DeparturesScreen(uiState = uiState, modifier = modifier)
}

/** Stateless screen: easy to preview and screenshot-test. */
@Composable
fun DeparturesScreen(
    uiState: DeparturesUiState,
    modifier: Modifier = Modifier,
) {
    Box(modifier = modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Text(text = uiState.stopName, style = MaterialTheme.typography.headlineSmall)
    }
}

@Preview(showBackground = true)
@Composable
private fun DeparturesScreenPreview() {
    BVGDeparturesTheme {
        DeparturesScreen(DeparturesUiState(stopName = "S+U Alexanderplatz"))
    }
}
