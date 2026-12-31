package com.example.nativeapp.data.repository

import com.example.nativeapp.data.local.FavoriteCountryEntity
import com.example.nativeapp.data.local.FavoritesDao
import com.example.nativeapp.data.model.Country
import com.example.nativeapp.data.model.CountryDetail
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

interface FavoritesRepository {
    fun observeFavorites(): Flow<List<Country>>
    fun observeIsFavorite(code: String): Flow<Boolean>
    suspend fun addFavorite(country: CountryDetail)
    suspend fun removeFavorite(code: String)
}

class FavoritesRepositoryImpl(
    private val dao: FavoritesDao
) : FavoritesRepository {

    override fun observeFavorites(): Flow<List<Country>> =
        dao.observeAll().map { entities -> entities.map { it.toDomain() } }

    override fun observeIsFavorite(code: String): Flow<Boolean> =
        dao.observeIsFavorite(code)

    override suspend fun addFavorite(country: CountryDetail) {
        dao.insert(
            FavoriteCountryEntity(
                code = country.code,
                commonName = country.commonName,
                officialName = country.officialName,
                flagUrl = country.flagUrl,
                capital = country.capital,
                language = country.languages.joinToString(", "),
                addedAt = System.currentTimeMillis()
            )
        )
    }

    override suspend fun removeFavorite(code: String) {
        dao.delete(code)
    }
}

private fun FavoriteCountryEntity.toDomain() = Country(
    code = code,
    commonName = commonName,
    officialName = officialName,
    language = language,
    flagEmoji = "",
    flagUrl = flagUrl,
    capital = capital
)
