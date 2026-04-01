package com.example.travelapp.ui.auth.signup

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.travelapp.TravelApplication
import com.example.travelapp.data.repositories.appPreferences.AppPreferencesRepository
import com.example.travelapp.data.repositories.user.UserRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import com.example.travelapp.utils.Result
import com.example.travelapp.utils.isValidEmail
import com.example.travelapp.utils.isValidPassword
import com.google.firebase.auth.FirebaseAuthUserCollisionException
import com.google.firebase.auth.GoogleAuthProvider
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

sealed interface SignUpResult {
    object UserCreated : SignUpResult
    object EmailAlreadyInUse : SignUpResult
    object EmailNotValid : SignUpResult
    object PasswordNotValid : SignUpResult
}

@HiltViewModel
class SignUpScreenViewModel @Inject constructor(
    private val userRepository: UserRepository,
    private val appPreferencesRepository: AppPreferencesRepository,
) : ViewModel() {
    private val _state = MutableStateFlow(SignUpUiState())
    val state = _state.asStateFlow()

    fun InputEmail(email: String) = _state.update { it.inputEmail(email) }
    fun InputPassword(password: String) = _state.update { it.inputPassword(password) }
    fun CheckRememberMe() = _state.update { it.checkRememberMe() }
    fun SignUp() = handleSignUp()
    fun CloseAccountAlreadyExistDialog() = _state.update {
            it.updateEmailAlreadyInUseDialogOpen(false)
        }
    fun SignInErrorShown() = _state.update { it.signInErrorShown() }

    private fun handleSignUp() {
        viewModelScope.launch {
            _state.update { it.updateIsLoading(true) }

            val result = signUpWithEmailAndPassword(
                email = state.value.email.trim(),
                password = state.value.password.trim(),
                rememberMe = state.value.rememberMe
            )

            _state.update { it.updateIsLoading(false) }

            when (result) {
                is Result.Success -> {
                    when (result.data) {
                        SignUpResult.EmailNotValid -> _state.update { it.emailIsNotValid() }
                        SignUpResult.PasswordNotValid -> _state.update { it.passwordIsNotValid() }
                        SignUpResult.EmailAlreadyInUse -> _state.update {
                            it.updateEmailAlreadyInUseDialogOpen(true)
                        }

                        SignUpResult.UserCreated -> _state.update { it.userCreated() }
                    }
                }

                is Result.Error -> {
                    result.exception?.printStackTrace()
                    _state.update { it.signInError() }
                }
            }
        }
    }


    private suspend fun signUpWithEmailAndPassword(
        email: String,
        password: String,
        rememberMe: Boolean
    ): Result<SignUpResult>{
        if (!isValidEmail(email.trim())) return Result.Success(SignUpResult.EmailNotValid)
        if (!isValidPassword(password)) return Result.Success(SignUpResult.PasswordNotValid)

        return try {
            userRepository.createUserWithEmailAndPassword(email, password)
            userRepository.setNameAndEmailFromCurrentUser()
            appPreferencesRepository.updateRememberMe(rememberMe)
            Result.Success(SignUpResult.UserCreated)
        } catch (exception: FirebaseAuthUserCollisionException) {
            Result.Success(mapAuthExceptionToSignUpResult(exception = exception, email = email))
        } catch (exception: Exception) {
            Result.Error(exception)
        }
    }

    private suspend fun mapAuthExceptionToSignUpResult(exception: Exception, email: String) = when (exception) {
            is FirebaseAuthUserCollisionException -> mapAuthCollisionOrRethrow(email, exception)
            else -> throw exception
    }

    private suspend fun mapAuthCollisionOrRethrow(
        email: String,
        exception: FirebaseAuthUserCollisionException
    ) = when (exception.errorCode) {
        "ERROR_EMAIL_ALREADY_IN_USE" -> {
            SignUpResult.EmailAlreadyInUse
        }

        else -> throw exception
    }
}