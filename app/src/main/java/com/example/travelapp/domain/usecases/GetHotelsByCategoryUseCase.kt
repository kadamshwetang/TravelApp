package com.example.travelapp.domain.usecases

import com.example.travelapp.domain.valueobjects.HotelCategory
import com.example.travelapp.data.repositories.hotel.HotelRepository
import com.example.travelapp.domain.entities.HotelSummary
import com.example.travelapp.utils.Result
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flowOf
import javax.inject.Inject

interface GetHotelsByCategoryUseCase {
    suspend operator fun invoke(category: HotelCategory): Flow<Result<List<HotelSummary>>>
}


class GetHotelsByCategoryUseCaseImpl @Inject constructor(
    private val hotelRepository: HotelRepository
) : GetHotelsByCategoryUseCase {
    override suspend fun invoke(category: HotelCategory): Flow<Result<List<HotelSummary>>> {
        return try {
            val bookmarkedFlow = hotelRepository.observeBookmarkedHotelIds()
            val hotelsFlow = flowOf(hotelRepository.getHotelsByCategories(listOf(category), 5))

            combine(hotelsFlow, bookmarkedFlow) { hotels, bookmarkedHotelIds ->
                val hotelSummaries = hotels.map { hotel ->
                    HotelSummary(
                        hotel = hotel,
                        isBookmarked = hotel.id in bookmarkedHotelIds
                    )
                }

                Result.Success(hotelSummaries)
            }
        } catch (exception: Exception) {
            flowOf(Result.Error(exception))
        }
    }
}