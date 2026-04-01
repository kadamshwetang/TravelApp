package com.example.travelapp.ui.profile.edit

import android.net.Uri
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.travelapp.data.repositories.user.UserRepository
import com.example.travelapp.domain.entities.User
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
class EditProfileScreenViewModel @Inject constructor (
    private val userRepository: UserRepository
) : ViewModel() {

    private val _state = MutableStateFlow(EditProfileUiState())
    val state = _state.asStateFlow()

    init {
        viewModelScope.launch {
            _state.update { it.updateIsLoading(true) }
            val result = getUser()
            _state.update { it.updateIsLoading(false) }
            when (result) {
                is Result.Success -> _state.update {
                    it.updateUser(
                        result.data.fullName,
                        result.data.dateOfBirth,
                        result.data.gender
                    )
                }

                is Result.Error -> {}
            }
        }
    }

    fun Update() = handleUpdate()
    fun ErrorShown() = _state.update { it.updateIsError(false) }
    fun InputFullName(name: String) = _state.update { it.updateFullName(name) }
    fun UpdateDateOfBirth(date: LocalDate?) = _state.update { it.updateDateOfBirth(date) }
    fun UpdateGender(gender: Gender) = _state.update { it.updateGender(gender) }

    private fun handleUpdate() {
        viewModelScope.launch {
            _state.update { it.updateIsLoading(true) }
            val result = updateProfile(
                fullName = state.value.fullName,
                dateOfBirth = state.value.dateOfBirth,
                gender = state.value.gender,
                updatePhotoUri = false
            )
            _state.update { it.updateIsLoading(false) }
            when (result) {
                is Result.Success -> _state.update { it.updateIsProfileUpdated(true) }
                is Result.Error -> _state.update { it.updateIsError(true) }
            }
        }
    }

    private suspend fun updateProfile(
        fullName: String?,
        dateOfBirth: LocalDate?,
        gender: Gender?,
        photoUri: Uri?  = null,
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

    private suspend fun getUser():Result<User> {
        return try {
           Result.Success(userRepository.getUser())
        } catch (exception: Exception) {
           Result.Error(exception)
        }
    }
}
