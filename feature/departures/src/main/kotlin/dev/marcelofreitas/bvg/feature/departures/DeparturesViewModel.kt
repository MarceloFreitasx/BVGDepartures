package dev.marcelofreitas.bvg.feature.departures

import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject

@HiltViewModel
class DeparturesViewModel @Inject constructor() : ViewModel() {

    private val _uiState = MutableStateFlow(DeparturesUiState(stopName = "S+U Alexanderplatz"))
    val uiState: StateFlow<DeparturesUiState> = _uiState.asStateFlow()
}
