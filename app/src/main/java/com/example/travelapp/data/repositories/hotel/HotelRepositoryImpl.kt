package com.example.travelapp.data.repositories.hotel

import com.example.travelapp.data.database.hotel.BookingDocument
import com.example.travelapp.data.database.hotel.HotelDatabaseService
import com.example.travelapp.data.repositories.user.UserRepository
import com.example.travelapp.domain.entities.BookedHotel
import com.example.travelapp.domain.entities.Hotel
import com.example.travelapp.domain.entities.HotelDetails
import com.example.travelapp.domain.valueobjects.BookingStatus
import com.example.travelapp.domain.valueobjects.HotelCategory
import com.example.travelapp.domain.valueobjects.HotelSearchFilter
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.mapLatest
import javax.inject.Inject

class HotelRepositoryImpl @Inject constructor(
    private val hotelService: HotelService,
    private val hotelDatabase: HotelDatabaseService,
    private val userRepository: UserRepository
): HotelRepository {

    private val uid: String
        get() = userRepository.currentUser!!.uid
    //Todo("Handle currentUser null")

    override suspend fun getHotelsByIds(ids: List<String>): List<Hotel> {
        return hotelService.getHotelsByIds(ids)
    }

    override suspend fun getHotelsByCategories(
        categories: List<HotelCategory>,
        limit: Int
    ): List<Hotel> {
        return hotelService.searchHotels(categories).take(limit)
    }

    override suspend fun searchHotelsWithFilter(
        query: String,
        categories: List<HotelCategory>,
        filter: HotelSearchFilter
    ): List<Hotel> {
        return hotelService.searchHotelsWithFilter(query, categories, filter)
    }

    @OptIn(ExperimentalCoroutinesApi::class)
    override fun getBookedHotels(): Flow<List<BookedHotel>> {
        return hotelDatabase
            .getBookingDocuments(uid)
            .mapLatest{ documents ->
                val ids = documents.map { it.hotelId }
                val hotels = hotelService.getHotelsByIds(ids)
                hotels.map { hotel ->
                    BookedHotel(
                        hotel = hotel,
                        status = documents.find { it.hotelId == hotel.id }!!.status
                    )
                }
            }
    }

    override suspend fun addBookmark(hotelId: String) {
        hotelDatabase.addBookmark(uid, hotelId)
    }

    override suspend fun deleteBookmark(hotelId: String) {
        hotelDatabase.deleteBookmark(uid, hotelId)
    }

    override suspend fun addToBooked(hotelId: String) {
        val bookingDocument = BookingDocument(
            hotelId = hotelId,
            status = BookingStatus.ONGOING
        )
        hotelDatabase.addToBooked(uid,bookingDocument)
    }

    override suspend fun deleteFromBooked(hotelId: String) {
     //Todo("Something")
    }

    override fun observeBookmarkedHotelIds(): Flow<List<String>> {
        return hotelDatabase.observeBookmarkedHotelIds(uid)
    }

    override suspend fun getCountries(): List<String> {
        return hotelService.getCountries()
    }

    override suspend fun getHotelDetails(hotelId: String): HotelDetails {
        return hotelService.getHotelDetails(hotelId)
    }

    override suspend fun getHotelImages(hotelId: String): List<String> {
        return hotelService.getHotelDetails(hotelId).photoUrls
    }

    override suspend fun updateBookingStatus(
        hotelId: String,
        status: BookingStatus
    ) {
        return hotelDatabase.updateBookedHotelStatus(uid, hotelId, status)
    }
}