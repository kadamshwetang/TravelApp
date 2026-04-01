package com.example.travelapp.domain.entities

data class HotelReviews(
    val numberOfReviews: Int,
    val averageRating: Double,
    val reviews: List<HotelDetails.Review>
)