package com.example.nativeapp.data.repository

import com.example.nativeapp.data.model.Country
import com.example.nativeapp.data.remote.CountriesApi
import com.example.nativeapp.data.remote.toDomain

interface CountryRepository {
    suspend fun getCountries(): List<Country>
}

class CountryRepositoryImpl(
    private val api: CountriesApi
) : CountryRepository {

    override suspend fun getCountries(): List<Country> {
        val countries = mutableListOf<Country>()
        var offset = 0
        var pages = 0
        // Free plan caps limit at 100, so page through until a short page comes back
        do {
            val page = api.getCountries(limit = CountriesApi.PAGE_SIZE, offset = offset)
                .data.objects
            countries += page.map { it.toDomain() }
            offset += CountriesApi.PAGE_SIZE
            pages++
        } while (page.size == CountriesApi.PAGE_SIZE && pages < MAX_PAGES)
        return countries.sortedBy { it.commonName }
    }

    private companion object {
        const val MAX_PAGES = 5
    }
}
