package com.example.precisionid.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.precisionid.ui.screens.*

object Routes {
    const val HOME = "home"
    const val CAPTURE = "capture"
    const val GALLERY = "gallery"
    const val EDITOR = "editor"
    const val RESULT = "result"
    const val HISTORY = "history"
    const val SETTINGS = "settings"
}

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = Routes.HOME) {
        composable(Routes.HOME) {
            HomeScreen(navController)
        }
        composable(Routes.CAPTURE) {
            CaptureScreen(navController)
        }
        composable(Routes.GALLERY) {
            GalleryScreen(navController)
        }
        composable(Routes.EDITOR) {
            EditorScreen(navController)
        }
        composable(Routes.RESULT) {
            ResultScreen(navController)
        }
        composable(Routes.HISTORY) {
            HistoryScreen(navController)
        }
        composable(Routes.SETTINGS) {
            SettingsScreen(navController)
        }
    }
}
