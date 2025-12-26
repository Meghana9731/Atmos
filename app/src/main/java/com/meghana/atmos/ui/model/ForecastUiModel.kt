package com.meghana.atmos.ui.model


data class ForecastUiModel(
    val date: String,
    val temperature: Double,
    val condition: String,
    val iconUrl: String
)
