package com.example.travelapp.ui.hoteldetails

import com.example.travelapp.domain.entities.HotelDetails

sealed interface HotelDetailsUiState {

    data object Loading : HotelDetailsUiState
    data object Error : HotelDetailsUiState
    data class Success(
        val hotelDetails: HotelDetails,
        val isBookmarked: Boolean,
        val isHotelBooked: Boolean = false
    ) : HotelDetailsUiState {
        fun updateIsHotelBooked(value: Boolean) = copy(isHotelBooked = value)
    }
}


