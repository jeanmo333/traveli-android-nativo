package com.moril.traveliandroid.presentation.screens.main.home.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Place
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.moril.traveliandroid.data.model.Trip
import com.moril.traveliandroid.presentation.components.BodyLarge
import com.moril.traveliandroid.presentation.components.BodyMedium
import com.moril.traveliandroid.presentation.components.HeadingLarge
import com.moril.traveliandroid.presentation.screens.main.home.HomeViewModel

@Composable
fun HomeContent(
    paddingValues: PaddingValues,
    viewModel: HomeViewModel = hiltViewModel()
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
            .padding(paddingValues)
    ) {
        // Hero Section con gradiente
        HeroSection(
            modifier = Modifier.padding(16.dp)
        )
        
        // Trips Section
        if (viewModel.isLoading) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator(
                    color = Color(0xFF1976D2)
                )
            }
        } else if (viewModel.trips.isNotEmpty()) {
            TripsList(
                trips = viewModel.trips,
                modifier = Modifier.padding(horizontal = 16.dp)
            )
        } else {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                EmptyTripsState()
            }
        }
    }
}

@Composable
fun HeroSection(modifier: Modifier = Modifier) {
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.Transparent
        )
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    brush = Brush.horizontalGradient(
                        colors = listOf(
                            Color(0xFF1976D2),
                            Color(0xFF42A5F5)
                        )
                    ),
                    shape = RoundedCornerShape(16.dp)
                )
                .padding(24.dp)
        ) {
            Column {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Icon(
                        imageVector = Icons.Default.Star,
                        contentDescription = "AI",
                        tint = Color.White,
                        modifier = Modifier.size(32.dp)
                    )
                    Spacer(modifier = Modifier.width(12.dp))
                    Text(
                        text = "AI-Powered Travel",
                        color = Color.White,
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
                
                Spacer(modifier = Modifier.height(12.dp))
                
                Text(
                    text = "Discover amazing destinations with personalized recommendations",
                    color = Color.White.copy(alpha = 0.9f),
                    fontSize = 16.sp
                )
                
                Spacer(modifier = Modifier.height(16.dp))
                
                Button(
                    onClick = { },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color.White
                    ),
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.Place,
                        contentDescription = "Explore",
                        tint = Color(0xFF1976D2),
                        modifier = Modifier.size(20.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "Explore Now",
                        color = Color(0xFF1976D2),
                        fontWeight = FontWeight.Medium
                    )
                }
            }
        }
    }
}

@Composable
fun TripsList(
    trips: List<Trip>,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            HeadingLarge(text = "Your Trips")
            if (trips.isNotEmpty()) {
                TextButton(onClick = { }) {
                    BodyMedium(
                        text = "See All",
                        color = Color(0xFF1976D2)
                    )
                }
            }
        }
        
        if (trips.isEmpty()) {
            EmptyTripsState()
        } else {
            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(trips) { trip ->
                    TripCard(trip = trip)
                }
            }
        }
    }
}

@Composable
fun EmptyTripsState() {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 32.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFFF5F5F5)
        ),
        shape = RoundedCornerShape(12.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(32.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Icon(
                imageVector = Icons.Default.Place,
                contentDescription = "No trips",
                tint = Color(0xFF9E9E9E),
                modifier = Modifier.size(64.dp)
            )
            
            Spacer(modifier = Modifier.height(16.dp))
            
            HeadingLarge(
                text = "No trips yet",
                color = Color(0xFF757575)
            )
            
            Spacer(modifier = Modifier.height(8.dp))
            
            BodyMedium(
                text = "Start planning your next adventure!",
                color = Color(0xFF9E9E9E)
            )
            
            Spacer(modifier = Modifier.height(24.dp))
            
            Button(
                onClick = { },
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF1976D2)
                ),
                shape = RoundedCornerShape(8.dp)
            ) {
                BodyMedium(
                    text = "Plan a Trip",
                    color = Color.White
                )
            }
        }
    }
}

@Composable
fun TripCard(trip: Trip) {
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
                        text = "Duración",
                        color = Color.Gray
                    )
                    BodyMedium(
                        text = "${trip.tripData.totalNoOfDays} días"
                    )
                }
                
                Column {
                    BodyMedium(
                        text = "Viajeros",
                        color = Color.Gray
                    )
                    BodyMedium(
                        text = trip.tripData.traveler.title
                    )
                }
                
                Column {
                    BodyMedium(
                        text = "Presupuesto",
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

