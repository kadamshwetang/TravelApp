package com.example.travelapp.data.database.hotel

import com.example.travelapp.domain.valueobjects.BookingStatus

data class BookingDocument(
    val hotelId: String = "",
    val status: BookingStatus = BookingStatus.ONGOING
//    val name: String,
//    val guests: Int,
//    val checkIn: String,
//    val checkOut: String
)