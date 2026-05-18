package com.example.nammamelavv

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@Composable
fun TicketScreen(
    viewModel: MainViewModel,
    navController: NavController
) {

    Column(
        Modifier.fillMaxSize().padding(20.dp)
    ) {

        Text("🎟 TICKET CONFIRMED")

        Spacer(Modifier.height(20.dp))

        Text("Seat: ${viewModel.selectedSeat.value}")
        Text("Drama: ${viewModel.selectedDrama.value}")
        Text("Name: ${viewModel.userName.value}")
        Text("Phone: ${viewModel.userPhone.value}")

        Spacer(Modifier.height(30.dp))

        Button(onClick = {
            navController.navigate("home")
        }) {
            Text("GO HOME")
        }
    }
}