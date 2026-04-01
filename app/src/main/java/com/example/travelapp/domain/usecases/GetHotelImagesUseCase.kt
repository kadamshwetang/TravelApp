package com.example.travelapp.domain.usecases

import com.example.travelapp.data.repositories.hotel.HotelRepository
import com.example.travelapp.utils.Result
import javax.inject.Inject

interface GetHotelImagesUseCase {
    suspend operator fun invoke(hotelId: String): Result<List<String>>
}

class GetHotelImagesUseCaseImpl @Inject constructor(
    private val hotelRepository: HotelRepository
) : GetHotelImagesUseCase {
    override suspend fun invoke(hotelId: String): Result<List<String>> {
        return try {
            val imageUrls = hotelRepository.getHotelImages(hotelId)
            Result.Success(imageUrls)
        } catch (exception: Exception) {
            Result.Error(exception)
        }
    }
}