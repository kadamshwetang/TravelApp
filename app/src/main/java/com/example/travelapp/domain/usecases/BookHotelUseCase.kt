package com.example.travelapp.domain.usecases

import com.example.travelapp.data.repositories.hotel.HotelRepository
import com.example.travelapp.utils.Result
import javax.inject.Inject

interface BookHotelUseCase {
    suspend operator fun invoke(hotelId: String): Result<Unit>
}

class BookHotelUseCaseImpl @Inject constructor(
    private val hotelRepository: HotelRepository
) : BookHotelUseCase {
    override suspend fun invoke(hotelId: String): Result<Unit> {
        return try {
            hotelRepository.addToBooked(hotelId)
            Result.Success(Unit)
        } catch (exception: Exception) {
            Result.Error(exception)
        }
    }
}