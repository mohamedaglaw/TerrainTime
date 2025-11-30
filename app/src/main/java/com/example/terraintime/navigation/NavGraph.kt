// navigation/NavGraph.kt
package com.example.terraintime.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.terraintime.screens.BookingSummaryScreen
import com.example.terraintime.screens.LoginScreen
import com.example.terraintime.screens.SignupScreen
import com.example.terraintime.screens.TerrainDetailsScreen
import com.example.terraintime.screens.TerrainListScreen
import com.example.terraintime.screens.WelcomeScreen

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Screens.Welcome.route
    ) {
        // Welcome Screen
        composable(Screens.Welcome.route) {
            WelcomeScreen(navController = navController)
        }

        // Login Screen
        composable(Screens.Login.route) {
            LoginScreen(navController = navController)
        }

        // Signup Screen
        composable(Screens.Signup.route) {
            SignupScreen(navController = navController)
        }

        // Terrain List Screen
        composable(Screens.TerrainList.route) {
            TerrainListScreen(navController = navController)
        }

        // Terrain Details Screen - avec paramètre nullable pour l'ID du terrain
        composable(
            route = "${Screens.TerrainDetails.route}/{terrainId}",
            arguments = listOf(
                navArgument("terrainId") {
                    type = NavType.StringType
                    nullable = true  // ⭐ EXEMPLE NULLABLE
                    defaultValue = null
                }
            )
        ) { backStackEntry ->
            val terrainId = backStackEntry.arguments?.getString("terrainId")
            TerrainDetailsScreen(
                navController = navController,
                terrainId = terrainId  // Peut être null
            )
        }

        // Booking Summary Screen
        composable(Screens.BookingSummary.route) {
            BookingSummaryScreen(navController = navController)
        }
    }
}