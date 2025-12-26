package com.meghana.atmos.data.repository

import android.util.Log
import com.meghana.atmos.BuildConfig
import com.meghana.atmos.data.api.WeatherApiService
import com.meghana.atmos.data.db.WeatherDao
import com.meghana.atmos.data.db.WeatherEntity
import com.meghana.atmos.ui.model.ForecastUiModel

class WeatherRepository(
    private val api: WeatherApiService,
    private val dao: WeatherDao
) : WeatherRepositoryContract {

    override suspend fun fetchWeather(city: String): WeatherEntity {
        return try {
            Log.d("WeatherAPI", "Calling current weather for $city")

            val response = api.getCurrentWeather(
                apiKey = BuildConfig.WEATHER_API_KEY,
                city = city
            )

            Log.d("WeatherAPI", "Current weather response received")

            val entity = WeatherEntity(
                city = response.location.name,
                temperature = response.current.temp_c,
                condition = response.current.condition.text,
                icon = "https:${response.current.condition.icon}",
                lastUpdated = response.location.localtime
            )

            dao.insertWeather(entity)
            entity

        } catch (e: Exception) {
            Log.e("WeatherAPI", "Current weather failed", e)
            throw e
        }
    }


    override suspend fun fetch3DayForecast(city: String): List<ForecastUiModel> {
        return try {
            Log.d("Forecast", "Calling 3-day forecast for $city")

            val response = api.get3DayForecast(
                apiKey = BuildConfig.WEATHER_API_KEY,
                city = city,
                days = 3
            )

            Log.d("Forecast", "Forecast response received")

            response.forecast.forecastday.map {
                ForecastUiModel(
                    date = it.date,
                    temperature = it.day.avgtemp_c,
                    condition = it.day.condition.text,
                    iconUrl = "https:${it.day.condition.icon}"
                )
            }

        } catch (e: Exception) {
            Log.e("Forecast", "Forecast API failed", e)
            emptyList()
        }
    }


}
