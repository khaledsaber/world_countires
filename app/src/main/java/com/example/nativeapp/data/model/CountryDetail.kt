package com.example.nativeapp.data.model

data class CountryDetail(
    val code: String,
    val commonName: String,
    val officialName: String,
    val capital: String,
    val flagUrl: String,
    val flagEmoji: String,
    val region: String,
    val subregion: String,
    val population: Long,
    val areaKm: Double,
    val languages: List<String>,
    val currencies: List<String>,
    val continents: List<String>,
    val timezones: List<String>,
    val mapUrl: String
)
