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
                DashboardScreen()
            }
            entry<FloraFixNavKey.Camera> {
                // Placeholder for CameraScreen
            }
        }
    )
}
