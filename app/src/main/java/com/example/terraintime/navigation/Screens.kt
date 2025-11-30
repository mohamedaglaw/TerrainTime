package com.example.terraintime.navigation

sealed class Screens(val route: String) {
    object Welcome : Screens("welcome")
    object Login : Screens("login")
    object Signup : Screens("signup")
    object TerrainList : Screens("terrain_list")
    object TerrainDetails : Screens("terrain_details")
    object BookingSummary : Screens("booking_summary")

    object Profile : Screens("profile")
}