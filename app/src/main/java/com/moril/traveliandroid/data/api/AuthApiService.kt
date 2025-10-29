package com.moril.traveliandroid.data.api

import com.moril.traveliandroid.data.model.CreateUserRequest
import com.moril.traveliandroid.data.model.CreateUserResponse
import com.moril.traveliandroid.data.model.LoginRequest
import com.moril.traveliandroid.data.model.LoginResponse
import com.moril.traveliandroid.data.model.RegisterRequest
import com.moril.traveliandroid.data.model.RegisterResponse
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.POST

interface AuthApiService {
    
    @POST("users/login")
    suspend fun login(
        @Body loginRequest: LoginRequest
    ): Response<LoginResponse>
    
    @POST("users/send-register-token")
    suspend fun sendRegisterToken(
        @Body registerRequest: RegisterRequest
    ): Response<RegisterResponse>
    
    @POST("users")
    suspend fun createUser(
        @Body createUserRequest: CreateUserRequest
    ): Response<CreateUserResponse>
}