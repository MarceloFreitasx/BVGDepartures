package dev.marcelofreitas.bvg.feature.departures

import app.cash.turbine.test
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Test

class DeparturesViewModelTest {

    @Test
    fun `initial state shows the default stop`() = runTest {
        val viewModel = DeparturesViewModel()

        viewModel.uiState.test {
            assertEquals("S+U Alexanderplatz", awaitItem().stopName)
        }
    }
}
