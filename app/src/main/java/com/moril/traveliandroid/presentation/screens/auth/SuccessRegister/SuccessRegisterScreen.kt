package com.moril.traveliandroid.presentation.screens.auth.SuccessRegister

import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import com.moril.traveliandroid.presentation.screens.auth.SuccessRegister.components.SuccessRegisterContent

@Composable
fun SuccessRegisterScreen(navController: NavHostController) {

    Scaffold { paddingValues ->
        SuccessRegisterContent(paddingValues, navController)
    }

}

