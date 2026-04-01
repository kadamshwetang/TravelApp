package com.example.travelapp.data.repositories.hotel

import com.example.travelapp.R
import com.example.travelapp.domain.valueobjects.HotelSearchFilter.HotelSearchSort
import com.example.travelapp.domain.entities.Hotel
import com.example.travelapp.domain.entities.HotelDetails
import com.example.travelapp.domain.valueobjects.HotelCategory
import com.example.travelapp.domain.valueobjects.HotelSearchFilter

interface HotelService {
    suspend fun searchHotels(categories: List<HotelCategory>): List<Hotel>
    suspend fun getHotelsByIds(ids: List<String>): List<Hotel>
    suspend fun getHotelDetails(hotelId: String): HotelDetails
    suspend fun searchHotelsWithFilter(
        query: String,
        categories: List<HotelCategory>,
        filter: HotelSearchFilter
    ): List<Hotel>

    suspend fun getCountries(): List<String>
}
