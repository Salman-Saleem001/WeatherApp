package com.example.jetweatherapp.data

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.jetweatherapp.models.Favorite
import com.example.jetweatherapp.models.TemperatureUnit

@Database(entities = [Favorite::class, TemperatureUnit::class], version = 2, exportSchema = false)
abstract class WeatherDatabase : RoomDatabase() {
    // Define your database methods here
    // For example, you can add methods to get the DAO or perform database operations
    // Example:
    abstract fun weatherDao(): WeatherDao
}