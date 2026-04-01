package com.example.travelapp.ui.booking

import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.NavOptions
import androidx.navigation.compose.composable

object BookingNavigation {
    const val ROUTE = "booking"
}

fun NavGraphBuilder.bookingRoute() {
    composable(route = BookingNavigation.ROUTE) {
        BookingScreen()
    }
}

fun NavHostController.navigateToBookingRoute(navOptions: NavOptions? = null) {
    navigate(route = BookingNavigation.ROUTE, navOptions = navOptions)
}