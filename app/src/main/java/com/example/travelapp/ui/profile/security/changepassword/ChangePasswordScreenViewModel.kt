package com.example.travelapp.ui.profile.security.changepassword

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.travelapp.TravelApplication
import com.example.travelapp.data.repositories.user.UserRepository
import com.example.travelapp.utils.Result
import com.google.firebase.auth.FirebaseAuthInvalidCredentialsException
import com.google.firebase.auth.FirebaseAuthRecentLoginRequiredException
import com.google.firebase.auth.FirebaseAuthWeakPasswordException
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import okhttp3.Call
import javax.inject.Inject

sealed interface ChangePasswordResult {
    object WrongPassword : ChangePasswordResult
    object RecentLoginRequired : ChangePasswordResult
    object WeakPassword : ChangePasswordResult
    object Success : ChangePasswordResult
}

@HiltViewModel
class ChangePasswordScreenViewModel @Inject constructor(
    private val userRepository: UserRepository
) : ViewModel() {

    private val _state = MutableStateFlow(ChangePasswordUiState())
    val state = _state.asStateFlow()


    fun Change() = handleChange()
    fun InputCurrentPassword(password: String) = _state.update {
        it.updateCurrentPassword(password)
    }

    fun InputNewPassword(password: String) = _state.update {
        it.updateNewPassword(password)
    }

    fun ErrorShown() = _state.update { it.updateIsError(false) }
    fun RecentLoginRequiredDialogDismissed() = _state.update {
        it.updateIsRecentLoginRequiredDialogOpen(false)
    }

    fun SignOut() = handleSignOut()

    private fun handleSignOut() {
        viewModelScope.launch {
            signOut()
        }
    }


    private fun handleChange() {
        viewModelScope.launch {
            _state.update { it.updateIsLoading(true) }
            val result = changePassword(
                currentPassword = state.value.currentPassword,
                newPassword = state.value.newPassword
            )
            _state.update { it.updateIsLoading(false) }
            when (result) {
                is Result.Success -> {
                    when (result.data) {
                        ChangePasswordResult.RecentLoginRequired -> _state.update {
                            it.updateIsRecentLoginRequiredDialogOpen(true)
                        }

                        ChangePasswordResult.Success -> _state.update { it.updateIsChanged(true) }
                        ChangePasswordResult.WeakPassword -> _state.update {
                            it.updateIsWeakPassword(true)
                        }

                        ChangePasswordResult.WrongPassword -> _state.update {
                            it.updateIsWrongPassword(true)
                        }
                    }
                }

                is Result.Error -> _state.update { it.updateIsError(true) }
            }
        }
    }

    private suspend fun changePassword(
        currentPassword: String,
        newPassword: String
    ): Result<ChangePasswordResult> {
        return try {
            userRepository.updatePassword(currentPassword, newPassword)
            Result.Success(ChangePasswordResult.Success)
        } catch (exception: FirebaseAuthRecentLoginRequiredException) {
            Result.Success(ChangePasswordResult.RecentLoginRequired)
        } catch (exception: FirebaseAuthInvalidCredentialsException) {
            Result.Success(ChangePasswordResult.WrongPassword)
        } catch (exception: FirebaseAuthWeakPasswordException) {
            Result.Success(ChangePasswordResult.WeakPassword)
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