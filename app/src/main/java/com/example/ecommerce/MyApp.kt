package com.example.ecommerce

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.ecommerce.feature.auth.presentation.screens.LoginScreen
import com.example.ecommerce.feature.commerce.presentation.screens.HomeScreen
import kotlinx.serialization.Serializable

class AppRouter {
    @Serializable
    data object Login

    @Serializable
    data object Home
}

@Composable
fun MyApp() {
    val navHostController = rememberNavController()
    NavHost(
        navController = navHostController,
        startDestination = AppRouter.Home

    ) {
        composable<AppRouter.Login> {
            LoginScreen()
        }
        composable<AppRouter.Home> {
            HomeScreen()
        }
    }
}