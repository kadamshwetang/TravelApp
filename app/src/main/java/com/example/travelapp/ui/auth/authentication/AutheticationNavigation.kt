package com.example.travelapp.ui.auth.authentication

import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import com.example.travelapp.ui.welcome.WelcomeNavigation

object AuthenticationNavigation {
    const val ROUTE = "authentication"
}

fun NavGraphBuilder.authenticationRoute(
    onSignIn: () -> Unit,
    onSignUp: () -> Unit,
    onNavigateToFillProfile: () -> Unit
) {
    composable(route = AuthenticationNavigation.ROUTE) {
        AuthenticationScreen(
            onSignInWithPassword = onSignIn,
            onSignUp = onSignUp,
            onNavigateToFillProfile = onNavigateToFillProfile
        )
    }
}

fun NavHostController.navigateToAuthenticationRoute() {
    navigate(AuthenticationNavigation.ROUTE) {
        popUpTo(WelcomeNavigation.ROUTE) {
            inclusive = true
        }
    }
}