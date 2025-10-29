package com.moril.traveliandroid.data.model

import com.google.gson.annotations.SerializedName

data class Coordinates(
    val lat: Double,
    val lng: Double
)

data class LocationInfo(
    val name: String,
    val coordinates: Coordinates,
    val photoRef: String,
    val url: String
)

data class Traveler(
    val id: Int,
    val title: String,
    val desc: String,
    val icon: String,
    val people: String
)

data class Budget(
    val id: Int,
    val title: String,
    val desc: String,
    val icon: String
)

data class TripData(
    val locationInfoNow: LocationInfo,
    val locationInfo: LocationInfo,
    val traveler: Traveler,
    val budget: Budget,
    val startDate: String,
    val endDate: String,
    val totalNoOfDays: Int
)

data class Flight(
    val airlineName: String,
    val approxPrice: String,
    val details: String,
    val airlineUrl: String,
    val airlineLogo: String
)

data class Hotel(
    val hotelName: String,
    val address: String,
    val price: String,
    val geoCoordinates: List<Double>,
    val rating: Double,
    val description: String,
    val bookingUrl: String
)

data class Plan(
    val placeName: String,
    val placeAddress: String,
    val placeDetails: String,
    val geoCoordinates: List<Double>,
    val ticketPricing: String,
    val timeToTravel: String
)

data class Itinerary(
    val day: String,
    val bestTime: String,
    val plan: List<Plan>
)

data class TravelPlan(
    val location: String,
    val duration: String,
    val travelers: String,
    val budget: String,
    val flights: List<Flight>,
    val hotels: List<Hotel>,
    val itinerary: List<Itinerary>
)

data class Trip(
    @SerializedName("_id")
    val id: String,
    val user: String,
    val tripData: TripData,
    val travelPlan: TravelPlan,
    val createdAt: String,
    val updatedAt: String,
    val customTripId: String,
    @SerializedName("__v")
    val version: Int
)

data class TripsResponse(
    val numberOfTrips: Int,
    val trips: List<Trip>,
    val currentPage: Int,
    val totalPages: Int,
    val isLastPage: Boolean
)