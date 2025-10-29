package com.moril.traveliandroid.presentation.screens.main.menu

import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import com.moril.traveliandroid.presentation.screens.main.menu.components.MenuContent

@Composable
fun MenuScreen(
    navController: NavHostController
) {
    Scaffold { innerPadding ->
        MenuContent(
            paddingValues = innerPadding,
            navController = navController
        )
    }
}