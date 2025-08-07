package com.example.jetweatherapp.repo

import com.example.jetweatherapp.data.WeatherDao
import com.example.jetweatherapp.models.Favorite
import com.example.jetweatherapp.models.TemperatureUnit
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class WeatherLocalRepo @Inject constructor(
    private val weatherDao: WeatherDao
) {

    suspend fun insertFavorite(favorite: Favorite) {
        weatherDao.insertFavorite(favorite)
    }

    suspend fun deleteFavorite(favorite: Favorite) {
        weatherDao.deleteFavorite(favorite)
    }

    fun getAllFavorites(): Flow<List<Favorite>> {
        return weatherDao.getAllFavorites()
    }


    fun  getUnits(): Flow<List<TemperatureUnit>> {
        return weatherDao.getUnits()
    }

    suspend fun insertUnit(unit: TemperatureUnit) {
        weatherDao.insertUnit(unit)
    }

    suspend fun deleteAllUnits() {
        weatherDao.deleteAllUnits()
    }


}