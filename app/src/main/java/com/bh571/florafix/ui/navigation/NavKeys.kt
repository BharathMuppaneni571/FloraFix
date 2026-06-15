package com.bh571.florafix.ui.navigation

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

@Serializable
sealed interface FloraFixNavKey : NavKey {
    @Serializable
    data object Dashboard : FloraFixNavKey

    @Serializable
    data object Camera : FloraFixNavKey
}
