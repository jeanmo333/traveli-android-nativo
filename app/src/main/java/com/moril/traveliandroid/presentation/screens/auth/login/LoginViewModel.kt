package com.moril.traveliandroid.presentation.screens.auth.login

import android.util.Log
import android.util.Patterns
import androidx.compose.runtime.*
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.moril.traveliandroid.data.model.Resource
import com.moril.traveliandroid.data.preferences.UserDataStore
import com.moril.traveliandroid.data.repository.AuthRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class LoginViewModel @Inject constructor(
    private val authRepository: AuthRepository,
    private val userDataStore: UserDataStore
) : ViewModel() {

    var state by mutableStateOf(LoginState())
        private set

    var errorMessage by mutableStateOf("")
    var isLoading by mutableStateOf(false)
    var loginSuccess by mutableStateOf(false)

    // Properties para compatibilidad con el UI existente
    var email by mutableStateOf("")
    var password by mutableStateOf("")

    fun onEmailInput(email: String) {
        val trimmedEmail = email.trim()
        this.email = trimmedEmail
        state = state.copy(email = trimmedEmail)
        clearError()
    }

    fun onPasswordInput(password: String) {
        this.password = password
        state = state.copy(password = password)
        clearError()
    }

    private fun clearError() {
        errorMessage = ""
    }

    fun isValidForm(): Boolean {
        if (state.email.isBlank()) {
            errorMessage = "El email es requerido"
            return false
        }
        else if (!Patterns.EMAIL_ADDRESS.matcher(state.email.trim()).matches()) {
            errorMessage = "El formato del email no es válido"
            return false
        }
        else if (state.password.isBlank()) {
            errorMessage = "La contraseña es requerida"
            return false
        }
        else if (state.password.length < 6) {
            errorMessage = "La contraseña debe tener al menos 6 caracteres"
            return false
        }
        return true
    }

    fun login() {
        if (!isValidForm()) return

        viewModelScope.launch {
            authRepository.login(state.email, state.password).collect { result ->
                when (result) {
                    is Resource.Loading -> {
                        isLoading = true
                        errorMessage = ""
                    }
                    is Resource.Success -> {
                        isLoading = false
                        result.data?.let { loginResponse ->
                            // Guardar token y datos del usuario
                            userDataStore.saveAuthToken(loginResponse.token)
                            userDataStore.saveUser(loginResponse.user)
                            loginSuccess = true
                            
                            Log.d("LoginViewModel", "Login exitoso: ${loginResponse.message}")
                            Log.d("LoginViewModel", "Usuario: ${loginResponse.user.firstname}")
                        }
                    }
                    is Resource.Error -> {
                        isLoading = false
                        errorMessage = result.message ?: "Error desconocido"
                        Log.e("LoginViewModel", "Error de login: ${result.message}")
                    }
                }
            }
        }
    }

    fun resetLoginSuccess() {
        loginSuccess = false
    }
}