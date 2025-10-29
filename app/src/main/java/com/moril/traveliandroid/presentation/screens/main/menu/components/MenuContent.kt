package com.moril.traveliandroid.presentation.screens.main.menu.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.ExitToApp
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.hilt.navigation.compose.hiltViewModel
import com.moril.traveliandroid.presentation.components.HeadingLarge
import com.moril.traveliandroid.presentation.components.BodyLarge
import com.moril.traveliandroid.presentation.screens.main.home.HomeViewModel
import com.moril.traveliandroid.presentation.navigation.screen.AuthScreen

@Composable
fun MenuContent(
    paddingValues: PaddingValues,
    navController: NavHostController,
    viewModel: HomeViewModel = hiltViewModel()
) {
    // Verificar si el usuario se deslogueó
    LaunchedEffect(viewModel.shouldNavigateToAuth) {
        if (viewModel.shouldNavigateToAuth) {
            navController.navigate(AuthScreen.Splash.route) {
                popUpTo("main_screen") { inclusive = true }
            }
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
            .padding(paddingValues)
            .padding(16.dp)
    ) {
        // Header
        HeadingLarge(
            text = "Menu",
            modifier = Modifier.padding(vertical = 16.dp)
        )
        
        Spacer(modifier = Modifier.height(24.dp))
        
        // Menu items
        MenuItems(
            onLogout = { viewModel.logout() }
        )
    }
}

@Composable
fun MenuItems(onLogout: () -> Unit) {
    val menuOptions = listOf(
        MenuOption("Profile", Icons.Default.Person) { },
        MenuOption("Settings", Icons.Default.Settings) { },
        MenuOption("Help & Support", Icons.Default.Info) { },
        MenuOption("Logout", Icons.Default.ExitToApp, onLogout)
    )
    
    Column(
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        menuOptions.forEach { option ->
            MenuItemCard(
                title = option.title,
                icon = option.icon,
                onClick = option.onClick
            )
        }
    }
}

@Composable
fun MenuItemCard(
    title: String,
    icon: ImageVector,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        onClick = onClick
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = icon,
                contentDescription = title,
                tint = if (title == "Logout") Color.Red else Color(0xFF1976D2),
                modifier = Modifier.size(24.dp)
            )
            
            Spacer(modifier = Modifier.width(16.dp))
            
            BodyLarge(
                text = title,
                color = if (title == "Logout") Color.Red else Color.Black,
                modifier = Modifier.weight(1f)
            )
        }
    }
}

data class MenuOption(
    val title: String,
    val icon: ImageVector,
    val onClick: () -> Unit = {}
)