package com.example.jetweatherapp.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.jetweatherapp.models.Favorite
import com.example.jetweatherapp.models.TemperatureUnit
import kotlinx.coroutines.flow.Flow

@Dao
interface WeatherDao {
    // Define your DAO methods here
    // For example, you can add methods to insert, update, delete, and query weather data
    // Example:
     @Insert(onConflict = OnConflictStrategy.REPLACE)
     suspend fun insertFavorite(favorite: Favorite)

     @Query("SELECT * FROM favorites_table WHERE city_name = :cityName")
     suspend fun getFavoriteById(cityName: String): Favorite?

    @Query("SELECT * FROM favorites_table")
    fun getAllFavorites(): Flow<List<Favorite>>

     @Delete
     suspend fun deleteFavorite(favorite: Favorite)

     @Insert(onConflict = OnConflictStrategy.REPLACE)
     suspend fun insertUnit(unit: TemperatureUnit)

     @Query("SELECT * FROM unit_table")
     fun getUnits(): Flow<List<TemperatureUnit>>

     @Query("DELETE FROM unit_table")
     suspend fun deleteAllUnits()



}