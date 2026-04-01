package com.example.travelapp.ui.profile

import android.net.Uri
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.travelapp.data.repositories.user.UserRepository
import com.example.travelapp.domain.entities.User
import com.example.travelapp.utils.Result
import com.example.travelapp.utils.asResult
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ProfileScreenViewModel @Inject constructor (
    private val userRepository: UserRepository
) : ViewModel() {
    private val _state = MutableStateFlow(ProfileScreenUiState())
    val state = _state.asStateFlow()

    init {
        collectUserPhoto()
        collectUserInfo()
    }


    fun Logout() = handleSignOut()
    fun UpdatePhoto(uri: Uri?) = handleUpdatePhoto(uri)

    private fun handleUpdatePhoto(uri: Uri?) {
        viewModelScope.launch {
            _state.update { it.updateIsPhotoUploading(true) }
            userRepository.updateUserPhoto(uri)
            _state.update { it.updateIsPhotoUploading(false) }
        }
    }

    private fun handleSignOut() {
        viewModelScope.launch {
            signOut()
        }
    }

    private fun collectUserInfo() {
        viewModelScope.launch {
            _state.update { it.updateIsUserLoading(true) }
            observeUser()
                .collect { result ->
                    _state.update { it.updateIsUserLoading(false) }
                    when (result) {
                        is Result.Success -> _state.update {
                            it.updateProfile(
                                name = result.data.fullName,
                                email = result.data.email ?: ""
                            )
                        }

                        is Result.Error -> {
                            result.exception?.printStackTrace()
                        }
                    }
                }


        }
    }

    private fun collectUserPhoto() {
        viewModelScope.launch {
            getUserPhoto().collect { result ->
                when (result) {
                    is Result.Success -> _state.update { it.updatePhotoUri(result.data) }
                    is Result.Error -> {
                        result.exception?.printStackTrace()
                    }
                }
            }
        }
    }

    private suspend fun getUserPhoto(): Flow<Result<Uri?>> {
        return userRepository.observeUserPhoto().asResult()
    }

    private suspend fun observeUser(): Flow<Result<User>>{
        return userRepository.observeUser().asResult()
    }


    private suspend fun signOut(){
        try {
            userRepository.signOut()
        } catch (exception: Exception) {
            exception.printStackTrace()
        }
    }
}