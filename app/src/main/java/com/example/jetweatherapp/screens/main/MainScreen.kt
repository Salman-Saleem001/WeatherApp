package com.example.jetweatherapp.screens.main

import android.util.Log
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import coil3.compose.SubcomposeAsyncImage
import coil3.request.ImageRequest
import com.example.jetweatherapp.R
import com.example.jetweatherapp.components.AnimatedFavoriteIcon
import com.example.jetweatherapp.components.CustomAppBar
import com.example.jetweatherapp.components.IconWithTextRow
import com.example.jetweatherapp.components.MainScreenTile
import com.example.jetweatherapp.models.WeatherList
import com.example.jetweatherapp.navigation.WeatherAppScreens
import com.example.jetweatherapp.screens.favorite.FavoriteViewModel
import com.example.jetweatherapp.screens.settings.SettingsViewModel
import com.example.jetweatherapp.utils.convertToTime
import com.example.jetweatherapp.utils.formatDate
import com.example.jetweatherapp.utils.formatDecimal
import kotlinx.coroutines.delay
import okhttp3.internal.wait


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen(
    navController: NavController,
    viewModel: MainViewModel,
    cityName: String?,
    favoriteViewModel: FavoriteViewModel = hiltViewModel(),
    settingsViewModel: SettingsViewModel = hiltViewModel(),
) {
    val isCelsius = settingsViewModel.isCelsius.collectAsState().value
    LaunchedEffect(key1 = cityName, key2 = isCelsius) {
        if (cityName != null) {
            delay(2000)
            viewModel.fetchWeatherForecast(
                cityName,
                if (isCelsius) "metric" else "Imperial"
            )
        } else {
            Log.e("MainScreen", "City name is null, cannot fetch weather data")
        }
    }
    Column(
        Modifier
            .fillMaxSize()
            .padding(start = 8.dp, top = 10.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        var weatherData = viewModel.weatherData.value
        if (weatherData.loading) {
            CircularProgressIndicator(
                modifier = Modifier
                    .size(100.dp)
                    .padding(16.dp),
                color = MaterialTheme.colorScheme.onBackground
            )
        } else if (weatherData.data != null) {
            val weatherData = weatherData.data!!
            Scaffold(
                topBar = {
                    CustomAppBar(
                        title = "${weatherData.city.name}, ${weatherData.city.country}",
                        isMainScreen = true,
                        onSearchClick = {
                            navController.navigate(WeatherAppScreens.SearchScreen.name)
                        },
                        onMenuItemClicked = {
                            when (it) {
                                R.string.favorite -> {
                                    navController.navigate(WeatherAppScreens.FavoriteScreen.name)
                                    // Handle favorite action
                                }

                                R.string.about -> {
                                    navController.navigate(WeatherAppScreens.AboutScreen.name)
                                    // Handle settings action
                                }

                                else -> {
                                    navController.navigate(WeatherAppScreens.SettingsScreen.name)

                                    // Handle info action
                                }
                            }
                        },
                    )
                }
            ) {
                var isFavorite by remember { mutableStateOf(false) }
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(it),
                    contentAlignment = Alignment.TopStart
                ) {
                    MainScreenContent(
                        listOfWeather = weatherData.list,
                        sunrise = weatherData.city.sunrise,
                        sunset = weatherData.city.sunset
                    )
                    AnimatedFavoriteIcon(
                        weatherData = weatherData,
                        favoriteViewModel = favoriteViewModel,
                        modifier = Modifier
                            .align(Alignment.TopStart)
                            .padding(10.dp)
                            .scale(1.2f) // Scale the icon to make it larger
                    )
                }
            }

        } else {
            Log.e("MainScreen", "Error fetching weather data: ${weatherData.e?.message}")
            Text(
                text = "Error: ${weatherData.e?.message}",
                style = MaterialTheme.typography.headlineLarge
            )
        }
    }
}


@Composable
fun MainScreenContent(
    sunrise: Long = 0L,
    sunset: Long = 0L,
    listOfWeather: List<WeatherList>,
    modifier: Modifier = Modifier,
) {

    if (listOfWeather.isEmpty()) {
        Text(
            text = "No weather data available",
            style = MaterialTheme.typography.headlineLarge,
            modifier = Modifier.padding(16.dp)
        )
        return
    } else {
        val data = listOfWeather.get(0)
        val imageUrl =
            "https://openweathermap.org/img/wn/${data.weather.firstOrNull()?.icon ?: "01d"}@4x.png"
        Column(
            modifier = modifier
                .fillMaxSize()
                .padding(10.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Top
        ) {
            Spacer(modifier = Modifier.size(width = Int.MAX_VALUE.dp, height = 5.dp))
            Text(text = formatDate(data.dt), style = MaterialTheme.typography.titleSmall)
            Surface(
                modifier = Modifier
                    .size(250.dp)
                    .padding(10.dp),
                shape = CircleShape,
                color = MaterialTheme.colorScheme.primaryContainer,
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    SubcomposeAsyncImage(
                        model = ImageRequest.Builder(LocalContext.current)
                            .data(imageUrl)
                            .listener(
                                onError = { _, throwable -> println("Error: ${throwable.throwable}") }
                            ).build(),
                        contentDescription = "Weather Icon",
                        modifier = Modifier.size(64.dp),
                        contentScale = ContentScale.Fit
                    )
                    Text(
                        text = "${formatDecimal(data.main.temp)}°",
                        style = MaterialTheme.typography.headlineLarge
                    )
                    Text(
                        text = data.weather.get(0).main,
                        style = MaterialTheme.typography.bodyMedium
                    )
                }
            }
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize(),
            ) {
                item {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 10.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        IconWithTextRow(
                            description = "${data.main.humidity}%",
                            iconResId = R.drawable.humidity,
                        )
                        IconWithTextRow(
                            description = "${data.main.pressure} psi",
                            iconResId = R.drawable.pressure,
                        )
                        IconWithTextRow(
                            description = "${data.wind.speed} mph",
                            iconResId = R.drawable.wind,
                        )
                    }
                    Spacer(modifier = Modifier.height(5.dp))
                    HorizontalDivider()
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 10.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.Top
                    ) {

                        IconWithTextRow(
                            description = convertToTime(sunrise),
                            iconResId = R.drawable.sunrise,
                        )
                        IconWithTextRow(
                            description = convertToTime(sunset),
                            iconResId = R.drawable.sunset,
                        )
                    }
                    HorizontalDivider()
                }

                items(listOfWeather.size) { index ->
                    if (index == 0) return@items // Skip the first item as it's already displayed above
                    val singleDayData = listOfWeather[index]
                    val date = formatDate(singleDayData.dt)
                    MainScreenTile(
                        weatherDataForOneDay = singleDayData,
                        day = date.substring(0, 3)
                    )

                }
            }
        }
    }
}











