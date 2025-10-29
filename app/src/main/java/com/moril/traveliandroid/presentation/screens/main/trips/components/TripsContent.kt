package com.moril.traveliandroid.presentation.screens.main.trips.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.hilt.navigation.compose.hiltViewModel
import com.moril.traveliandroid.presentation.components.HeadingLarge
import com.moril.traveliandroid.presentation.components.BodyLarge
import com.moril.traveliandroid.presentation.components.BodyMedium
import com.moril.traveliandroid.presentation.screens.main.home.HomeViewModel

@Composable
fun TripsContent(
    paddingValues: PaddingValues,
    navController: NavHostController,
    viewModel: HomeViewModel = hiltViewModel()
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
            .padding(paddingValues)
            .padding(16.dp)
    ) {
        // Header
        HeadingLarge(
            text = "My Trips",
            modifier = Modifier.padding(vertical = 16.dp)
        )
        
        // Trips summary
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            BodyLarge(
                text = "Total: ${viewModel.numberOfTrips} trips"
            )
            
            if (viewModel.isLoading) {
                CircularProgressIndicator(
                    modifier = Modifier.width(20.dp),
                    strokeWidth = 2.dp
                )
            }
        }
        
        Spacer(modifier = Modifier.height(16.dp))
        
        // Trips list
        if (viewModel.trips.isNotEmpty()) {
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(viewModel.trips) { trip ->
                    TripCard(trip = trip)
                }
            }
        } else if (!viewModel.isLoading) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                BodyLarge(
                    text = "No trips found",
                    color = Color.Gray,
                    textAlign = TextAlign.Center
                )
            }
        }
    }
}

@Composable
fun TripCard(trip: com.moril.traveliandroid.data.model.Trip) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            // Destination
            HeadingLarge(
                text = trip.tripData.locationInfo.name,
                color = Color(0xFF1976D2)
            )
            
            Spacer(modifier = Modifier.height(8.dp))
            
            // Trip details
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column {
                    BodyMedium(
                        text = "Duration",
                        color = Color.Gray
                    )
                    BodyMedium(
                        text = "${trip.tripData.totalNoOfDays} days"
                    )
                }
                
                Column {
                    BodyMedium(
                        text = "Travelers",
                        color = Color.Gray
                    )
                    BodyMedium(
                        text = trip.tripData.traveler.title
                    )
                }
                
                Column {
                    BodyMedium(
                        text = "Budget",
                        color = Color.Gray
                    )
                    BodyMedium(
                        text = trip.tripData.budget.title
                    )
                }
            }
            
            Spacer(modifier = Modifier.height(8.dp))
            
            // From -> To
            BodyMedium(
                text = "${trip.tripData.locationInfoNow.name} → ${trip.tripData.locationInfo.name}",
                color = Color.Gray
            )
        }
    }
}