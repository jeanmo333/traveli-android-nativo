package com.moril.traveliandroid.presentation.screens.auth.login.components

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Lock
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.moril.traveliandroid.presentation.navigation.Graph
import androidx.navigation.NavHostController
import com.moril.traveliandroid.presentation.components.CustomTextField
import com.moril.traveliandroid.presentation.components.CustomButton
import com.moril.traveliandroid.presentation.components.ButtonType
import com.moril.traveliandroid.presentation.components.AuthHeader
import com.moril.traveliandroid.presentation.components.HeadingLarge
import com.moril.traveliandroid.presentation.components.BodyLarge
import com.moril.traveliandroid.presentation.components.BodyMedium
import com.moril.traveliandroid.presentation.navigation.screen.AuthScreen
import com.moril.traveliandroid.presentation.navigation.screen.MainScreen
import com.moril.traveliandroid.presentation.screens.auth.login.LoginViewModel

@Composable
fun LoginContent(
    paddingValues: PaddingValues,
    navController: NavHostController,
    vm: LoginViewModel = hiltViewModel()
) {

    val state = vm.state
    val context = LocalContext.current


    LaunchedEffect(key1 = vm.errorMessage) {
        if (vm.errorMessage != "") {
            Toast.makeText(context, vm.errorMessage, Toast.LENGTH_LONG).show()
            vm.errorMessage = ""
        }
    }


    val scrollState = rememberScrollState()
    
    // Navegación automática cuando el login es exitoso
    LaunchedEffect(vm.loginSuccess) {
        if (vm.loginSuccess) {
            // Navegar a la pantalla Home y limpiar el stack de auth
            navController.navigate(MainScreen.Home.route) {
                popUpTo(Graph.AUTH) { 
                    inclusive = true 
                }
            }
            // Resetear el estado para evitar navegaciones múltiples
            vm.resetLoginSuccess()
        }
    }
    
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
            .padding(paddingValues)
            .padding(16.dp)
            .verticalScroll(scrollState),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Top bar with back button and title
        AuthHeader(
            navController
        )

        // Welcome title
        HeadingLarge(
            text = "Hey, Welcome Back"
        )
        
        Spacer(modifier = Modifier.height(16.dp))
        
        // Subtitle
        BodyLarge(
            text = "Sign in and let AI turn your travel dreams into reality.",
            color = Color.Gray
        )
        
        Spacer(modifier = Modifier.height(40.dp))

        // Error message
        if (vm.errorMessage.isNotEmpty()) {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 16.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Color.Red.copy(alpha = 0.1f)
                )
            ) {
                BodyMedium(
                    text = vm.errorMessage,
                    color = Color.Red,
                    modifier = Modifier.padding(12.dp)
                )
            }
        }
        
        // Email input field
        CustomTextField(
            value = vm.email,
            onValueChange = { vm.onEmailInput(it) },
            label = "Your email",
            icon = Icons.Default.Email,
            keyboardType = KeyboardType.Email
        )
        
        Spacer(modifier = Modifier.height(16.dp))
        
        // Password input field
        CustomTextField(
            value = vm.password,
            onValueChange = { vm.onPasswordInput(it) },
            label = "Your password",
            icon = Icons.Default.Lock,
            keyboardType = KeyboardType.Password,
            isPassword = true
        )
        
        Spacer(modifier = Modifier.height(16.dp))
        
        // Forgot password link
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.End
        ) {
            BodyMedium(
                text = "Forgot Password",
                color = Color(0xFF1976D2),
                modifier = Modifier.clickable { /* Handle forgot password */ },
                textAlign = TextAlign.End
            )
        }
        
        Spacer(modifier = Modifier.weight(1f))
        
                // Sign in button
        CustomButton(
            text = if (vm.isLoading) "Signing in..." else "Sign in",
            onClick = { vm.login() },
            buttonType = ButtonType.FILLED,
            loading = vm.isLoading
        )
        
        Spacer(modifier = Modifier.height(24.dp))
        
        // Sign up link
        Row(
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            BodyLarge(
                text = "Don't have an account? ",
                color = Color.Gray,
                modifier = Modifier,
                textAlign = TextAlign.Center
            )
            BodyLarge(
                text = "Sign up",
                color = Color(0xFF1976D2),
                modifier = Modifier.clickable { navController.navigate(route = AuthScreen.Register.route)  },
                textAlign = TextAlign.Center,
                fontWeight = FontWeight.Medium
            )
        }
        
        Spacer(modifier = Modifier.height(32.dp))
    }
}

