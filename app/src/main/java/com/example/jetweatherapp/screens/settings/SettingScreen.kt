package com.example.jetweatherapp.screens.settings

import androidx.compose.animation.AnimatedContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment.Companion.CenterHorizontally
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.example.jetweatherapp.R
import com.example.jetweatherapp.components.CustomAppBar
import com.example.jetweatherapp.models.TemperatureUnit
import com.example.jetweatherapp.screens.main.MainViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingScreen(
    navController: NavController,
    settingViewModel: SettingsViewModel = hiltViewModel()
) {

    val isCelsius = settingViewModel.isCelsius.collectAsState().value

    Scaffold(topBar = {
        CustomAppBar(
            title = "Settings",
            isMainScreen = false,
            icon = Icons.AutoMirrored.Filled.ArrowBack,
            onBackClick = {
                navController.popBackStack()
            })
    }) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(it),
            horizontalAlignment = CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(text = "Change unit of temperature")
            Spacer(modifier = Modifier.height(10.dp))
            AnimatedContent(
                targetState = isCelsius,
                label = "Animated Content",
                modifier = Modifier
                    .clip(shape = RoundedCornerShape(10.dp))
                    .clickable {
                        settingViewModel.updateUnit(if (isCelsius) "Fahrenheit" else "Celsius")
                    }
                    .background(color = MaterialTheme.colorScheme.primaryContainer)
                    .padding(20.dp)

            ) {
                Text(
                    text = if (it) stringResource(R.string.celsius) else stringResource(R.string.fahrenheit),
                    style = MaterialTheme.typography.labelMedium.copy(color = MaterialTheme.colorScheme.onPrimaryContainer),
                )
            }
            Spacer(modifier = Modifier.height(10.dp))
            Button(
                onClick = {
                    settingViewModel.deleteUnit()
                    settingViewModel.insertUnit(TemperatureUnit(unit = if (isCelsius) "Celsius" else "Fahrenheit"))
                    navController.popBackStack()
                },
                shape = RoundedCornerShape(5.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    contentColor = MaterialTheme.colorScheme.onPrimary
                ),
                contentPadding = PaddingValues(
                    start = 20.dp,
                    end = 20.dp,
                    top = 10.dp,
                    bottom = 10.dp
                )
            ) {
                Text("Save", style = MaterialTheme.typography.titleSmall)
            }
        }
    }
}