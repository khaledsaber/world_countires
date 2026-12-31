package com.example.nativeapp.di

import androidx.room3.Room
import androidx.sqlite.driver.bundled.BundledSQLiteDriver
import com.example.nativeapp.BuildConfig
import com.example.nativeapp.data.local.AppDatabase
import com.example.nativeapp.data.remote.CountriesApi
import com.example.nativeapp.data.repository.CountryRepository
import com.example.nativeapp.data.repository.CountryRepositoryImpl
import com.example.nativeapp.data.repository.FavoritesRepository
import com.example.nativeapp.data.repository.FavoritesRepositoryImpl
import com.example.nativeapp.ui.screens.countries.CountriesViewModel
import com.example.nativeapp.ui.screens.detail.CountryDetailViewModel
import com.example.nativeapp.ui.screens.favorites.FavoritesViewModel
import com.example.nativeapp.ui.screens.splash.SplashViewModel
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import org.koin.core.module.dsl.singleOf
import org.koin.core.module.dsl.viewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.bind
import org.koin.dsl.module
import retrofit2.Retrofit
import retrofit2.converter.kotlinx.serialization.asConverterFactory

val appModule = module {

    single { Json { ignoreUnknownKeys = true } } // lazy singleton
    single {
        OkHttpClient.Builder()
            .addInterceptor { chain ->
                chain.proceed(
                    chain.request().newBuilder()
                        .header("Authorization", "Bearer ${BuildConfig.RESTCOUNTRIES_API_KEY}")
                        .build()
                )
            }
            .addInterceptor(
                HttpLoggingInterceptor().apply {
                    level = HttpLoggingInterceptor.Level.BODY
                }
            )
            .build()
    }

    single {
        Retrofit.Builder()
            .baseUrl(CountriesApi.BASE_URL)
            .client(get())
            .addConverterFactory(get<Json>().asConverterFactory("application/json".toMediaType()))
            .build()
            .create(CountriesApi::class.java)
    }

    singleOf(::CountryRepositoryImpl) bind CountryRepository::class

    viewModelOf(::CountriesViewModel)
    viewModelOf(::SplashViewModel)

    viewModel { (code: String) -> CountryDetailViewModel(code, get()) }

    single {
        Room.databaseBuilder<AppDatabase>(get(), "nativeapp.db")
            .setDriver(BundledSQLiteDriver())
            .build()
    }
    single { get<AppDatabase>().favoritesDao() }
    singleOf(::FavoritesRepositoryImpl) bind FavoritesRepository::class
    viewModelOf(::FavoritesViewModel)
}
