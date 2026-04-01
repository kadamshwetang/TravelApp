package com.example.travelapp.utils

import androidx.core.util.PatternsCompat

fun isValidEmail(email: String): Boolean {
    val pattern = PatternsCompat.EMAIL_ADDRESS
    return pattern.matcher(email.trim()).matches()
}

fun isValidPassword(password: String): Boolean {
    return password.trim().length >= 6
}