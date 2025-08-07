package com.example.jetweatherapp.components

import android.content.Context
import android.widget.Toast
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.tween
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.example.jetweatherapp.models.Favorite
import com.example.jetweatherapp.models.WeatherData
import com.example.jetweatherapp.screens.favorite.FavoriteViewModel
import kotlinx.serialization.Contextual

@Composable
fun AnimatedFavoriteIcon(
    weatherData: WeatherData, // Replace with your actual WeatherData type
    favoriteViewModel: FavoriteViewModel, // Replace with your actual ViewModel type
    modifier: Modifier = Modifier
) {
    var isFavorite by remember { mutableStateOf(favoriteViewModel.isAlreadyFavorite(weatherData.city.name)) }
    val iconColor by animateColorAsState(
        targetValue = if (isFavorite) Color.Red else MaterialTheme.colorScheme.onBackground,
        label = "iconColor"
    )
    val scale = remember { Animatable(1f) } // Initial scale is 1 (normal size)
    val context= LocalContext.current
    // Trigger scale animation when isFavorite changes

    if (isFavorite) {
        LaunchedEffect(key1 = isFavorite) {
            scale.animateTo(
                targetValue = 1.5f, // Scale up to 130%
                animationSpec = tween(durationMillis = 100) // Fast scale-up
            )
            scale.animateTo(
                targetValue = 1f, // Return to original size
                animationSpec = tween(durationMillis = 100) // Fast scale-down
            )
        }
    }

    Icon(
        imageVector = if (isFavorite) Icons.Filled.Favorite
        else Icons.Outlined.FavoriteBorder,
        contentDescription = "Animated Icon",
        modifier = modifier
            .padding(top = 10.dp)
            .graphicsLayer(scaleX = scale.value, scaleY = scale.value) // Apply scale
            .clickable {
                isFavorite = !isFavorite

                val data = Favorite(
                    cityName = weatherData.city.name,
                    countryCode = weatherData.city.country,
                    lat = weatherData.city.coord.lat,
                    lon = weatherData.city.coord.lon,
                    weatherDescription = weatherData.list.firstOrNull()?.weather?.firstOrNull()?.description,
                    weatherIcon = weatherData.list.firstOrNull()?.weather?.firstOrNull()?.icon
                )
                val message: String
                if (isFavorite) {
                    favoriteViewModel.addFavorite(data)
                    message= "${data.cityName} is Added to Favorite"
                } else {
                    favoriteViewModel.removeFavorite(data)
                    message=  "${data.cityName} is Removed from Favorite"
                }
                Toast.makeText(context, message, Toast.LENGTH_SHORT).show()
            },
        tint = iconColor
    )
}

