package com.example.nammamelavv

sealed class Screen(val route: String) {

    object Login : Screen("login")
    object Register : Screen("register")
    object Splash : Screen("splash")
    object Home : Screen("home")

    object TonightPlay : Screen("tonight_play")
    object SeatMap : Screen("seat_map")
    object CastList : Screen("cast_list")
    object FanWall : Screen("fan_wall")
    object Manager : Screen("manager")
    object Confirmation : Screen("confirmation")
}