package com.example.travelapp.domain.valueobjects

import com.example.travelapp.R

enum class RatingFilter {
    ALL, FIVE, FOUR, THREE, TWO
}

fun RatingFilter.asStringRes() = when (this) {
    RatingFilter.ALL -> R.string.all
    RatingFilter.FIVE -> R.string._5
    RatingFilter.FOUR -> R.string._4
    RatingFilter.THREE -> R.string._3
    RatingFilter.TWO -> R.string._2
}