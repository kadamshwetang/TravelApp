package com.example.travelapp.ui.home.recentlybooked

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.travelapp.data.repositories.hotel.HotelRepository
import com.example.travelapp.domain.entities.HotelSummary
import com.example.travelapp.designsystem.components.HotelDisplayMode
import com.example.travelapp.utils.Result
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class RecentlyBookedScreenViewModel @Inject constructor(
    private val hotelRepository: HotelRepository,
) : ViewModel() {
    private val _state = MutableStateFlow(RecentlyBookedUiState())
    val state = _state.asStateFlow()

    init {
        collectRecentlyBookedHotels()
    }

    private fun collectRecentlyBookedHotels() {
        viewModelScope.launch {
            _state.update { it.updateIsLoading(true) }
            getRecentlyBookedHotels(limited = false)
                .collect { result ->
                    _state.update { it.updateIsLoading(false) }
                    when (result) {
                        is Result.Error -> _state.update { it.updateHotels(emptyList()) }
                        is Result.Success -> _state.update { it.updateHotels(result.data) }
                    }
                }
        }
    }

    fun BookmarkHotel( hotelId: String, isBookmarked: Boolean ) = handleBookmarkHotel( hotelId, isBookmarked )

    fun ChangeViewMode( hotelDisplayMode : HotelDisplayMode) = _state.update { it.updateDisplayMode(hotelDisplayMode) }

    private fun handleBookmarkHotel(hotelId: String, bookmarked: Boolean) {
        viewModelScope.launch {
            bookmarkHotel(hotelId = hotelId, bookmark = !bookmarked)
        }
    }

    suspend fun bookmarkHotel(hotelId: String, bookmark: Boolean): Result<Unit> {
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

    suspend fun getRecentlyBookedHotels(limited: Boolean):
            Flow<Result<List<HotelSummary>>> {
        return try {
            val bookedHotelIds = listOf(
                "b4376320-a671-4752-9cf1-35be0a7b6a48",
                "fa8982e3-5c62-4df0-95ad-cc465919937a",
                "f3fb59fb-6940-4390-8e77-505757bfcbca",
                "eee4a28b-28c7-47d3-a62e-6e9c2b1f66e8",
                "560bca39-f9b9-468c-a7dc-5e63ad6dee9b",
                "36cdb039-62e9-41bd-bd08-9130198c3c3d",
                "4795b64c-35fd-44b2-913b-af15422fbb4f",
            )

            var hotels = hotelRepository.getHotelsByIds(bookedHotelIds)
            if (limited) hotels = hotels.take(5)

            val bookmarksFlow = hotelRepository.observeBookmarkedHotelIds()
            combine(bookmarksFlow, flowOf(hotels)) { bookmarks, _ ->
                val hotelSummaries = hotels.map { hotel ->
                    HotelSummary(
                        hotel = hotel,
                        isBookmarked = hotel.id in bookmarks
                    )
                }
                Result.Success(hotelSummaries)
            }
        } catch (exception: Exception) {
            flowOf(Result.Error(exception))
        }
    }
}