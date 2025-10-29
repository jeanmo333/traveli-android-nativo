package com.moril.traveliandroid.presentation.screens.main.home


import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import com.moril.traveliandroid.presentation.screens.auth.welcome.components.WelcomeContent
import com.moril.traveliandroid.presentation.screens.main.home.components.HomeContent


@Composable
fun HomeScreen(navController: NavHostController) {

    Scaffold { paddingValues ->
        HomeContent(paddingValues)
    }

}