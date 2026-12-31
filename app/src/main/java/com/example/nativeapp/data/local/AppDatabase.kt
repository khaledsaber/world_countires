package com.example.nativeapp.data.local

import androidx.room3.Database
import androidx.room3.RoomDatabase

@Database(
    entities = [FavoriteCountryEntity::class],
    version = 1,
    exportSchema = false
)
abstract class  AppDatabase : RoomDatabase() {
    abstract fun favoritesDao(): FavoritesDao

}