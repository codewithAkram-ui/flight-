package com.example.flightfaang.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.flightfaang.viewmodel.FlightViewModel

@Composable
fun FlightScreen() {

    val viewModel = FlightViewModel()
    val flight = viewModel.getFlight()

    Scaffold { padding ->

        Column(
            modifier = Modifier
                .padding(padding)
                .padding(24.dp)
        ) {

            Card(
                shape = MaterialTheme.shapes.large,
                elevation = CardDefaults.cardElevation(8.dp)
            ) {
                Column(
                    modifier = Modifier.padding(24.dp)
                ) {
                    Text(
                        text = "Flight ${flight.flightNumber}",
                        fontSize = 24.sp
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    Row(
                        horizontalArrangement = Arrangement.SpaceBetween,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("${flight.departureCode}  ${flight.departureTime}")
                        Text("${flight.arrivalCode}  ${flight.arrivalTime}")
                    }
                }
            }
        }
    }
}
