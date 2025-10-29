package com.moril.traveliandroid.data.preferences

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.google.gson.Gson
import com.moril.traveliandroid.data.model.User
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "user_preferences")

@Singleton
class UserDataStore @Inject constructor(
    @ApplicationContext private val context: Context,
    private val gson: Gson
) {
    private object PreferencesKeys {
        val TOKEN = stringPreferencesKey("auth_token")
        val ACTIVATION_TOKEN = stringPreferencesKey("activation_token")
        val USER = stringPreferencesKey("user_data")
        val TEMP_REGISTER_EMAIL = stringPreferencesKey("temp_register_email")
        val TEMP_REGISTER_PASSWORD = stringPreferencesKey("temp_register_password")
    }

    suspend fun saveAuthToken(token: String) {
        context.dataStore.edit { preferences ->
            preferences[PreferencesKeys.TOKEN] = token
        }
    }

    suspend fun saveActivationToken(activationToken: String) {
        context.dataStore.edit { preferences ->
            preferences[PreferencesKeys.ACTIVATION_TOKEN] = activationToken
        }
    }

    suspend fun saveTempRegisterData(email: String, password: String) {
        context.dataStore.edit { preferences ->
            preferences[PreferencesKeys.TEMP_REGISTER_EMAIL] = email
            preferences[PreferencesKeys.TEMP_REGISTER_PASSWORD] = password
        }
    }

    suspend fun saveUser(user: User) {
        context.dataStore.edit { preferences ->
            preferences[PreferencesKeys.USER] = gson.toJson(user)
        }
    }

    fun getAuthToken(): Flow<String?> {
        return context.dataStore.data.map { preferences ->
            preferences[PreferencesKeys.TOKEN]
        }
    }

    fun getActivationToken(): Flow<String?> {
        return context.dataStore.data.map { preferences ->
            preferences[PreferencesKeys.ACTIVATION_TOKEN]
        }
    }

    fun getTempRegisterEmail(): Flow<String?> {
        return context.dataStore.data.map { preferences ->
            preferences[PreferencesKeys.TEMP_REGISTER_EMAIL]
        }
    }

    fun getTempRegisterPassword(): Flow<String?> {
        return context.dataStore.data.map { preferences ->
            preferences[PreferencesKeys.TEMP_REGISTER_PASSWORD]
        }
    }

    suspend fun clearTempRegisterData() {
        context.dataStore.edit { preferences ->
            preferences.remove(PreferencesKeys.TEMP_REGISTER_EMAIL)
            preferences.remove(PreferencesKeys.TEMP_REGISTER_PASSWORD)
        }
    }

    fun getUser(): Flow<User?> {
        return context.dataStore.data.map { preferences ->
            preferences[PreferencesKeys.USER]?.let { userJson ->
                try {
                    gson.fromJson(userJson, User::class.java)
                } catch (e: Exception) {
                    null
                }
            }
        }
    }

    suspend fun clearAll() {
        context.dataStore.edit { preferences ->
            preferences.clear()
        }
    }
}