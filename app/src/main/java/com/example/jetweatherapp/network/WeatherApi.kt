package com.example.jetweatherapp.network

import com.example.jetweatherapp.models.WeatherData
import com.example.jetweatherapp.utils.Constants
import retrofit2.http.GET
import retrofit2.http.Query
import javax.inject.Singleton

@Singleton
interface WeatherApi {
    @GET(value = "/data/2.5/forecast")
    suspend fun getWeatherForecast(
        @Query(value = "q") cityName: String,
        @Query(value = "appid") apiKey: String = Constants.API_KEY,
        @Query(value = "units") units: String = "metric",
    ): WeatherData
}