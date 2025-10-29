package com.moril.traveliandroid.data.api

import com.moril.traveliandroid.data.model.TripsResponse
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Header

interface TripApiService {
    
    @GET("trips/findAll")
    suspend fun getAllTrips(
        @Header("Authorization") token: String
    ): Response<TripsResponse>
}