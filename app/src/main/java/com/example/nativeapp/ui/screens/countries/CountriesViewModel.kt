package com.example.nativeapp.ui.screens.countries

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.nativeapp.data.model.Country
import com.example.nativeapp.data.repository.CountryRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

sealed interface CountriesUiState {
    data object Loading : CountriesUiState

    data class Success(
        val countries: List<Country>,
        val isLoadingMore: Boolean = false,
        val endReached: Boolean = false,
        val loadMoreError: String? = null
    ) : CountriesUiState

    data class Error(val message: String) : CountriesUiState
}

class CountriesViewModel(
    private val repository: CountryRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow<CountriesUiState>(CountriesUiState.Loading)
    val uiState: StateFlow<CountriesUiState> = _uiState.asStateFlow()

    private var offset = 0

    init {
        loadNextPage()
    }

    fun loadNextPage() {
        val current = _uiState.value
        val canLoad = when (current) {
            is CountriesUiState.Loading -> true
            is CountriesUiState.Success ->
                !current.endReached && !current.isLoadingMore && current.loadMoreError == null
            is CountriesUiState.Error -> false
        }
        if (!canLoad) return

        viewModelScope.launch {
            (current as? CountriesUiState.Success)?.let {
                _uiState.value = it.copy(isLoadingMore = true)
            }
            try {
                val page = repository.getCountriesPage(limit = PAGE_SIZE, offset = offset)
                offset += page.countries.size
                _uiState.update { state ->
                    val existing = (state as? CountriesUiState.Success)?.countries.orEmpty()
                    val merged = (existing + page.countries).sortedBy { it.commonName }
                    CountriesUiState.Success(
                        countries = merged,
                        endReached = page.countries.isEmpty() || merged.size >= page.total
                    )
                }
            } catch (e: Exception) {
                _uiState.update { state ->
                    if (state is CountriesUiState.Success) {
                        state.copy(isLoadingMore = false, loadMoreError = e.message)
                    } else {
                        CountriesUiState.Error(e.message ?: "Unknown error")
                    }
                }
            }
        }
    }

    fun retryLoadMore() {
        _uiState.update { state ->
            (state as? CountriesUiState.Success)?.copy(loadMoreError = null) ?: state
        }
        loadNextPage()
    }

    companion object {
        const val PAGE_SIZE = 25
    }
}
