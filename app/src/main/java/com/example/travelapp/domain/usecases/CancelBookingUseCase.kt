package com.example.travelapp.domain.usecases

import com.example.travelapp.domain.valueobjects.BookingStatus
import com.example.travelapp.data.repositories.hotel.HotelRepository
import com.example.travelapp.utils.Result
import javax.inject.Inject

interface CancelBookingUseCase {
    suspend operator fun invoke(hotelId: String): Result<Unit>
}

class CancelBookingUseCaseImpl @Inject constructor(
    private val hotelRepository: HotelRepository
) : CancelBookingUseCase {
    override suspend fun invoke(hotelId: String): Result<Unit> {
        return try {
            hotelRepository.updateBookingStatus(hotelId, BookingStatus.CANCELED)
            Result.Success(Unit)
        } catch (exception: Exception) {
            Result.Error(exception)
        }
    }

}