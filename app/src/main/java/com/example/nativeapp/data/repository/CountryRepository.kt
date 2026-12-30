package com.example.nativeapp.data.repository

import com.example.nativeapp.data.model.Country
import com.example.nativeapp.data.model.CountryDetail
import com.example.nativeapp.data.remote.CountriesApi
import com.example.nativeapp.data.remote.toDetail
import com.example.nativeapp.data.remote.toDomain

data class CountriesPage(
    val countries: List<Country>,
    val total: Int
)

interface CountryRepository {
    suspend fun getCountriesPage(limit: Int, offset: Int): CountriesPage
    suspend fun getCountry(code: String): CountryDetail
}

class CountryRepositoryImpl(
    private val api: CountriesApi
) : CountryRepository {

    override suspend fun getCountriesPage(limit: Int, offset: Int): CountriesPage {
        val payload = api.getCountries(limit = limit, offset = offset).data
        return CountriesPage(
            countries = payload.objects.map { it.toDomain() },
            total = payload.meta.total
        )
    }

    override suspend fun getCountry(code: String): CountryDetail =
      api.getCountryByCode(code).data.objects.first().toDetail()

}
