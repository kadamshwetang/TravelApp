package com.example.travelapp.ui.hoteldetails.gallery

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.createSavedStateHandle
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.travelapp.TravelApplication
import com.example.travelapp.data.repositories.hotel.HotelRepository
import com.example.travelapp.utils.Result
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class GalleryScreenViewModel @Inject constructor (
    savedStateHandle: SavedStateHandle,
    private val hotelRepository: HotelRepository
) : ViewModel() {
    private val hotelId: String = checkNotNull(savedStateHandle[GalleryNavigation.ARGUMENT])
    private val _state = MutableStateFlow(GalleryUiState())
    val state = _state.asStateFlow()

    init {
        getImageUrls()
    }


    fun OpenImage(url: String) = _state.update { it.updateOpenImageUrl(url) }
    fun CloseImage() = _state.update { it.updateOpenImageUrl(null) }

    private fun getImageUrls() {
        viewModelScope.launch {
            _state.update { it.updateIsLoading(true) }
            val result = getHotelImages(hotelId)
            _state.update { it.updateIsLoading(false) }
            when (result) {
                is Result.Error -> TODO()
                is Result.Success -> _state.update { it.updateImageUrls(result.data) }
            }
        }
    }

    private suspend fun getHotelImages(hotelId: String): Result<List<String>> {
        return try {
            val imageUrls = hotelRepository.getHotelImages(hotelId)
            Result.Success(imageUrls)
        } catch (exception: Exception) {
            Result.Error(exception)
        }
    }
}