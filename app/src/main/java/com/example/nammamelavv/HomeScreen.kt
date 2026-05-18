package com.example.nammamelavv

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.google.firebase.firestore.ktx.firestore
import com.google.firebase.ktx.Firebase

@Composable
fun HomeScreen(navController: NavController) {

    // Drama Details
    var dramaName by remember {
        mutableStateOf("Loading...")
    }

    var dramaVenue by remember {
        mutableStateOf("")
    }

    var dramaDate by remember {
        mutableStateOf("")
    }

    var dramaTime by remember {
        mutableStateOf("")
    }

    val db = Firebase.firestore

    // Current Language
    val lang by LanguageManager.language.collectAsState()

    // Firebase Drama Fetch
    LaunchedEffect(Unit) {

        db.collection("drama")
            .document("today")
            .addSnapshotListener { snapshot, _ ->

                if (snapshot != null && snapshot.exists()) {

                    dramaName =
                        snapshot.getString("dramaName")
                            ?: "No Drama"

                    dramaVenue =
                        snapshot.getString("venue")
                            ?: "No Venue"

                    dramaDate =
                        snapshot.getString("date")
                            ?: "No Date"

                    dramaTime =
                        snapshot.getString("time")
                            ?: "No Time"
                }
            }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(DarkBg)
            .padding(16.dp)
    ) {

        // =====================================================
        // APP TITLE
        // =====================================================

        Text(
            text =
                if (lang == "KN")
                    "ನಮ್ಮ ಮೇಳ"
                else
                    "NAMMA MELA",

            color = Gold,
            fontSize = 30.sp
        )

        Spacer(modifier = Modifier.height(20.dp))

        // =====================================================
        // TONIGHT DRAMA CARD
        // =====================================================

        Card(
            modifier = Modifier.fillMaxWidth(),

            colors = CardDefaults.cardColors(
                containerColor = DarkRed
            )
        ) {

            Column(
                modifier = Modifier.padding(16.dp)
            ) {

                // TITLE
                Text(
                    text =
                        if (lang == "KN")
                            "ಇಂದಿನ ನಾಟಕ"
                        else
                            "Tonight's Drama",

                    color = Color.White,
                    fontSize = 20.sp
                )

                Spacer(modifier = Modifier.height(12.dp))

                // DRAMA NAME
                Text(
                    text = dramaName,
                    color = Gold,
                    fontSize = 26.sp
                )

                Spacer(modifier = Modifier.height(14.dp))

                // VENUE
                Text(
                    text =
                        if (lang == "KN")
                            "ಸ್ಥಳ: $dramaVenue"
                        else
                            "Venue: $dramaVenue",

                    color = Color.White,
                    fontSize = 16.sp
                )

                Spacer(modifier = Modifier.height(6.dp))

                // DATE
                Text(
                    text =
                        if (lang == "KN")
                            "ದಿನಾಂಕ: $dramaDate"
                        else
                            "Date: $dramaDate",

                    color = Color.White,
                    fontSize = 16.sp
                )

                Spacer(modifier = Modifier.height(6.dp))

                // TIME
                Text(
                    text =
                        if (lang == "KN")
                            "ಸಮಯ: $dramaTime"
                        else
                            "Time: $dramaTime",

                    color = Color.White,
                    fontSize = 16.sp
                )
            }
        }

        Spacer(modifier = Modifier.height(30.dp))

        // =====================================================
        // MENU LIST
        // =====================================================

        val menu = listOf(

            Pair(
                if (lang == "KN")
                    "ಸೀಟು ಕಾಯ್ದಿರಿಸುವಿಕೆ"
                else
                    "SEAT BOOKING",

                Screen.SeatMap.route
            ),

            Pair(
                if (lang == "KN")
                    "ನಟರ ಪಟ್ಟಿ"
                else
                    "CAST LIST",

                Screen.CastList.route
            ),

            Pair(
                if (lang == "KN")
                    "ಅಭಿಮಾನಿಗಳ ಗೋಡೆ"
                else
                    "FAN WALL",

                Screen.FanWall.route
            ),

            Pair(
                if (lang == "KN")
                    "ವ್ಯವಸ್ಥಾಪಕರು"
                else
                    "MANAGER",

                Screen.Manager.route
            )
        )

        // =====================================================
        // GRID BUTTONS
        // =====================================================

        LazyVerticalGrid(
            columns = GridCells.Fixed(2),

            modifier = Modifier.fillMaxSize(),

            verticalArrangement = Arrangement.spacedBy(16.dp),

            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {

            items(menu) { item ->

                Button(
                    onClick = {

                        navController.navigate(
                            item.second
                        )
                    },

                    modifier = Modifier
                        .fillMaxWidth()
                        .height(120.dp),

                    colors = ButtonDefaults.buttonColors(
                        containerColor = DarkRed
                    )
                ) {

                    Text(
                        text = item.first,
                        color = Color.White,
                        fontSize = 16.sp
                    )
                }
            }
        }
    }
}