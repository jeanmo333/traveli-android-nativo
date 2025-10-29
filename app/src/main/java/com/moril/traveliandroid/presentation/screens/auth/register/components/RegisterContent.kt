package com.moril.traveliandroid.presentation.screens.auth.register.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Person
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.moril.traveliandroid.presentation.components.CustomTextField
import com.moril.traveliandroid.presentation.components.CustomButton
import com.moril.traveliandroid.presentation.components.ButtonType
import com.moril.traveliandroid.presentation.components.AuthHeader
import com.moril.traveliandroid.presentation.components.HeadingLarge
import com.moril.traveliandroid.presentation.components.BodyLarge
import com.moril.traveliandroid.presentation.components.BodyMedium
import com.moril.traveliandroid.presentation.components.ProgressIndicator
import com.moril.traveliandroid.presentation.navigation.screen.AuthScreen
import com.moril.traveliandroid.presentation.screens.auth.register.RegisterViewModel
import androidx.hilt.navigation.compose.hiltViewModel
import android.widget.Toast
import androidx.compose.ui.platform.LocalContext
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults

@Composable
fun RegisterContent(
    paddingValues: PaddingValues,
    navController: NavHostController,
    vm: RegisterViewModel = hiltViewModel()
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
    
    // Navegación automática cuando el registro es exitoso
    LaunchedEffect(vm.registerSuccess) {
        if (vm.registerSuccess) {
            navController.navigate(AuthScreen.SendOtp.route) {
                popUpTo(AuthScreen.Register.route) { inclusive = true }
            }
            // Resetear el estado para evitar navegaciones múltiples
            vm.resetRegisterSuccess()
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
        AuthHeader(
            navController
        )

        // Progress indicator
        ProgressIndicator(
            currentStep = 1,
            totalSteps = 3,
           /// modifier = Modifier.padding(vertical = (-16).dp)
        )
        
        Spacer(modifier = Modifier.height(40.dp))
        
        // Welcome title
        HeadingLarge(
            text = "Let's Get Started"
        )
        
        Spacer(modifier = Modifier.height(16.dp))
        
        // Subtitle
        BodyLarge(
            text = "Sign up and explore the world, powered by AI.",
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
        
        // Name input field
        CustomTextField(
            value = vm.firstname,
            onValueChange = { vm.onFirstnameInput(it) },
            label = "Your name",
            icon = Icons.Default.Person,
            keyboardType = KeyboardType.Text
        )
        
        Spacer(modifier = Modifier.height(16.dp))
        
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
        
        Spacer(modifier = Modifier.weight(1f))
        
        // Send instructions button
        CustomButton(
            text = if (vm.isLoading) "Sending instructions..." else "Send instructions",
            onClick = { vm.register() },
            buttonType = ButtonType.FILLED,
            loading = vm.isLoading
        )
        
        Spacer(modifier = Modifier.height(24.dp))
        
        // Sign in link
        Row(
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            BodyLarge(
                text = "Already have an account?",
                color = Color.Gray,
                modifier = Modifier,
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.width(8.dp))
            BodyLarge(
                text = "Sign in",
                color = Color(0xFF1976D2),
                modifier = Modifier.clickable { navController.navigate(route = AuthScreen.Login.route) },
                textAlign = TextAlign.Center,
                fontWeight = FontWeight.Medium
            )
        }
        
        Spacer(modifier = Modifier.height(32.dp))
    }
}

