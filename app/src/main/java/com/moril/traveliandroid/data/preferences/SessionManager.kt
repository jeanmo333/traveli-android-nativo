package com.moril.traveliandroid.data.preferences

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class SessionManager @Inject constructor(
    private val userDataStore: UserDataStore
) {
    
    fun isUserLoggedIn(): Flow<Boolean> {
        return userDataStore.getAuthToken().map { token ->
            !token.isNullOrEmpty()
        }
    }
    
    suspend fun logout() {
        userDataStore.clearAll()
    }
}