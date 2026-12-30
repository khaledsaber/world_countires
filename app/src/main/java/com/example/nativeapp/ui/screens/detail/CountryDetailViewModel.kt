package com.example.nativeapp.ui.screens.detail

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.nativeapp.data.model.CountryDetail
import com.example.nativeapp.data.repository.CountryRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

sealed interface CountryDetailUiState {
    data object Loading : CountryDetailUiState
    data class Success(val country: CountryDetail) : CountryDetailUiState
    data class Error(val message: String) : CountryDetailUiState
}

class CountryDetailViewModel(
    private val code: String,
    private val repository: CountryRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow<CountryDetailUiState>(CountryDetailUiState.Loading)
    val uiState: StateFlow<CountryDetailUiState> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            _uiState.value = try {
                CountryDetailUiState.Success(repository.getCountry(code))
            } catch (e: Exception) {
                CountryDetailUiState.Error(e.message ?: "Unknown error")
            }
        }
    }
}
