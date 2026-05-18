package com.example.nammamelavv

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.google.firebase.FirebaseApp

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Firebase Initialization
        FirebaseApp.initializeApp(this)

        Log.d("FIREBASE", "Firebase Initialized")

        setContent {

            // Navigation Controller
            val navController = rememberNavController()

            // Main ViewModel
            val viewModel: MainViewModel = viewModel()

            // App Navigation
            NavHost(
                navController = navController,

                // First Screen
                startDestination = Screen.Login.route
            ) {

                // ===================================================
                // LOGIN SCREEN
                // ===================================================
                composable(Screen.Login.route) {

                    LoginScreen(

                        // Login Success
                        onLoginSuccess = {

                            // Open Splash Screen after login
                            navController.navigate(
                                Screen.Splash.route
                            )
                        },

                        // Open Register Screen
                        onRegisterClick = {

                            navController.navigate(
                                Screen.Register.route
                            )
                        }
                    )
                }

                // ===================================================
                // REGISTER SCREEN
                // ===================================================
                composable(Screen.Register.route) {

                    RegisterScreen(

                        // After Register return Login
                        onRegisterSuccess = {

                            navController.navigate(
                                Screen.Login.route
                            )
                        }
                    )
                }

                // ===================================================
                // SPLASH SCREEN
                // ===================================================
                composable(Screen.Splash.route) {

                    SplashScreen(

                        // After Language Selection
                        onNext = {

                            navController.navigate(
                                Screen.Home.route
                            )
                        }
                    )
                }

                // ===================================================
                // HOME SCREEN
                // ===================================================
                composable(Screen.Home.route) {

                    HomeScreen(navController)
                }

                // ===================================================
                // TONIGHT PLAY SCREEN
                // ===================================================
                composable(Screen.TonightPlay.route) {

                    TonightPlayScreen(navController)
                }

                // ===================================================
                // SEAT BOOKING SCREEN
                // ===================================================
                composable(Screen.SeatMap.route) {

                    SeatSelectionScreen(
                        viewModel,
                        navController
                    )
                }

                // ===================================================
                // CAST LIST SCREEN
                // ===================================================
                composable(Screen.CastList.route) {

                    CastListScreen(navController)
                }

                // ===================================================
                // FAN WALL SCREEN
                // ===================================================
                composable(Screen.FanWall.route) {

                    FanWallScreen(navController)
                }

                // ===================================================
                // MANAGER SCREEN
                // ===================================================
                composable(Screen.Manager.route) {

                    ManagerScreen(navController)
                }

                // ===================================================
                // CONFIRMATION SCREEN
                // ===================================================
                composable(Screen.Confirmation.route) {

                    ConfirmationScreen(
                        navController,
                        viewModel
                    )
                }
            }
        }
    }
}