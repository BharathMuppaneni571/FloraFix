package com.bh571.florafix.ui.navigation

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

@Serializable
sealed interface FloraFixNavKey : NavKey {
    @Serializable
    data object Dashboard : FloraFixNavKey

    @Serializable
    data object Camera : FloraFixNavKey

    @Serializable
    data class Results(val label: String, val confidence: Float) : FloraFixNavKey

    @Serializable
    data class BugDetails(val label: String) : FloraFixNavKey

    @Serializable
    data class CareLogging(val plantId: String, val action: String) : FloraFixNavKey

    @Serializable
    data class PlantDetails(val plantId: String) : FloraFixNavKey
}
