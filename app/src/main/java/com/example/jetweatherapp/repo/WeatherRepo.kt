package com.example.jetweatherapp.repo
import com.example.jetweatherapp.data.DataOrException
import com.example.jetweatherapp.models.WeatherData
import com.example.jetweatherapp.network.WeatherApi
import jakarta.inject.Inject

class WeatherRepo @Inject constructor(
    private val weatherApi: WeatherApi) {

    suspend fun getWeatherForecast(cityName: String, unit: String): DataOrException<WeatherData, Boolean, Exception> {
        return DataOrException<WeatherData, Boolean, Exception>().apply {
            loading = true
            try {
                data = weatherApi.getWeatherForecast(cityName = cityName, units= unit)
            } catch (e: Exception) {
                this.e = Exception("Error fetching weather data: ${e.localizedMessage}")
            }
            loading = false
        }
    }
}