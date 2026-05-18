package com.example.nammamelavv

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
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
fun ManagerScreen(navController: NavController) {

    // Drama Details
    var dramaName by remember { mutableStateOf("") }

    var dramaTime by remember { mutableStateOf("") }

    // NEW DATE FIELD
    var dramaDate by remember { mutableStateOf("") }

    var venue by remember { mutableStateOf("") }

    // Cast Details
    var actorName by remember { mutableStateOf("") }

    var comedianName by remember { mutableStateOf("") }

    var singerName by remember { mutableStateOf("") }

    // Message
    var message by remember { mutableStateOf("") }

    val scrollState = rememberScrollState()

    val db = Firebase.firestore

    val lang by LanguageManager.language.collectAsState()

    // =====================================================
    // LOAD OLD DATA
    // =====================================================

    LaunchedEffect(Unit) {

        db.collection("drama")
            .document("today")
            .get()
            .addOnSuccessListener { document ->

                if (document.exists()) {

                    dramaName =
                        document.getString("dramaName") ?: ""

                    dramaTime =
                        document.getString("time") ?: ""

                    // LOAD DATE
                    dramaDate =
                        document.getString("date") ?: ""

                    venue =
                        document.getString("venue") ?: ""

                    actorName =
                        document.getString("actor") ?: ""

                    comedianName =
                        document.getString("comedian") ?: ""

                    singerName =
                        document.getString("singer") ?: ""
                }
            }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(DarkBg)
            .verticalScroll(scrollState)
            .padding(20.dp)
    ) {

        // =====================================================
        // TITLE
        // =====================================================

        Text(
            text = LanguageManager.text(
                "MANAGER PANEL",
                "ನಿರ್ವಾಹಕ ಫಲಕ",
                lang
            ),

            color = Gold,

            fontSize = 28.sp
        )

        Spacer(modifier = Modifier.height(25.dp))

        // =====================================================
        // DRAMA NAME
        // =====================================================

        OutlinedTextField(
            value = dramaName,

            onValueChange = {
                dramaName = it
            },

            label = {

                Text(
                    LanguageManager.text(
                        "Drama Name",
                        "ನಾಟಕದ ಹೆಸರು",
                        lang
                    )
                )
            },

            modifier = Modifier.fillMaxWidth(),

            colors = OutlinedTextFieldDefaults.colors(
                focusedTextColor = Color.White,
                unfocusedTextColor = Color.White,
                cursorColor = Color.White,
                focusedBorderColor = Gold,
                unfocusedBorderColor = Color.Gray
            )
        )

        Spacer(modifier = Modifier.height(15.dp))

        // =====================================================
        // DRAMA DATE
        // =====================================================

        OutlinedTextField(
            value = dramaDate,

            onValueChange = {
                dramaDate = it
            },

            label = {

                Text(
                    LanguageManager.text(
                        "Drama Date",
                        "ನಾಟಕದ ದಿನಾಂಕ",
                        lang
                    )
                )
            },

            modifier = Modifier.fillMaxWidth(),

            colors = OutlinedTextFieldDefaults.colors(
                focusedTextColor = Color.White,
                unfocusedTextColor = Color.White,
                cursorColor = Color.White,
                focusedBorderColor = Gold,
                unfocusedBorderColor = Color.Gray
            )
        )

        Spacer(modifier = Modifier.height(15.dp))

        // =====================================================
        // DRAMA TIME
        // =====================================================

        OutlinedTextField(
            value = dramaTime,

            onValueChange = {
                dramaTime = it
            },

            label = {

                Text(
                    LanguageManager.text(
                        "Drama Time",
                        "ನಾಟಕದ ಸಮಯ",
                        lang
                    )
                )
            },

            modifier = Modifier.fillMaxWidth(),

            colors = OutlinedTextFieldDefaults.colors(
                focusedTextColor = Color.White,
                unfocusedTextColor = Color.White,
                cursorColor = Color.White,
                focusedBorderColor = Gold,
                unfocusedBorderColor = Color.Gray
            )
        )

        Spacer(modifier = Modifier.height(15.dp))

        // =====================================================
        // VENUE
        // =====================================================

        OutlinedTextField(
            value = venue,

            onValueChange = {
                venue = it
            },

            label = {

                Text(
                    LanguageManager.text(
                        "Venue",
                        "ಸ್ಥಳ",
                        lang
                    )
                )
            },

            modifier = Modifier.fillMaxWidth(),

            colors = OutlinedTextFieldDefaults.colors(
                focusedTextColor = Color.White,
                unfocusedTextColor = Color.White,
                cursorColor = Color.White,
                focusedBorderColor = Gold,
                unfocusedBorderColor = Color.Gray
            )
        )

        Spacer(modifier = Modifier.height(20.dp))

        // =====================================================
        // ACTOR
        // =====================================================

        OutlinedTextField(
            value = actorName,

            onValueChange = {
                actorName = it
            },

            label = {

                Text(
                    LanguageManager.text(
                        "Actor Name",
                        "ನಟ ಹೆಸರು",
                        lang
                    )
                )
            },

            modifier = Modifier.fillMaxWidth(),

            colors = OutlinedTextFieldDefaults.colors(
                focusedTextColor = Color.White,
                unfocusedTextColor = Color.White,
                cursorColor = Color.White,
                focusedBorderColor = Gold,
                unfocusedBorderColor = Color.Gray
            )
        )

        Spacer(modifier = Modifier.height(15.dp))

        // =====================================================
        // COMEDIAN
        // =====================================================

        OutlinedTextField(
            value = comedianName,

            onValueChange = {
                comedianName = it
            },

            label = {

                Text(
                    LanguageManager.text(
                        "Comedian Name",
                        "ಹಾಸ್ಯನಟ ಹೆಸರು",
                        lang
                    )
                )
            },

            modifier = Modifier.fillMaxWidth(),

            colors = OutlinedTextFieldDefaults.colors(
                focusedTextColor = Color.White,
                unfocusedTextColor = Color.White,
                cursorColor = Color.White,
                focusedBorderColor = Gold,
                unfocusedBorderColor = Color.Gray
            )
        )

        Spacer(modifier = Modifier.height(15.dp))

        // =====================================================
        // SINGER
        // =====================================================

        OutlinedTextField(
            value = singerName,

            onValueChange = {
                singerName = it
            },

            label = {

                Text(
                    LanguageManager.text(
                        "Singer Name",
                        "ಗಾಯಕ ಹೆಸರು",
                        lang
                    )
                )
            },

            modifier = Modifier.fillMaxWidth(),

            colors = OutlinedTextFieldDefaults.colors(
                focusedTextColor = Color.White,
                unfocusedTextColor = Color.White,
                cursorColor = Color.White,
                focusedBorderColor = Gold,
                unfocusedBorderColor = Color.Gray
            )
        )

        Spacer(modifier = Modifier.height(30.dp))

        // =====================================================
        // UPDATE BUTTON
        // =====================================================

        Button(

            onClick = {

                val data = hashMapOf(

                    "dramaName" to dramaName,

                    // SAVE DATE
                    "date" to dramaDate,

                    "time" to dramaTime,

                    "venue" to venue,

                    "actor" to actorName,

                    "comedian" to comedianName,

                    "singer" to singerName
                )

                db.collection("drama")
                    .document("today")
                    .set(data)

                    .addOnSuccessListener {

                        message = LanguageManager.text(
                            "Updated Successfully",
                            "ಯಶಸ್ವಿಯಾಗಿ ನವೀಕರಿಸಲಾಗಿದೆ",
                            lang
                        )
                    }

                    .addOnFailureListener {

                        message = LanguageManager.text(
                            "Update Failed",
                            "ನವೀಕರಣ ವಿಫಲವಾಗಿದೆ",
                            lang
                        )
                    }
            },

            modifier = Modifier.fillMaxWidth(),

            colors = ButtonDefaults.buttonColors(
                containerColor = DarkRed
            )
        ) {

            Text(
                text = LanguageManager.text(
                    "UPDATE DRAMA",
                    "ನಾಟಕ ನವೀಕರಿಸಿ",
                    lang
                ),

                color = Color.White
            )
        }

        Spacer(modifier = Modifier.height(25.dp))

        // =====================================================
        // MESSAGE
        // =====================================================

        Text(
            text = message,

            color = Gold,

            fontSize = 16.sp
        )
    }
}