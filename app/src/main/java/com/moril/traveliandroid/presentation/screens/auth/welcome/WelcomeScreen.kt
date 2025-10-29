package com.moril.traveliandroid.presentation.screens.auth.welcome

import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import com.moril.traveliandroid.presentation.screens.auth.welcome.components.WelcomeContent


@Composable
fun WelcomeScreen(navController: NavHostController) {

    Scaffold { paddingValues ->
        WelcomeContent(paddingValues, navController)
    }

}