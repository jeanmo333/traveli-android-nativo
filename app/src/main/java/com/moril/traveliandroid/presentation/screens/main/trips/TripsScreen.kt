package com.moril.traveliandroid.presentation.screens.main.trips

import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import com.moril.traveliandroid.presentation.screens.main.trips.components.TripsContent

@Composable
fun TripsScreen(navController: NavHostController) {

    Scaffold { paddingValues ->
        TripsContent(paddingValues, navController)
    }

}