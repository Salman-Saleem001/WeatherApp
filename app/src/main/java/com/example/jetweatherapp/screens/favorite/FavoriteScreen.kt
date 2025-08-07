package com.example.jetweatherapp.screens.favorite

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.example.jetweatherapp.components.CustomAppBar
import com.example.jetweatherapp.navigation.WeatherAppScreens


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FavoriteScreen(navController: NavController, viewModel: FavoriteViewModel = hiltViewModel()) {

    Scaffold(
        topBar = {
            CustomAppBar(
                title = "Favorite Cities",
                isMainScreen = false,
                icon = Icons.AutoMirrored.Filled.ArrowBack, // You can add an icon if needed
                onBackClick = { navController.navigateUp() }, // Navigate back when the icon is clicked
            )
        }
    ) { contentPadding ->
        val listOfFavorite= viewModel.favorites.collectAsState().value
        LazyColumn(
            modifier = Modifier
                .padding(contentPadding)
                .padding(16.dp)
        ) {
            items(listOfFavorite){favorite ->
                Row(
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier
                        .padding(bottom = 16.dp).fillMaxWidth()
                        .clip(
                            shape = RoundedCornerShape(8.dp)
                        )
                        .background(
                            color = MaterialTheme.colorScheme.inversePrimary
                        ).clickable{
                            navController.navigate(
                                "${WeatherAppScreens.MainScreen.name}/${favorite.cityName}"
                            ) {
                                popUpTo(WeatherAppScreens.MainScreen.name) { inclusive = true }
                            }
                        }
                        .padding(16.dp),
                    ) {
                    Text(
                        text = favorite.cityName,
                        style = MaterialTheme.typography.titleSmall,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = favorite.countryCode,
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onSurface,
                        modifier = Modifier.clip(shape = CircleShape).background(
                            color = MaterialTheme.colorScheme.surface.copy(alpha = 0.4f)
                        ).padding( 4.dp)
                    )
                    Icon(
                        imageVector = Icons.Default.Delete,
                        contentDescription = "Back",
                        modifier = Modifier.clip(CircleShape).clickable {
                            viewModel.removeFavorite(favorite)
                        }.padding(start = 8.dp),
                        tint = Color.Red
                    )
                }
            }
            // You can add more items here, such as a list of favorite cities
        }
        // Add your favorite cities list or other UI components here
    }
}