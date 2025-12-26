package com.meghana.atmos.data.db

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "weather")
data class WeatherEntity(
    @PrimaryKey val city: String,
    val temperature: Double,
    val condition: String,
    val icon: String,
    val lastUpdated: String
)
