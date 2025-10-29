package com.moril.traveliandroid.presentation.screens.auth.sendOtp.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Person

import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.moril.traveliandroid.presentation.components.CustomButton
import com.moril.traveliandroid.presentation.components.ButtonType
import com.moril.traveliandroid.presentation.components.AuthHeader
import com.moril.traveliandroid.presentation.components.HeadingLarge
import com.moril.traveliandroid.presentation.components.BodyLarge
import com.moril.traveliandroid.presentation.components.BodyMedium
import com.moril.traveliandroid.presentation.components.CustomTextField
import com.moril.traveliandroid.presentation.components.ProgressIndicator
import com.moril.traveliandroid.presentation.screens.auth.sendOtp.SendOtpViewModel
import androidx.hilt.navigation.compose.hiltViewModel
import android.widget.Toast
import androidx.compose.ui.platform.LocalContext
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import com.moril.traveliandroid.presentation.navigation.screen.AuthScreen

@Composable
fun OtpContent(
    paddingValues: PaddingValues,
    navController: NavHostController,
    vm: SendOtpViewModel = hiltViewModel()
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
    
    // Navegación automática cuando el usuario se crea exitosamente
    LaunchedEffect(vm.createUserSuccess) {
        if (vm.createUserSuccess) {
            navController.navigate(AuthScreen.SuccessRegister.route) {
                popUpTo(AuthScreen.SendOtp.route) { inclusive = true }
            }
            // Resetear el estado para evitar navegaciones múltiples
            vm.resetCreateUserSuccess()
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
        AuthHeader(navController = navController)

        ProgressIndicator(
            currentStep = 2,
            totalSteps = 3
        )

        HeadingLarge(
            text = "We sent you a code!",
            modifier = Modifier.fillMaxWidth(),
            textAlign = TextAlign.Start
        )
        
        Spacer(modifier = Modifier.height(16.dp))

        Column(
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.Start
        ) {
            BodyLarge(
                text = "Enter the 6-digit verification code sent to your email",
                color = Color.Gray,
                textAlign = TextAlign.Start
            )
        }
        
        Spacer(modifier = Modifier.height(32.dp))
        
        // Link "This is not my email?"
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Center
        ) {
            BodyMedium(
                text = "This is not my email?",
                color = Color(0xFF1976D2),
                modifier = Modifier.clickable { 
                    // Navegar de vuelta al registro para cambiar email
                    navController.popBackStack()
                },
                textAlign = TextAlign.Center
            )
        }
        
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

        CustomTextField(
            value = vm.otpCode,
            onValueChange = { vm.onOtpCodeInput(it) },
            label = "Verification Code",
            icon = Icons.Default.Email,
            keyboardType = KeyboardType.Number
        )

        Spacer(modifier = Modifier.weight(1f))
        

        // Botón Send
        CustomButton(
            text = if (vm.isLoading) "Creating account..." else "Verify & Create Account",
            onClick = { vm.createUser() },
            buttonType = ButtonType.FILLED,
            loading = vm.isLoading
        )
        
        Spacer(modifier = Modifier.height(32.dp))
    }
}