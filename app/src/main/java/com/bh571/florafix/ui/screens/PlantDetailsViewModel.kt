package com.bh571.florafix.ui.screens

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.bh571.florafix.data.di.DatabaseModule
import com.bh571.florafix.domain.model.CareLog
import com.bh571.florafix.domain.model.Plant
import com.bh571.florafix.domain.repository.PlantRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

data class PlantDetailsUiState(
    val plant: Plant? = null,
    val logs: List<CareLog> = emptyList(),
    val isLoading: Boolean = true
)

class PlantDetailsViewModel(context: Context) : ViewModel() {
    private val repository: PlantRepository = DatabaseModule.providePlantRepository(context)

    private val _uiState = MutableStateFlow(PlantDetailsUiState())
    val uiState: StateFlow<PlantDetailsUiState> = _uiState.asStateFlow()

    fun loadPlant(plantId: String) {
        viewModelScope.launch {
            repository.getAllPlants().collectLatest { plants ->
                val plant = plants.find { it.id == plantId }
                _uiState.value = _uiState.value.copy(plant = plant, isLoading = false)
            }
        }
        viewModelScope.launch {
            repository.getCareLogsForPlant(plantId).collectLatest { logs ->
                _uiState.value = _uiState.value.copy(logs = logs)
            }
        }
    }

    fun addCareAction(action: String) {
        val plant = _uiState.value.plant ?: return
        viewModelScope.launch {
            val log = CareLog(
                plantId = plant.id,
                action = action,
                date = System.currentTimeMillis()
            )
            repository.insertCareLog(log)
        }
    }
}
