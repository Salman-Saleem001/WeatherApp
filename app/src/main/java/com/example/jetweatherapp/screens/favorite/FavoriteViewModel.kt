package com.example.jetweatherapp.screens.favorite

import android.util.Log
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.jetweatherapp.models.Favorite
import com.example.jetweatherapp.repo.WeatherLocalRepo
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class FavoriteViewModel @Inject constructor(
    private val weatherLocalRepo: WeatherLocalRepo
) : ViewModel() {

    private val _favorites = MutableStateFlow<List<Favorite>>(emptyList())
    val favorites: StateFlow<List<Favorite>> = _favorites.asStateFlow()


    init {
        viewModelScope.launch(Dispatchers.IO) {
            weatherLocalRepo.getAllFavorites().collect { favoriteList ->
                if(favoriteList.isEmpty()) {
                    Log.d("FavoriteViewModel", "Favorites is Empty: $favoriteList")
                } else {
                    Log.d("FavoriteViewModel", "Favorites with data: $favoriteList")
                    _favorites.value = favoriteList
                }
            }
        }
    }

    fun addFavorite(favorite: Favorite) {
        viewModelScope.launch {
            Log.d("FavoriteViewModel", "Adding favorite: $favorite")
            weatherLocalRepo.insertFavorite(favorite)
        }
    }

    fun removeFavorite(favorite: Favorite) {
        viewModelScope.launch {
            Log.d("FavoriteViewModel", "Removing favorite: $favorite")
            weatherLocalRepo.deleteFavorite(favorite)

        }
    }

    fun isAlreadyFavorite(cityName: String): Boolean {
        var check : Boolean = false
        viewModelScope.launch {
            check= _favorites.value.any { it.cityName == cityName }
        }
        return check
    }
}