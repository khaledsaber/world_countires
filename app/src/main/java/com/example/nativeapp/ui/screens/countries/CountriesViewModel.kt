package com.example.nativeapp.ui.screens.countries

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.nativeapp.data.model.Country
import com.example.nativeapp.data.repository.CountryRepository
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

sealed interface CountriesUiState {
    data object Loading : CountriesUiState
    data class Success(val countries: List<Country>) : CountriesUiState
    data class Error(val message: String) : CountriesUiState
}

class CountriesViewModel(
    private val repository: CountryRepository = CountryRepository()
) : ViewModel() {

    private val _uiState = MutableStateFlow<CountriesUiState>(CountriesUiState.Loading)
    val uiState: StateFlow<CountriesUiState> = _uiState.asStateFlow()

    init {
        loadCountries()
    }

    private fun loadCountries() {
        viewModelScope.launch {

            delay(2000)
            _uiState.value = try {
                CountriesUiState.Success(repository.getCountries())
            } catch (e: Exception) {
                CountriesUiState.Error(e.message.toString())
            }
        }
    }
}
