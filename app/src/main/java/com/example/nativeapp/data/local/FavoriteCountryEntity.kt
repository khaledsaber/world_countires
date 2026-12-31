package com.example.nativeapp.data.local
import androidx.room3.Entity
import androidx.room3.PrimaryKey


@Entity(tableName = "favorites")
data class FavoriteCountryEntity(
    @PrimaryKey val code: String,     // alpha_2 — same key the API uses
    val commonName: String,
    val officialName: String,
    val flagUrl: String,
    val capital: String,
    val language: String,
    val addedAt: Long
)