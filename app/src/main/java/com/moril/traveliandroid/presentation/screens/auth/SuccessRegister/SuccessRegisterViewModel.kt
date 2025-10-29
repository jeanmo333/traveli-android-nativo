package com.moril.traveliandroid.presentation.screens.auth.SuccessRegister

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

@HiltViewModel
class SuccessRegisterViewModel @Inject constructor(
    private val authRepository: AuthRepository,
    private val userDataStore: UserDataStore
) : ViewModel() {

    var errorMessage by mutableStateOf("")
    var isLoading by mutableStateOf(false)
    var loginSuccess by mutableStateOf(false)

    fun performAutoLogin() {
        viewModelScope.launch {
            try {
                isLoading = true
                errorMessage = ""
                
                // Obtener email y password temporales
                val email = userDataStore.getTempRegisterEmail().first()
                val password = userDataStore.getTempRegisterPassword().first()
                
                if (email.isNullOrEmpty() || password.isNullOrEmpty()) {
                    errorMessage = "No se encontraron datos de registro"
                    isLoading = false
                    return@launch
                }
                
                // Realizar login automático
                authRepository.login(email, password).collect { result ->
                    when (result) {
                        is Resource.Loading -> {
                            // Ya está en loading
                        }
                        is Resource.Success -> {
                            isLoading = false
                            result.data?.let { loginResponse ->
                                // Guardar token y datos del usuario del login
                                userDataStore.saveAuthToken(loginResponse.token)
                                userDataStore.saveUser(loginResponse.user)
                                
                                // Limpiar datos temporales de registro
                                userDataStore.clearTempRegisterData()
                                
                                loginSuccess = true
                                
                                Log.d("SuccessRegisterViewModel", "Login automático exitoso")
                                Log.d("SuccessRegisterViewModel", "Usuario: ${loginResponse.user.firstname}")
                            }
                        }
                        is Resource.Error -> {
                            isLoading = false
                            errorMessage = result.message ?: "Error en login automático"
                            Log.e("SuccessRegisterViewModel", "Error en login automático: ${result.message}")
                            
                            // Limpiar datos temporales aunque falle
                            userDataStore.clearTempRegisterData()
                        }
                    }
                }
                
            } catch (e: Exception) {
                isLoading = false
                errorMessage = "Error: ${e.localizedMessage}"
                Log.e("SuccessRegisterViewModel", "Error en performAutoLogin", e)
                
                // Limpiar datos temporales en caso de error
                userDataStore.clearTempRegisterData()
            }
        }
    }

    fun resetLoginSuccess() {
        loginSuccess = false
    }
}