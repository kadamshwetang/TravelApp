package com.example.travelapp.ui.search

import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.NavOptions
import androidx.navigation.compose.composable

object SearchNavigation {
    const val ROUTE = "search"
}

fun NavGraphBuilder.searchRoute(
    onHotelClick: (hotelId: String) -> Unit
) {
    composable(route = SearchNavigation.ROUTE) {
        SearchScreen(onHotelClick = onHotelClick)
    }
}

fun NavHostController.navigateToSearchRoute(navOptions: NavOptions? = null) {
    navigate(route = SearchNavigation.ROUTE, navOptions = navOptions)
}