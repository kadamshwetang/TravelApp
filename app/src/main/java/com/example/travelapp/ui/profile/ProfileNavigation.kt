package com.example.travelapp.ui.profile

import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.NavOptions
import androidx.navigation.compose.composable

object ProfileNavigation {
    const val ROUTE = "profile"
}

fun NavGraphBuilder.profileRoute(
    onEditProfileClick: () -> Unit,
    onSecurityClick: () -> Unit
) {
    composable(route = ProfileNavigation.ROUTE) {
        ProfileScreen(
            onEditProfileClick = onEditProfileClick,
            onSecurityClick = onSecurityClick
        )
    }
}

fun NavHostController.navigateToProfileRoute(navOptions: NavOptions? = null) {
    navigate(route = ProfileNavigation.ROUTE, navOptions = navOptions)
}