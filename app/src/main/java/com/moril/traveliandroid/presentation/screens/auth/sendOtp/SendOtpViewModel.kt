package com.moril.traveliandroid.presentation.screens.auth.sendOtp

import android.util.Log
import androidx.compose.runtime.*
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.moril.traveliandroid.data.model.Resource
import com.moril.traveliandroid.data.preferences.UserDataStore
import com.moril.traveliandroid.data.repository.AuthRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import javax.inject.Inject

data class SendOtpState(
    val otpCode: String = ""
)

@HiltViewModel
class SendOtpViewModel @Inject constructor(
    private val authRepository: AuthRepository,
    private val userDataStore: UserDataStore
) : ViewModel() {

    var state by mutableStateOf(SendOtpState())
        private set

    var errorMessage by mutableStateOf("")
    var isLoading by mutableStateOf(false)
    var createUserSuccess by mutableStateOf(false)

    // Property para el código OTP
    var otpCode by mutableStateOf("")

    fun onOtpCodeInput(code: String) {
        if (code.length <= 6) { // Limitar a 6 dígitos
            this.otpCode = code
            state = state.copy(otpCode = code)
            clearError()
        }
    }

    private fun clearError() {
        errorMessage = ""
    }

    fun isValidForm(): Boolean {
        if (state.otpCode.length != 6) {
            errorMessage = "El código debe tener 6 dígitos"
            return false
        }
        return true
    }

    fun createUser() {
        if (!isValidForm()) return

        viewModelScope.launch {
            try {
                // Obtener el activation token del DataStore
                val activationToken = userDataStore.getActivationToken().first()
                
                if (activationToken.isNullOrEmpty()) {
                    errorMessage = "No se encontró el token de activación"
                    return@launch
                }
                
                authRepository.createUser(activationToken, state.otpCode).collect { result ->
                    when (result) {
                        is Resource.Loading -> {
                            isLoading = true
                            errorMessage = ""
                        }
                        is Resource.Success -> {
                            isLoading = false
                            result.data?.let { createUserResponse ->
                                // El usuario se ha creado exitosamente
                                createUserSuccess = true
                                
                                Log.d("SendOtpViewModel", "Usuario creado exitosamente: ${createUserResponse.message}")
                                Log.d("SendOtpViewModel", "Usuario: ${createUserResponse.userSave.firstname}")
                            }
                        }
                        is Resource.Error -> {
                            isLoading = false
                            errorMessage = result.message ?: "Error desconocido"
                            Log.e("SendOtpViewModel", "Error al crear usuario: ${result.message}")
                        }
                    }
                }
                
            } catch (e: Exception) {
                isLoading = false
                errorMessage = "Error: ${e.localizedMessage}"
                Log.e("SendOtpViewModel", "Error al obtener activation token", e)
            }
        }
    }

    fun resetCreateUserSuccess() {
        createUserSuccess = false
    }
}