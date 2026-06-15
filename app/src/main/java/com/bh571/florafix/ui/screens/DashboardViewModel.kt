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

data class DashboardUiState(
    val plants: List<Plant> = emptyList(),
    val recentLogs: List<CareLog> = emptyList(),
    val isLoading: Boolean = true
)

class DashboardViewModel(context: Context) : ViewModel() {
    private val repository: PlantRepository = DatabaseModule.providePlantRepository(context)

    private val _uiState = MutableStateFlow(DashboardUiState())
    val uiState: StateFlow<DashboardUiState> = _uiState.asStateFlow()

    init {
        loadData()
    }

    private fun loadData() {
        viewModelScope.launch {
            repository.getAllPlants().collectLatest { plants ->
                _uiState.value = _uiState.value.copy(plants = plants, isLoading = false)
            }
        }
        viewModelScope.launch {
            repository.getRecentCareLogs().collectLatest { logs ->
                _uiState.value = _uiState.value.copy(recentLogs = logs)
            }
        }
    }
}
