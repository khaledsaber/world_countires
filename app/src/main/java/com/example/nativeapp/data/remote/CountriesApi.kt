package com.example.nativeapp.data.remote

import retrofit2.http.GET
import retrofit2.http.Query

interface CountriesApi {

    @GET("countries/v5")
    suspend fun getCountries(
        @Query("limit") limit: Int = 100,
        @Query("offset") offset: Int = 0,
        @Query("response_fields") fields: String = "names,capitals,languages,flag"
    ): CountriesResponse

    companion object {
        const val BASE_URL = "https://api.restcountries.com/"
        const val PAGE_SIZE = 100
    }
}
