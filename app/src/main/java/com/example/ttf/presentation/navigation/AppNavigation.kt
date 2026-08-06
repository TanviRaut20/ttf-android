package com.example.ttf.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.ttf.presentation.home.HomeScreen
import com.example.ttf.presentation.profile.ProfileScreen

@Composable
fun AppNavigation(){
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "home"
    ){
        composable("home"){
            HomeScreen()
        }

        composable("profile"){
            ProfileScreen()
        }
    }

}