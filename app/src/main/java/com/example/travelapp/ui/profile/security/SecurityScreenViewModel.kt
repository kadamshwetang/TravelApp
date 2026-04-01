package com.example.travelapp.ui.profile.security

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.travelapp.data.repositories.appPreferences.AppPreferencesRepository
import com.example.travelapp.data.repositories.user.UserRepository
import com.example.travelapp.utils.Result
import com.google.firebase.auth.FirebaseAuthRecentLoginRequiredException
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

sealed interface DeleteProfileResult {
    object Success : DeleteProfileResult
    object RecentLoginRequired : DeleteProfileResult
}

@HiltViewModel
class SecurityScreenViewModel @Inject constructor(
    private val userRepository: UserRepository,
    private val preferencesRepository: AppPreferencesRepository
) : ViewModel() {
    private val _state = MutableStateFlow(SecurityUiState())
    val state = _state.asStateFlow()

    init {
        collectRememberMePreference()
    }

    fun ChangePassword() = _state.update { it.updateChangePassword(true) }
    fun DeleteProfile() = handleDeleteProfile()
    fun ChangePasswordHandled() = _state.update { it.updateChangePassword(false) }
    fun ToggleRememberMe(rememberMe: Boolean) = handleToggleRememberMe(rememberMe)
    fun DismissRecentLoginRequiredDialog() = _state.update {
            it.updateIsRecentLoginRequiredDialogOpen(false)
        }
    fun SignOut() = handleSignOut()

    private fun handleSignOut() {
        viewModelScope.launch {
            _state.update { it.updateIsLoading(true) }
            signOut()
            _state.update { it.updateIsLoading(false) }
        }
    }

    private fun handleToggleRememberMe(rememberMe: Boolean) {
        viewModelScope.launch {
            updateRememberMe(rememberMe)
        }
    }

    private fun handleDeleteProfile() {
        viewModelScope.launch {
            _state.update { it.updateIsLoading(true) }
            val result = deleteProfile()
            _state.update { it.updateIsLoading(false) }
            when (result) {
                is Result.Success -> {
                    when (result.data) {
                        DeleteProfileResult.RecentLoginRequired -> _state.update {
                            it.updateIsRecentLoginRequiredDialogOpen(true)
                        }

                        DeleteProfileResult.Success -> {}
                    }
                }

                is Result.Error -> {}
            }
        }
    }

    private fun collectRememberMePreference() {
        viewModelScope.launch {
            preferencesRepository.appPreferences
                .map { it.rememberMe }
                .collect { rememberMe ->
                    _state.update { it.updateRememberMe(rememberMe) }
                }
        }
    }

    private suspend fun updateRememberMe(
        rememberMe: Boolean
    ): Result<Unit>{
        return try {
            preferencesRepository.updateRememberMe(rememberMe)
            Result.Success(Unit)
        } catch (exception: Exception) {
            Result.Error(exception)
        }    }

    private suspend fun deleteProfile(): Result<DeleteProfileResult>{
        return try {
            userRepository.deleteProfile()
            Result.Success(DeleteProfileResult.Success)
        } catch (exception: FirebaseAuthRecentLoginRequiredException) {
            Result.Success(DeleteProfileResult.RecentLoginRequired)
        } catch (exception: Exception) {
            Result.Error(exception)
        }
    }

    private suspend fun signOut() {
        try {
        userRepository.signOut()
        } catch (exception: Exception) {
            exception.printStackTrace()
        }
    }

}