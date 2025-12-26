package com.meghana.atmos.data.model

data class WeatherResponse(
    val location: Location,
    val current: Current
)

data class Location(
    val name: String,
    val country: String,
    val localtime: String
)

data class Current(
    val temp_c: Double,
    val humidity: Int,
    val feelslike_c: Double,
    val condition: Condition
)

data class Condition(
    val text: String,
    val icon: String
)
