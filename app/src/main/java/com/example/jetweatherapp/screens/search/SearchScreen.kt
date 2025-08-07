package com.example.jetweatherapp.screens.search

import android.util.Log
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.jetweatherapp.components.CustomAppBar
import com.example.jetweatherapp.navigation.WeatherAppScreens

//@Preview(showBackground = true)
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SearchScreen(
    navController: NavController
) {
    // Placeholder for SearchScreen content
    // This will be implemented later
    Scaffold (
        topBar = {
            CustomAppBar(
                title = "Search",
                isMainScreen = false,
                icon = Icons.AutoMirrored.Filled.ArrowBack,
                onBackClick = {
                    navController.navigateUp()
                              },
            )
        },
        content = { paddingValues ->
            Column(
                modifier = Modifier.padding(paddingValues)) {
                val searchQuery = rememberSaveable { mutableStateOf("") }
                val keyboardController = LocalSoftwareKeyboardController.current
                val validate = remember(searchQuery.value) { searchQuery.value.trim().isNotEmpty() }
                CommonTextField(
                    valueState = searchQuery,
                    label = "Name",
                    hint = "Enter city name",
                    onAction = KeyboardActions{
                        if(!validate) return@KeyboardActions
                        Log.d("SearchScreen", "Search query: ${searchQuery.value}")

                        navController.popBackStack()
                        navController.navigate(
                            "${WeatherAppScreens.MainScreen.name}/${searchQuery.value}"
                        ){
                            launchSingleTop = true
                        }
                        searchQuery.value= ""
                        keyboardController?.hide()
                    }

                )

            }
        }
    )
}


@Composable
fun CommonTextField(
    valueState: MutableState<String>,
    label: String,
    hint: String,
    keyboardType: KeyboardType = KeyboardType.Text,
    imeAction: ImeAction = ImeAction.Done,
    onAction: KeyboardActions = KeyboardActions.Default,
    modifier: Modifier = Modifier
) {
    OutlinedTextField(
        value = valueState.value,
        onValueChange = {
            valueState.value = it
        },
        label = { Text(label) },
        placeholder = { Text(hint) },
        modifier = modifier
            .fillMaxWidth()
            .padding(16.dp),
        shape = RoundedCornerShape(10.dp),
        singleLine = true,
        keyboardOptions = KeyboardOptions(keyboardType = keyboardType, imeAction = imeAction),
        keyboardActions = onAction
    )
}