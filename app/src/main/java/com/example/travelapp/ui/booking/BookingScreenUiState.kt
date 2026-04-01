package com.example.travelapp.ui.booking

import com.example.travelapp.domain.entities.BookedHotel
import com.example.travelapp.domain.valueobjects.BookingStatus
import com.example.travelapp.domain.entities.Hotel

data class BookingScreenUiState(
    val isLoading: Boolean = false,
    val hotels: List<BookedHotel> = emptyList(),
    val bookingStatusFilter: BookingStatus = BookingStatus.ONGOING,
    val hotelToCancel: Hotel? = null
) {
    val hotelsToDisplay
        get() = hotels.filter { it.status == bookingStatusFilter }

    fun updateIsLoading(value: Boolean) = copy(isLoading = value)

    fun updateHotels(value: List<BookedHotel>) = copy(hotels = value)

    fun updateBookingStatusFilter(value: BookingStatus) = copy(bookingStatusFilter = value)

    fun updateHotelToCancel(value: Hotel?) = copy(hotelToCancel = value)
}
