package com.moril.traveliandroid.presentation.navigation.graph

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.moril.traveliandroid.presentation.navigation.Graph
import com.moril.traveliandroid.presentation.navigation.screen.AuthScreen
import com.moril.traveliandroid.presentation.navigation.screen.MainScreen
import com.moril.traveliandroid.presentation.screens.main.home.HomeScreen
import com.moril.traveliandroid.presentation.screens.splash.SplashScreen

@Composable
fun RootNavGraph(navController: NavHostController) {
    NavHost(
        navController = navController,
        route = Graph.ROOT,
        startDestination = AuthScreen.Splash.route
    ) {
        // Splash Screen - Pantalla inicial
        composable(route =  AuthScreen.Splash.route) {
            SplashScreen(navController = navController)
        }
        
        // Auth Graph
        AuthNavGraph(navController = navController)
        
        // Main Screen con Bottom Navigation
        composable(route = MainScreen.Home.route) {
            com.moril.traveliandroid.presentation.screens.main.MainScreen(navController = navController)
        }
    }
}