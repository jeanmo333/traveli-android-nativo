package com.moril.traveliandroid.data.repository

import com.moril.traveliandroid.data.api.TripApiService
import com.moril.traveliandroid.data.model.Resource
import com.moril.traveliandroid.data.model.TripsResponse
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import retrofit2.HttpException
import java.io.IOException
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class TripRepository @Inject constructor(
    private val tripApiService: TripApiService
) {

    suspend fun getAllTrips(token: String): Flow<Resource<TripsResponse>> = flow {
        try {
            emit(Resource.Loading<TripsResponse>())
            
            val bearerToken = "Bearer $token"
            val response = tripApiService.getAllTrips(bearerToken)
            
            if (response.isSuccessful) {
                response.body()?.let { tripsResponse ->
                    emit(Resource.Success(tripsResponse))
                } ?: emit(Resource.Error("Response body is null"))
            } else {
                val errorBody = response.errorBody()?.string()
                emit(Resource.Error(errorBody ?: "Failed to fetch trips"))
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