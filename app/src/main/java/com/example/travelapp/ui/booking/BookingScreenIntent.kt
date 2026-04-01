package com.example.travelapp.ui.booking

import com.example.travelapp.domain.valueobjects.BookingStatus
import com.example.travelapp.domain.entities.Hotel

sealed interface BookingScreenIntent {
    data class ConfirmBookingCanceling(val hotel: Hotel) : BookingScreenIntent
    data class ChangeBookingStatusFiler(val status: BookingStatus) : BookingScreenIntent
    data class CancelBooking(val hotel: Hotel) : BookingScreenIntent
    data object HideBottomSheet : BookingScreenIntent
}