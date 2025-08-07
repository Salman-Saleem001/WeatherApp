package com.example.jetweatherapp.screens.main


import android.util.Log
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.jetweatherapp.data.DataOrException
import com.example.jetweatherapp.models.WeatherData
import com.example.jetweatherapp.repo.WeatherRepo
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject


@HiltViewModel
class MainViewModel @Inject constructor(
    private val weatherRepo: WeatherRepo,
) : ViewModel() {

    private val _weatherData: MutableState<DataOrException<WeatherData, Boolean, Exception>> =
        mutableStateOf(DataOrException<WeatherData, Boolean, Exception>().apply { loading=true })
    val weatherData: MutableState<DataOrException<WeatherData, Boolean, Exception>> get() = _weatherData
    private var lastFetchedCity: String? = null
    private var lastFetchedUnit: String? = null

    fun fetchWeatherForecast(cityName: String, unit: String) {
        if (cityName.isEmpty() || (cityName == lastFetchedCity && unit == lastFetchedUnit) ) return
        viewModelScope.launch {
            if(_weatherData.value.loading == false) _weatherData.value = DataOrException<WeatherData, Boolean, Exception>().apply {
                loading = true
            }
            Log.d(
                "MainViewModel",
                "Fetching weather data for city: $cityName and Previous city: $lastFetchedCity, unit: $lastFetchedUnit"
            )

            lastFetchedCity = cityName
            lastFetchedUnit= unit
            Log.d(
                "MainViewModel",
                "Fetching weather data for city: $cityName and Previous city: $lastFetchedCity, unit: $unit, loading: ${_weatherData.value.loading}"
            )
            _weatherData.value = weatherRepo.getWeatherForecast(cityName, unit)
            if (_weatherData.value.data != null) {
                Log.d(
                    "MainViewModel",
                    "Weather data fetched successfully: ${_weatherData.value.data}"
                )
            } else {
                Log.d("MainViewModel", _weatherData.value.toString())
            }
        }
    }

}