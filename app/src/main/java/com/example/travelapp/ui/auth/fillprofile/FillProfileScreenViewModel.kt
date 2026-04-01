package com.example.travelapp.ui.auth.fillprofile

import android.net.Uri
import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.travelapp.TravelApplication
import com.example.travelapp.data.repositories.user.UserRepository
import com.example.travelapp.domain.valueobjects.Gender
import com.example.travelapp.utils.Result
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.time.LocalDate
import javax.inject.Inject

@HiltViewModel
class FillProfileScreenViewModel @Inject constructor(
    private val userRepository: UserRepository
): ViewModel() {
    private val _state = MutableStateFlow(FillProfileUiState())
    val state = _state.asStateFlow()

    fun updatePhoto(uri: Uri?) = _state.update { it.updatePhotoUri(uri) }

    fun inputFullName(name: String) = _state.update { it.inputFullName(name) }

    fun selectDateOfBirth(date: LocalDate?) = _state.update { it.selectDateOfBirth(date) }

    fun selectGender(gender: Gender) = _state.update { it.selectGender(gender) }

    fun clickDateOfBirth() = _state.update { it.updateIsDatePickerOpen(true) }

    fun dismissDatePicker() = _state.update { it.updateIsDatePickerOpen(false) }

    fun errorShown() = _state.update { it.updateIsError(false) }

    fun continueClicked() {
        viewModelScope.launch {
            _state.update{ it.updateIsLoading(true) }
            val result = updateProfile(
                fullName = state.value.fullName.trim(),
                dateOfBirth = state.value.dateOfBirth!!,
                gender = state.value.gender!!,
                photoUri = state.value.photoUri,
                updatePhotoUri = true
            )
            _state.update{ it.updateIsLoading(false) }
            when (result) {
                is Result.Success -> _state.update {  it.profileUpdated() }
                is Result.Error -> {
                    Log.d("FillProfileScreenViewModel", result.exception?.toString().toString())
                    _state.update{ it.updateIsError(true)}
                }
            }
        }
    }

    private suspend fun updateProfile(
        fullName: String?,
        dateOfBirth: LocalDate?,
        gender: Gender?,
        photoUri: Uri?,
        updatePhotoUri: Boolean
    ): Result<Unit> {
        return try {
            userRepository.updateUser(
                fullName = fullName,
                dateOfBirth = dateOfBirth,
                gender = gender
            )

            if (updatePhotoUri) {
                val downloadUri = photoUri?.let { userRepository.uploadPhoto(it) }
                userRepository.updateUserPhoto(downloadUri)
            }
            Result.Success(Unit)
        } catch (exception: Exception) {
            exception.printStackTrace()
            Result.Error(exception)
        }
    }
}

