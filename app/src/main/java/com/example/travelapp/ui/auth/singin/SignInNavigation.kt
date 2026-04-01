package com.example.travelapp.ui.auth.singin

import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.NavOptions
import androidx.navigation.compose.composable

object SignInNavigation {
    const val ROUTE = "sign_in"
}

fun NavGraphBuilder.signInRoute(
    onNavigateClick: () -> Unit,
    onSignUp: () -> Unit,
    onForgotPassword: () -> Unit,
    onNavigateToHome: () -> Unit
) {
    composable(route = SignInNavigation.ROUTE) {
        SignInScreen(
            onNavigateClick = onNavigateClick,
            onSignUp = onSignUp,
            onForgotPassword = onForgotPassword,
            onNavigateToHome = onNavigateToHome
        )
    }
}

fun NavHostController.navigateToSignInRoute(navOptions: NavOptions? = null) {
    navigate(route = SignInNavigation.ROUTE, navOptions = navOptions)
}