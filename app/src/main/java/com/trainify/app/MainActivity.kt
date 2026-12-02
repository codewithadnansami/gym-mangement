package com.trainify.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.*
import com.trainify.app.ui.admin.AdminDashboardScreen
import com.trainify.app.ui.auth.LoginScreen
import com.trainify.app.ui.auth.RegisterScreen
import com.trainify.app.ui.diet.DietScreen
import com.trainify.app.ui.home.HomeScreen
import com.trainify.app.ui.leaderboard.LeaderboardScreen
import com.trainify.app.ui.navigation.BottomNavItem
import com.trainify.app.ui.theme.GymTheme
import com.trainify.app.ui.theme.PrimaryRed
import com.trainify.app.ui.workout.WorkoutScreen
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            GymTheme {
                val navController = rememberNavController()
                val navBackStackEntry by navController.currentBackStackEntryAsState()
                val currentDestination = navBackStackEntry?.destination

                val showBottomBar = currentDestination?.route in listOf(
                    BottomNavItem.Home.route,
                    BottomNavItem.Workout.route,
                    BottomNavItem.Diet.route,
                    BottomNavItem.Leaderboard.route
                )

                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    bottomBar = {
                        if (showBottomBar) {
                            NavigationBar(
                                containerColor = MaterialTheme.colorScheme.surface,
                                contentColor = PrimaryRed
                            ) {
                                val items = listOf(
                                    BottomNavItem.Home,
                                    BottomNavItem.Workout,
                                    BottomNavItem.Diet,
                                    BottomNavItem.Leaderboard
                                )
                                items.forEach { item ->
                                    NavigationBarItem(
                                        icon = { Icon(item.icon, contentDescription = item.label) },
                                        label = { Text(item.label) },
                                        selected = currentDestination?.hierarchy?.any { it.route == item.route } == true,
                                        onClick = {
                                            navController.navigate(item.route) {
                                                popUpTo(navController.graph.findStartDestination().id) {
                                                    saveState = true
                                                }
                                                launchSingleTop = true
                                                restoreState = true
                                            }
                                        },
                                        colors = NavigationBarItemDefaults.colors(
                                            selectedIconColor = PrimaryRed,
                                            selectedTextColor = PrimaryRed,
                                            indicatorColor = PrimaryRed.copy(alpha = 0.1f)
                                        )
                                    )
                                }
                            }
                        }
                    }
                ) { innerPadding ->
                    NavHost(
                        navController = navController,
                        startDestination = "login",
                        modifier = Modifier.padding(innerPadding)
                    ) {
                        composable("login") {
                            LoginScreen(
                                onLoginSuccess = { user ->
                                    if (user.role == "admin") {
                                        navController.navigate("admin_dashboard") {
                                            popUpTo("login") { inclusive = true }
                                        }
                                    } else {
                                        navController.navigate(BottomNavItem.Home.route) {
                                            popUpTo("login") { inclusive = true }
                                        }
                                    }
                                },
                                onNavigateToRegister = {
                                    navController.navigate("register")
                                }
                            )
                        }
                        composable("register") {
                            RegisterScreen(
                                onRegisterSuccess = {
                                    navController.navigate(BottomNavItem.Home.route) {
                                        popUpTo("login") { inclusive = true }
                                    }
                                },
                                onNavigateToLogin = {
                                    navController.popBackStack()
                                }
                            )
                        }
                        composable(BottomNavItem.Home.route) { HomeScreen() }
                        composable(BottomNavItem.Workout.route) { WorkoutScreen() }
                        composable(BottomNavItem.Diet.route) { DietScreen() }
                        composable(BottomNavItem.Leaderboard.route) { LeaderboardScreen() }
                        composable("admin_dashboard") { 
                            AdminDashboardScreen()
                        }
                    }
                }
            }
        }
    }
}
