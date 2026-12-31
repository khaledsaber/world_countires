package com.example.nativeapp.data.local

import androidx.room3.Dao
import androidx.room3.Delete
import androidx.room3.Insert
import androidx.room3.OnConflictStrategy
import androidx.room3.Query
import kotlinx.coroutines.flow.Flow


@Dao
interface FavoritesDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(country: FavoriteCountryEntity)

    @Query("DELETE FROM favorites WHERE code = :code")
    suspend fun delete(code: String)

    @Query("SELECT * FROM favorites ORDER BY commonName")
    fun observeAll(): Flow<List<FavoriteCountryEntity>>

    @Query("SELECT EXISTS(SELECT 1 FROM favorites WHERE code = :code)")
    fun observeIsFavorite(code: String): Flow<Boolean>

}