package com.example.nativeapp.data.remote

import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface CountriesApi {

    @GET("countries/v5")
    suspend fun getCountries(
        @Query("limit") limit: Int = 100,
        @Query("offset") offset: Int = 0,
        @Query("response_fields") fields: String = "names,codes.alpha_2,capitals,languages,flag"
    ): CountriesResponse

    @GET("countries/v5/codes.alpha_2/{code}")
    suspend fun getCountryByCode(
        @Path("code") code: String,
        @Query("response_fields") fields: String =
            "names,codes.alpha_2,capitals,languages,flag,region,subregion,population,area,currencies,continents,timezones,links"
    ): CountriesResponse

    companion object {
        const val BASE_URL = "https://api.restcountries.com/"

    }
}
