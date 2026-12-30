package com.example.nativeapp.data.model

data class Country(
    val code: String,
    val commonName: String,
    val officialName: String,
    val language: String,
    val flagEmoji: String,
    val flagUrl: String = "",
    val capital: String
)
