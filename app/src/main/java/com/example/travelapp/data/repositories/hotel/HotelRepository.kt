package com.example.travelapp.data.repositories.hotel

import com.example.travelapp.domain.entities.BookedHotel
import com.example.travelapp.domain.entities.Hotel
import com.example.travelapp.domain.entities.HotelDetails
import com.example.travelapp.domain.valueobjects.BookingStatus
import com.example.travelapp.domain.valueobjects.HotelCategory
import com.example.travelapp.domain.valueobjects.HotelSearchFilter
import kotlinx.coroutines.flow.Flow

interface HotelRepository {
    suspend fun getHotelsByIds(ids: List<String>): List<Hotel>
    suspend fun getHotelsByCategories(
        categories: List<HotelCategory>,
        limit: Int = Int.MAX_VALUE
    ): List<Hotel>

    suspend fun searchHotelsWithFilter(
        query: String,
        categories: List<HotelCategory>,
        filter: HotelSearchFilter
    ): List<Hotel>


    fun getBookedHotels(): Flow<List<BookedHotel>>
    suspend fun addBookmark(hotelId: String)
    suspend fun deleteBookmark(hotelId: String)
    suspend fun addToBooked(hotelId: String)
    suspend fun deleteFromBooked(hotelId: String)
    fun observeBookmarkedHotelIds(): Flow<List<String>>
    suspend fun getCountries(): List<String>
    suspend fun getHotelDetails(hotelId: String): HotelDetails
    suspend fun getHotelImages(hotelId: String): List<String>
    suspend fun updateBookingStatus(hotelId: String, status: BookingStatus)
}