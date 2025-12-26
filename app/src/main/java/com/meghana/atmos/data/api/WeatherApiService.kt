package com.meghana.atmos.data.api

import com.meghana.atmos.data.model.ForecastResponse
import com.meghana.atmos.data.model.WeatherResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface WeatherApiService {

    @GET("current.json")
    suspend fun getCurrentWeather(
        @Query("key") apiKey: String,
        @Query("q") city: String,
        @Query("aqi") aqi: String = "no"
    ): WeatherResponse

    @GET("forecast.json")
    suspend fun get3DayForecast(
        @Query("key") apiKey: String,
        @Query("q") city: String,
        @Query("days") days: Int = 3
    ): ForecastResponse

}
