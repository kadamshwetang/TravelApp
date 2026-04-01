package com.example.travelapp.ui.auth.authentication

data class AuthenticationUiState (
    val loading: Boolean = false,
    val signedUpNewUser: Boolean = false
){
    fun signUpNewUser() = copy(loading = false, signedUpNewUser = true)

}