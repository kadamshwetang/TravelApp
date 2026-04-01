package com.example.travelapp.ui.auth.authentication

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject

@HiltViewModel
class AuthenticationScreenViewModel @Inject constructor() : ViewModel() {
    private val _state = MutableStateFlow(AuthenticationUiState())
    val state = _state.asStateFlow()
}

