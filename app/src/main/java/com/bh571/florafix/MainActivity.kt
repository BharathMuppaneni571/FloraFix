package com.bh571.florafix

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import com.bh571.florafix.ui.navigation.FloraFixNavKey
import com.bh571.florafix.ui.screens.DashboardScreen
import com.bh571.florafix.ui.screens.PlantDetailsScreen
import com.bh571.florafix.ui.screens.ResultsScreen
import com.bh571.florafix.ui.screens.ScannerScreen
import com.bh571.florafix.ui.theme.FloraFixTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            FloraFixTheme {
                FloraFixApp()
            }
        }
    }
}

@Composable
fun FloraFixApp() {
    val backStack = rememberNavBackStack(FloraFixNavKey.Dashboard)

    NavDisplay(
        backStack = backStack,
        onBack = { 
            backStack.removeLastOrNull()
        },
        entryProvider = entryProvider {
            entry<FloraFixNavKey.Dashboard> {
                DashboardScreen(
                    onNavigateToScanner = { backStack.add(FloraFixNavKey.Camera) },
                    onNavigateToPlant = { id -> backStack.add(FloraFixNavKey.PlantDetails(id)) }
                )
            }
            entry<FloraFixNavKey.Camera> {
                ScannerScreen(
                    onNavigateToResults = { label, confidence ->
                        backStack.add(FloraFixNavKey.Results(label, confidence))
                    }
                )
            }
            entry<FloraFixNavKey.Results> { key ->
                ResultsScreen(
                    label = key.label,
                    confidence = key.confidence,
                    onNavigateHome = {
                        while (backStack.size > 1) {
                            backStack.removeLastOrNull()
                        }
                    }
                )
            }
            entry<FloraFixNavKey.PlantDetails> { key ->
                PlantDetailsScreen(
                    plantId = key.plantId,
                    onBack = { backStack.removeLastOrNull() }
                )
            }
        }
    )
}
