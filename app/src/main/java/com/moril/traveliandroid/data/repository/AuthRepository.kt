package com.moril.traveliandroid.data.repository

import com.moril.traveliandroid.data.api.AuthApiService
import com.moril.traveliandroid.data.model.CreateUserRequest
import com.moril.traveliandroid.data.model.CreateUserResponse
import com.moril.traveliandroid.data.model.LoginRequest
import com.moril.traveliandroid.data.model.LoginResponse
import com.moril.traveliandroid.data.model.RegisterRequest
import com.moril.traveliandroid.data.model.RegisterResponse
import com.moril.traveliandroid.data.model.Resource
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import retrofit2.HttpException
import java.io.IOException
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class AuthRepository @Inject constructor(
    private val authApiService: AuthApiService
) {

    suspend fun login(email: String, password: String): Flow<Resource<LoginResponse>> = flow {
        try {
            emit(Resource.Loading<LoginResponse>())
            
            val loginRequest = LoginRequest(email = email, password = password)
            val response = authApiService.login(loginRequest)
            
            if (response.isSuccessful) {
                response.body()?.let { loginResponse ->
                    emit(Resource.Success(loginResponse))
                } ?: emit(Resource.Error("Response body is null"))
            } else {
                val errorBody = response.errorBody()?.string()
                emit(Resource.Error(errorBody ?: "Login failed"))
            }
            
        } catch (e: HttpException) {
            emit(Resource.Error(e.localizedMessage ?: "An unexpected error occurred"))
        } catch (e: IOException) {
            emit(Resource.Error("Couldn't reach server, check your internet connection"))
        } catch (e: Exception) {
            emit(Resource.Error(e.localizedMessage ?: "An unexpected error occurred"))
        }
    }

    suspend fun sendRegisterToken(firstname: String, email: String, password: String, language: String ): Flow<Resource<RegisterResponse>> = flow {
        try {
            emit(Resource.Loading<RegisterResponse>())
            
            val registerRequest = RegisterRequest(firstname = firstname, email = email, password = password, language = language)
            val response = authApiService.sendRegisterToken(registerRequest)
            
            if (response.isSuccessful) {
                response.body()?.let { registerResponse ->
                    emit(Resource.Success(registerResponse))
                } ?: emit(Resource.Error("Response body is null"))
            } else {
                val errorBody = response.errorBody()?.string()
                emit(Resource.Error(errorBody ?: "Registration failed"))
            }
            
        } catch (e: HttpException) {
            emit(Resource.Error(e.localizedMessage ?: "An unexpected error occurred"))
        } catch (e: IOException) {
            emit(Resource.Error("Couldn't reach server, check your internet connection"))
        } catch (e: Exception) {
            emit(Resource.Error(e.localizedMessage ?: "An unexpected error occurred"))
        }
    }

    suspend fun createUser(activationToken: String, activationCode: String): Flow<Resource<CreateUserResponse>> = flow {
        try {
            emit(Resource.Loading<CreateUserResponse>())
            
            val createUserRequest = CreateUserRequest(activation_token = activationToken, activation_code = activationCode)
            val response = authApiService.createUser(createUserRequest)
            
            if (response.isSuccessful) {
                response.body()?.let { createUserResponse ->
                    emit(Resource.Success(createUserResponse))
                } ?: emit(Resource.Error("Response body is null"))
            } else {
                val errorBody = response.errorBody()?.string()
                emit(Resource.Error(errorBody ?: "User creation failed"))
            }
            
        } catch (e: HttpException) {
            emit(Resource.Error(e.localizedMessage ?: "An unexpected error occurred"))
        } catch (e: IOException) {
            emit(Resource.Error("Couldn't reach server, check your internet connection"))
        } catch (e: Exception) {
            emit(Resource.Error(e.localizedMessage ?: "An unexpected error occurred"))
        }
    }
}