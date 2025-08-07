package com.example.jetweatherapp.screens.about

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.jetweatherapp.components.CustomAppBar

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AboutScreen(navController: NavController) {
    // Placeholder for about screen content
    // You can add your about UI components here
    // For example, you might want to include information about the app, its features, and the team behind it
    // This is just a basic structure to get you started.
    // You can use Material3 components or any other UI components as per your design requirements.
    // Example:
    Scaffold(topBar = {
        CustomAppBar(
            title = "About",
            isMainScreen = false,
            icon = Icons.AutoMirrored.Filled.ArrowBack,
            onBackClick = {
                navController.navigateUp()
            }
        )
    }) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(it),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "This is the About Screen. Here you can add information about the app, its features, and the team behind it." +
                        "\n https://openweathermap.org/api",
                style = MaterialTheme.typography.bodyLarge,
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(16.dp)
            )
        }

    }
}