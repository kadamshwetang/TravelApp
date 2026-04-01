package com.example.travelapp.ui.profile.edit

import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable

private object EditProfileNavigation {
    const val ROUTE = "edit_profile"
}

fun NavGraphBuilder.editProfileRoute(
    onNavigateClick: () -> Unit,
) {
    composable(route = EditProfileNavigation.ROUTE) {
        EditProfileScreen(onNavigateClick = onNavigateClick)
    }
}


fun NavHostController.navigateToEditProfileRoute() {
    navigate(route = EditProfileNavigation.ROUTE)
}