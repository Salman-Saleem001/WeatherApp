package com.example.jetweatherapp.screens.settings

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.jetweatherapp.models.TemperatureUnit
import com.example.jetweatherapp.repo.WeatherLocalRepo
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SettingsViewModel @Inject constructor(
    private val weatherLocalRepo: WeatherLocalRepo
) : ViewModel() {

    private val _unitList = MutableStateFlow<List<TemperatureUnit>>(emptyList())
    val unitList = _unitList.asStateFlow()

    init {
        getUnitList()
    }

    val isCelsius: StateFlow<Boolean> = unitList.map { units ->
        if (units.isEmpty()) true else units[0].unit == "Celsius"
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), true)

    fun updateUnit(unit: String) {
        _unitList.value = listOf(TemperatureUnit(unit))
    }

    fun getUnitList(){
        viewModelScope.launch(Dispatchers.IO) {
            weatherLocalRepo.getUnits().collect {
                if(it.isEmpty()){
                    Log.d("TAG", "getUnitList: Empty List")
                }else{
                    _unitList.value = it
                    Log.d("TAG", "getUnitList: $it")
                }
            }
        }
    }

    fun insertUnit(unit: TemperatureUnit) {
        viewModelScope.launch {
            weatherLocalRepo.insertUnit(unit)
        }
    }

    fun deleteUnit() = viewModelScope.launch { weatherLocalRepo.deleteAllUnits() }
}