package com.moril.traveliandroid.presentation.screens.auth.register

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

data class RegisterState(
    val firstname: String = "",
    val email: String = "",
    val password: String = ""
)

@HiltViewModel
class RegisterViewModel @Inject constructor(
    private val authRepository: AuthRepository,
    private val userDataStore: UserDataStore
) : ViewModel() {

    var state by mutableStateOf(RegisterState())
        private set

    var errorMessage by mutableStateOf("")
    var isLoading by mutableStateOf(false)
    var registerSuccess by mutableStateOf(false)

    // Properties para compatibilidad con el UI existente
    var firstname by mutableStateOf("")
    var email by mutableStateOf("")
    var password by mutableStateOf("")

    fun onFirstnameInput(firstname: String) {
        this.firstname = firstname
        state = state.copy(firstname = firstname)
        clearError()
    }

    fun onEmailInput(email: String) {
        this.email = email
        state = state.copy(email = email)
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
        if (state.firstname.isBlank()) {
            errorMessage = "El nombre es requerido"
            return false
        }
        else if (!Patterns.EMAIL_ADDRESS.matcher(state.email).matches()) {
            errorMessage = "El email no es válido"
            return false
        }
        else if (state.password.length < 6) {
            errorMessage = "La contraseña debe tener al menos 6 caracteres"
            return false
        }
        return true
    }

    fun register() {
        if (!isValidForm()) return

        viewModelScope.launch {
            authRepository.sendRegisterToken(state.firstname, state.email, state.password, "en").collect { result ->
                when (result) {
                    is Resource.Loading -> {
                        isLoading = true
                        errorMessage = ""
                    }
                    is Resource.Success -> {
                        isLoading = false
                        result.data?.let { registerResponse ->
                            // Guardar activation token
                            userDataStore.saveActivationToken(registerResponse.activationToken)
                            // Guardar datos temporales para login automático
                            userDataStore.saveTempRegisterData(state.email, state.password)
                            registerSuccess = true
                            
                            Log.d("RegisterViewModel", "Registro exitoso: ${registerResponse.message}")
                        }
                    }
                    is Resource.Error -> {
                        isLoading = false
                        errorMessage = result.message ?: "Error desconocido"
                        Log.e("RegisterViewModel", "Error de registro: ${result.message}")
                    }
                }
            }
        }
    }

    fun resetRegisterSuccess() {
        registerSuccess = false
    }
}