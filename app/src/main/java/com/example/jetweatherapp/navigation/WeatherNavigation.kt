package com.example.jetweatherapp.navigation


import androidx.compose.runtime.Composable
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.jetweatherapp.screens.WeatherSplashScreen
import com.example.jetweatherapp.screens.about.AboutScreen
import com.example.jetweatherapp.screens.favorite.FavoriteScreen
import com.example.jetweatherapp.screens.favorite.FavoriteViewModel
import com.example.jetweatherapp.screens.main.MainScreen
import com.example.jetweatherapp.screens.main.MainViewModel
import com.example.jetweatherapp.screens.search.SearchScreen
import com.example.jetweatherapp.screens.settings.SettingScreen

@Composable
fun WeatherNavigation() {
    val navController = rememberNavController()
    NavHost(
        navController = navController,
        startDestination = WeatherAppScreens.SplashScreen.name,
    ) {
        composable(WeatherAppScreens.SplashScreen.name) {
            WeatherSplashScreen(navController = navController)
        }
        composable(
            "${WeatherAppScreens.MainScreen.name}/{cityName}", arguments = listOf(
            navArgument(name = "cityName") {
                type = NavType.StringType
            }
        )) { backStackEntry ->
            backStackEntry.arguments?.getString("cityName")?.let { cityName ->
                // Pass the city name to the MainScreen
                val viewModel: MainViewModel = hiltViewModel()
                MainScreen(
                    navController = navController,
                    viewModel = viewModel, cityName,
                )
            }
        }
        composable(WeatherAppScreens.SearchScreen.name) {
            SearchScreen(navController = navController)
        }
        composable(WeatherAppScreens.AboutScreen.name) {
            AboutScreen(navController = navController)
        }
        composable(WeatherAppScreens.FavoriteScreen.name) {
            FavoriteScreen(navController = navController)
        }
        composable(WeatherAppScreens.SettingsScreen.name) {
            SettingScreen(navController = navController)
        }
    }
}

