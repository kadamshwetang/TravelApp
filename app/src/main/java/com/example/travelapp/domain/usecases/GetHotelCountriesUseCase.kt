package com.example.travelapp.domain.usecases

import com.example.travelapp.data.repositories.hotel.HotelRepository
import javax.inject.Inject
import com.example.travelapp.utils.Result

interface GetHotelCountriesUseCase {
    suspend operator fun invoke(): Result<List<String>>
}

class GetHotelCountriesUseCaseImpl @Inject constructor(
    private val hotelRepository: HotelRepository
) : GetHotelCountriesUseCase {
    override suspend fun invoke(): Result<List<String>> {
        return try {
            val countries = hotelRepository.getCountries()
            Result.Success(countries)
        } catch (exception: Exception) {
            Result.Error(exception)
        }
    }
}