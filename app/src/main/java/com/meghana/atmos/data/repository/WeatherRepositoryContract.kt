package com.meghana.atmos.data.repository

import com.meghana.atmos.data.db.WeatherEntity
import com.meghana.atmos.ui.model.ForecastUiModel

interface WeatherRepositoryContract {
    suspend fun fetchWeather(city: String): WeatherEntity
    suspend fun fetch3DayForecast(city: String): List<ForecastUiModel>

}
