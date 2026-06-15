package com.bh571.florafix.ui.screens

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.bh571.florafix.data.di.DatabaseModule
import com.bh571.florafix.domain.model.Plant
import com.bh571.florafix.domain.repository.PlantRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.util.UUID

data class ResultsUiState(
    val label: String = "",
    val confidence: Float = 0f,
    val healthScore: Int = 0,
    val careTips: List<String> = emptyList(),
    val isSaved: Boolean = false
)

class ResultsViewModel(context: Context) : ViewModel() {
    private val repository: PlantRepository = DatabaseModule.providePlantRepository(context)

    private val _uiState = MutableStateFlow(ResultsUiState())
    val uiState: StateFlow<ResultsUiState> = _uiState.asStateFlow()

    fun init(label: String, confidence: Float) {
        val healthScore = if (label.contains("healthy", ignoreCase = true)) {
            (85 + (confidence * 15)).toInt()
        } else {
            (30 + (confidence * 40)).toInt()
        }.coerceIn(0, 100)

        val tips = generateMockTips(label)

        _uiState.value = ResultsUiState(
            label = label,
            confidence = confidence,
            healthScore = healthScore,
            careTips = tips
        )
    }

    fun savePlant() {
        viewModelScope.launch {
            val plantId = UUID.randomUUID().toString()
            val plantName = _uiState.value.label.split("___").lastOrNull()?.replace("_", " ") ?: "New Plant"
            val plant = Plant(
                id = plantId,
                name = plantName,
                species = _uiState.value.label.split("___").firstOrNull() ?: "Unknown",
                healthScore = _uiState.value.healthScore,
                lastCareDate = System.currentTimeMillis()
            )
            repository.insertPlant(plant)
            _uiState.value = _uiState.value.copy(isSaved = true)
        }
    }

    private fun generateMockTips(label: String): List<String> {
        return if (label.contains("healthy", ignoreCase = true)) {
            listOf(
                "Keep soil moisture consistent.",
                "Rotate 90 degrees weekly for even growth.",
                "Check for pests during routine watering."
            )
        } else {
            listOf(
                "Isolate this plant from others immediately.",
                "Prune the most affected leaves.",
                "Apply appropriate organic treatment."
            )
        }
    }
}
