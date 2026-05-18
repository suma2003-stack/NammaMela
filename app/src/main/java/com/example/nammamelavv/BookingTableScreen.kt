package com.example.nammamelavv

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.google.firebase.database.FirebaseDatabase

@Composable
fun BookingTableScreen() {

    val db = FirebaseDatabase.getInstance().getReference("bookings")

    var bookingList by remember { mutableStateOf(listOf<BookingData>()) }

    LaunchedEffect(Unit) {

        db.addValueEventListener(object :
            com.google.firebase.database.ValueEventListener {

            override fun onDataChange(snapshot: com.google.firebase.database.DataSnapshot) {

                val list = mutableListOf<BookingData>()

                for (child in snapshot.children) {

                    val data = child.getValue(BookingData::class.java)

                    if (data != null) {
                        list.add(data)
                    }
                }

                bookingList = list
            }

            override fun onCancelled(error: com.google.firebase.database.DatabaseError) {}
        })
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        Text("BOOKING TABLE")

        Spacer(Modifier.height(10.dp))

        LazyColumn {

            items(bookingList) { booking ->

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(8.dp)
                ) {

                    Column(Modifier.padding(16.dp)) {

                        Text("Drama: ${booking.drama}")
                        Text("Seat: ${booking.seat}")
                        Text("Name: ${booking.name}")
                        Text("Phone: ${booking.phone}")
                        Text("Time: ${booking.time}")
                    }
                }
            }
        }
    }
}