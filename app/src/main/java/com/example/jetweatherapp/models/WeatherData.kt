package com.example.jetweatherapp.models

data class WeatherData(
    val cod: String,
    val message: Long,
    val cnt: Long,
    val list: List<WeatherList>,
    val city: City,
)

data class WeatherList(
    val dt: Long,
    val main: Main,
    val weather: List<Weather>,
    val clouds: Clouds,
    val wind: Wind,
    val visibility: Long,
    val pop: Double,
    val sys: Sys,
    val dtTxt: String,
    val rain: Rain?,
)

data class Main(
    val temp: Double,
    val feelsLike: Double,

    val tempMin: Double,

    val tempMax: Double,
    val pressure: Long,

    val seaLevel: Long,

    val grndLevel: Long,
    val humidity: Long,

    val tempKf: Double,
)

data class Weather(
    val id: Long,
    val main: String,
    val description: String,
    val icon: String,
)

data class Clouds(
    val all: Long,
)

data class Wind(
    val speed: Double,
    val deg: Long,
    val gust: Double,
)

data class Sys(
    val pod: String,
)

data class Rain(

    val n3h: Double,
)

data class City(
    val id: Long,
    val name: String,
    val coord: Coord,
    val country: String,
    val population: Long,
    val timezone: Long,
    val sunrise: Long,
    val sunset: Long,
)

data class Coord(
    val lat: Double,
    val lon: Double,
)

