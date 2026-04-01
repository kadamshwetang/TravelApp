package com.example.travelapp.domain.valueobjects

import com.example.travelapp.R

enum class HotelCategory {
    RECOMMENDED, POPULAR, TRENDING
}

val HotelCategory.stringResId
    get() = when (this) {
        HotelCategory.POPULAR -> R.string.popular
        HotelCategory.RECOMMENDED -> R.string.recommended
        HotelCategory.TRENDING -> R.string.trending
    }