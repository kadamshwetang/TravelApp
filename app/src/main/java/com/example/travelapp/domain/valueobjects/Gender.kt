package com.example.travelapp.domain.valueobjects

import com.example.travelapp.R

enum class Gender {
    MALE, FEMALE
}

val Gender.nameStringResId: Int
    get() = when (this) {
        Gender.MALE -> R.string.male
        Gender.FEMALE -> R.string.female
    }