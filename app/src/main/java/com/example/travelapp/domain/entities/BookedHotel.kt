package com.example.travelapp.domain.entities

import com.example.travelapp.domain.valueobjects.BookingStatus

data class BookedHotel(
    val hotel: Hotel,
    val status: BookingStatus
) {
    val address: String = "${hotel.city}, ${hotel.country}"
}