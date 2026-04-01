package com.example.travelapp.ui.home.recentlybooked

import com.example.travelapp.domain.entities.HotelSummary
import com.example.travelapp.designsystem.components.HotelDisplayMode

data class RecentlyBookedUiState(
    val isLoading: Boolean = true,
    val hotelDisplayMode: HotelDisplayMode = HotelDisplayMode.LIST,
    val hotels: List<HotelSummary> = emptyList()
) {

    fun updateIsLoading(value: Boolean) = copy(isLoading = value)
    fun updateDisplayMode(value: HotelDisplayMode) = copy(hotelDisplayMode = value)
    fun updateHotels(value: List<HotelSummary>) = copy(hotels = value)
}