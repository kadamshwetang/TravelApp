package com.example.travelapp.domain.usecases

import com.example.travelapp.data.repositories.hotel.HotelRepository
import javax.inject.Inject
import com.example.travelapp.utils.Result

interface BookmarkHotelUseCase {
    suspend operator fun invoke(hotelId: String, bookmark: Boolean): Result<Unit>
}

class BookmarkHotelUseCaseImpl @Inject constructor(
    private val hotelRepository: HotelRepository
) : BookmarkHotelUseCase {
    override suspend fun invoke(hotelId: String, bookmark: Boolean): Result<Unit> {
        return try {
            if (bookmark) {
                hotelRepository.addBookmark(hotelId)
            } else {
                hotelRepository.deleteBookmark(hotelId)
            }
            Result.Success(Unit)
        } catch (exception: Exception) {
            Result.Error(exception)
        }
    }

}