package com.moril.traveliandroid.presentation.screens.main.home

import android.util.Log
import androidx.compose.runtime.*
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.moril.traveliandroid.data.model.Resource
import com.moril.traveliandroid.data.model.Trip
import com.moril.traveliandroid.data.preferences.SessionManager
import com.moril.traveliandroid.data.preferences.UserDataStore
import com.moril.traveliandroid.data.repository.TripRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val sessionManager: SessionManager,
    private val tripRepository: TripRepository,
    private val userDataStore: UserDataStore
) : ViewModel() {

    var shouldNavigateToAuth by mutableStateOf(false)
        private set

    var trips by mutableStateOf<List<Trip>>(emptyList())
        private set

    var numberOfTrips by mutableStateOf(0)
        private set

    var isLoading by mutableStateOf(false)
        private set

    var errorMessage by mutableStateOf("")
        private set

    init {
        loadTrips()
    }

    fun loadTrips() {
        viewModelScope.launch {
            try {
                val token = userDataStore.getAuthToken().first()
                
                if (token.isNullOrEmpty()) {
                    errorMessage = "No auth token found"
                    return@launch
                }
                
                tripRepository.getAllTrips(token).collect { result ->
                    when (result) {
                        is Resource.Loading -> {
                            isLoading = true
                            errorMessage = ""
                        }
                        is Resource.Success -> {
                            isLoading = false
                            result.data?.let { tripsResponse ->
                                trips = tripsResponse.trips
                                numberOfTrips = tripsResponse.numberOfTrips
                                
                                Log.d("HomeViewModel", "Trips loaded: ${tripsResponse.numberOfTrips}")
                            }
                        }
                        is Resource.Error -> {
                            isLoading = false
                            errorMessage = result.message ?: "Error loading trips"
                            Log.e("HomeViewModel", "Error loading trips: ${result.message}")
                        }
                    }
                }
                
            } catch (e: Exception) {
                isLoading = false
                errorMessage = "Error: ${e.localizedMessage}"
                Log.e("HomeViewModel", "Error in loadTrips", e)
            }
        }
    }

    fun logout() {
        viewModelScope.launch {
            sessionManager.logout()
            shouldNavigateToAuth = true
        }
    }
}