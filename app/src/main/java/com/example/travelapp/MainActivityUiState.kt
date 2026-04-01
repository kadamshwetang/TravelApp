package com.example.travelapp

data class MainActivityUiState(
    val isLoading: Boolean = true,
    val isLoggedIn: Boolean = false,
    val showOnboarding: Boolean = true
)

sealed interface MainActivityIntent {
    data class AuthStateChange(val isUserLoggedIn: Boolean) : MainActivityIntent
}
