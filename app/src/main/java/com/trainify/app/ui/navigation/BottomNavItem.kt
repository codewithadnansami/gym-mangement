package com.trainify.app.ui.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.ui.graphics.vector.ImageVector

sealed class BottomNavItem(val route: String, val icon: ImageVector, val label: String) {
    object Home : BottomNavItem("home", Icons.Default.Home, "Home")
    object Workout : BottomNavItem("workout", Icons.Default.FitnessCenter, "Workout")
    object Diet : BottomNavItem("diet", Icons.Default.Restaurant, "Diet")
    object Leaderboard : BottomNavItem("leaderboard", Icons.Default.Leaderboard, "Ranks")
}
