package com.example.travelapp.ui.auth.singin

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.travelapp.TravelApplication
import com.example.travelapp.data.repositories.appPreferences.AppPreferencesRepository
import com.example.travelapp.data.repositories.user.UserRepository
import com.example.travelapp.ui.auth.fillprofile.FillProfileScreenViewModel
import com.example.travelapp.utils.Result
import com.example.travelapp.utils.isValidEmail
import com.google.firebase.auth.FirebaseAuthInvalidCredentialsException
import com.google.firebase.auth.FirebaseAuthInvalidUserException
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

sealed interface SignInWithEmailAndPasswordResult {
    object EmailNotValid : SignInWithEmailAndPasswordResult
    object UserNotFound : SignInWithEmailAndPasswordResult
    object WrongPassword : SignInWithEmailAndPasswordResult
    object SignedIn : SignInWithEmailAndPasswordResult

}

@HiltViewModel
class SignInViewModel @Inject constructor(
    private val userRepository: UserRepository,
    private val appPreferencesRepository: AppPreferencesRepository,
) : ViewModel() {

    private val _state = MutableStateFlow(SignInUiState())
    val state = _state.asStateFlow()

    fun InputEmail(email: String) = _state.update { it.inputEmail(email) }
    fun InputPassword(password: String) = _state.update { it.inputPassword(password) }
    fun CheckRememberMe() = _state.update { it.checkRememberMe() }
    fun SignIn() = handleSignIn()
    fun SignInErrorShown() = _state.update { it.signInErrorShown() }
    fun WrongPasswordErrorShown() = _state.update { it.updateWrongPassword(false) }
    fun UserNotFoundErrorShown() = _state.update { it.updateUserNotFound(false) }

    private fun handleSignIn() {
        viewModelScope.launch {
            _state.update { it.updateIsLoading(true) }
            val result = signInWithEmailAndPassword(
                email = state.value.email.trim(),
                password = state.value.password.trim(),
                rememberMe = state.value.rememberMe
            )
            _state.update { it.updateIsLoading(false) }

            when (result) {
                is Result.Success -> {
                    when (result.data) {
                        SignInWithEmailAndPasswordResult.EmailNotValid -> _state.update {
                            it.emailIsNotValid()
                        }

                        SignInWithEmailAndPasswordResult.WrongPassword -> _state.update {
                            it.updateWrongPassword(true)
                        }

                        SignInWithEmailAndPasswordResult.SignedIn -> _state.update {
                            it.signedIn()
                        }

                        SignInWithEmailAndPasswordResult.UserNotFound -> _state.update {
                            it.updateUserNotFound(true)
                        }
                    }
                }

                is Result.Error -> {
                    result.exception?.printStackTrace()
                    _state.update { it.signInError() }
                }
            }
        }
    }


    private suspend fun signInWithEmailAndPassword(
        email: String,
        password: String,
        rememberMe: Boolean
    ): Result<SignInWithEmailAndPasswordResult>{
        if (!isValidEmail(email)) return Result.Success(SignInWithEmailAndPasswordResult.EmailNotValid)

        return try {
            userRepository.signInWithEmailAndPassword(email, password)
            appPreferencesRepository.updateRememberMe(rememberMe)
            Result.Success(SignInWithEmailAndPasswordResult.SignedIn)
        } catch (exception: FirebaseAuthInvalidCredentialsException) {
            if (exception.errorCode == "ERROR_WRONG_PASSWORD") {
                 Result.Success(SignInWithEmailAndPasswordResult.WrongPassword)
            } else {
                throw exception
            }
        } catch (exception: FirebaseAuthInvalidUserException) {
            Result.Success(SignInWithEmailAndPasswordResult.UserNotFound)
        } catch (exception: Exception) {
            Result.Error(exception)
        }
    }
}