package com.meghana.atmos.viewmodel

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.meghana.atmos.data.db.WeatherEntity
import com.meghana.atmos.data.repository.WeatherRepositoryContract
import com.meghana.atmos.ui.model.ForecastUiModel
import kotlinx.coroutines.launch

class WeatherViewModel(
    private val repository: WeatherRepositoryContract
) : ViewModel() {

    val weather = mutableStateOf<WeatherEntity?>(null)
    val forecastList = mutableStateOf<List<ForecastUiModel>>(emptyList())
    val isLoading = mutableStateOf(false)
    val error = mutableStateOf<String?>(null)

    
    private fun validateCity(city: String): String? {
        val trimmed = city.trim()

        if (trimmed.isBlank()) {
            return "Please enter a city name"
        }

        if (trimmed.length < 3) {
            return "Please enter at least 3 characters"
        }

        if (!trimmed.matches(Regex("^[a-zA-Z ]+$"))) {
            return "City name should contain only letters"
        }

        return null
    }

    fun loadWeather(city: String) {
        val errorMessage = validateCity(city)
        if (errorMessage != null) {
            error.value = errorMessage
            weather.value = null
            forecastList.value = emptyList()
            return
        }

        val trimmedCity = city.trim()

        viewModelScope.launch {
            isLoading.value = true
            error.value = null
            forecastList.value = emptyList()

            try {
                weather.value = repository.fetchWeather(trimmedCity)
            } catch (e: Exception) {
                error.value = "Unable to fetch weather. Try again."
                weather.value = null
            } finally {
                isLoading.value = false
            }
        }
    }

    fun loadForecast(city: String) {
        val errorMessage = validateCity(city)
        if (errorMessage != null) {
            error.value = errorMessage
            weather.value = null
            forecastList.value = emptyList()
            return
        }

        val trimmedCity = city.trim()

        viewModelScope.launch {
            isLoading.value = true
            error.value = null
            weather.value = null

            try {
                forecastList.value = repository.fetch3DayForecast(trimmedCity) // ✅ FIXED
            } catch (e: Exception) {
                error.value = "Failed to fetch 3-day forecast"
                forecastList.value = emptyList()
            } finally {
                isLoading.value = false
            }
        }
    }

    fun clearWeather() {
        weather.value = null
        forecastList.value = emptyList()
        error.value = null
    }
}
