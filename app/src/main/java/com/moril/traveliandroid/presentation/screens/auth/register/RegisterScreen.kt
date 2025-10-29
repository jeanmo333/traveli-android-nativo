package com.moril.traveliandroid.presentation.screens.auth.register

import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import com.moril.traveliandroid.presentation.screens.auth.register.components.RegisterContent

@Composable
fun RegisterScreen(navController: NavHostController) {

    Scaffold { paddingValues ->
        RegisterContent(paddingValues, navController)
    }

}