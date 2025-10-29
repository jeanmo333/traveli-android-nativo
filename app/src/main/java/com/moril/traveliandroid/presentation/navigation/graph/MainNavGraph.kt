package com.moril.traveliandroid.presentation.navigation.graph

import androidx.navigation.compose.composable
import androidx.navigation.navigation
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import com.moril.traveliandroid.presentation.navigation.Graph
import com.moril.traveliandroid.presentation.navigation.screen.MainScreen
import com.moril.traveliandroid.presentation.screens.main.home.HomeScreen

fun NavGraphBuilder.MainNavGraph(navController: NavHostController) {
    navigation(
        route = Graph.MAIN,
        startDestination = MainScreen.Home.route
    ) {
        composable(route = MainScreen.Home.route) {
            HomeScreen(navController)
        }

    }
}