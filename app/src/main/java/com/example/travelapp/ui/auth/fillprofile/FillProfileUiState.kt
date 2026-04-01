package com.example.travelapp.ui.auth.fillprofile

import android.net.Uri
import com.example.travelapp.domain.valueobjects.Gender
import java.time.LocalDate

data class FillProfileUiState(
    val photoUri: Uri? = null,
    val fullName: String = "",
    val dateOfBirth: LocalDate? = null,
    val gender: Gender? = null,
    val isDatePickerOpen: Boolean = false,
    val isEditPhotoDialogOpen: Boolean = false,
    val isLoading: Boolean = false,
    val profileUpdated: Boolean = false,
    val isError: Boolean = false
) {
    val isContinueButtonEnabled
        get() = fullName.isNotBlank() && dateOfBirth != null && gender != null
}

fun FillProfileUiState.inputFullName(value: String): FillProfileUiState =
    this.copy(fullName = value)

fun FillProfileUiState.updatePhotoUri(value: Uri?): FillProfileUiState =
    this.copy(photoUri = value)

fun FillProfileUiState.selectGender(value: Gender): FillProfileUiState =
    this.copy(gender = value)

fun FillProfileUiState.updateIsLoading(value: Boolean): FillProfileUiState =
    this.copy(isLoading = value)

fun FillProfileUiState.selectDateOfBirth(value: LocalDate?): FillProfileUiState =
    this.copy(dateOfBirth = value, isDatePickerOpen = false)

fun FillProfileUiState.updateIsDatePickerOpen(value: Boolean): FillProfileUiState =
    this.copy(isDatePickerOpen = value)

fun FillProfileUiState.profileUpdated(): FillProfileUiState =
    this.copy(profileUpdated = true)

fun FillProfileUiState.updateIsError(value: Boolean): FillProfileUiState =
    this.copy(isError = value)