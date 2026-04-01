package com.example.travelapp.domain.usecases

import com.example.travelapp.domain.entities.BookedHotel
import com.example.travelapp.data.repositories.hotel.HotelRepository
import com.example.travelapp.domain.entities.SearchQuery
import com.example.travelapp.utils.Result
import com.example.travelapp.utils.asResult
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

interface GetBookedHotelsUseCase {
    operator fun invoke(): Flow<Result<List<BookedHotel>>>
}

class GetBookedHotelsUseCaseImpl @Inject constructor (
    private val hotelRepository: HotelRepository
) : GetBookedHotelsUseCase {
    override fun invoke(): Flow<Result<List<BookedHotel>>> {
        return hotelRepository.getBookedHotels().asResult()
    }
}