package com.example.jetweatherapp.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import coil3.compose.SubcomposeAsyncImage
import com.example.jetweatherapp.models.WeatherList
import com.example.jetweatherapp.utils.convertToTime
import com.example.jetweatherapp.utils.formatDecimal

@Composable
fun MainScreenTile(
    weatherDataForOneDay: WeatherList,
    day: String = "Day 1",
) {
    val imageUrl =
        "https://openweathermap.org/img/wn/${weatherDataForOneDay.weather.firstOrNull()?.icon ?: "01d"}.png" // Replace with your image URL
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(10.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(text = day, style = MaterialTheme.typography.bodyMedium)
        Text(text = convertToTime(weatherDataForOneDay.dt), style = MaterialTheme.typography.bodySmall)
        SubcomposeAsyncImage(
            model = imageUrl,
            loading = {
                CircularProgressIndicator()
            },
            contentDescription = "NetworkImage",
            modifier = Modifier.size(40.dp, 40.dp),
            contentScale = ContentScale.Crop
        )
        Text(
            text = weatherDataForOneDay.weather.firstOrNull()?.description?.replaceFirstChar { it.uppercase() }
                ?: "No description",
            modifier = Modifier
                .border(
                    width = 3.dp,
                    shape = RoundedCornerShape(10.dp),
                    color = MaterialTheme.colorScheme.primaryContainer
                )
                .padding(3.dp)
                .background(color = MaterialTheme.colorScheme.primaryContainer)
                .padding(5.dp),
            style = MaterialTheme.typography.bodyMedium,
        )
        Text(
            text = "${formatDecimal(weatherDataForOneDay.main.temp)}°",
            style = MaterialTheme.typography.bodyLarge
        )

    }
}
