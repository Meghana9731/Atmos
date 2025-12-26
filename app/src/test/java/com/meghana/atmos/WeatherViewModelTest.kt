package com.meghana.atmos

import com.meghana.atmos.data.db.WeatherEntity
import com.meghana.atmos.data.repository.WeatherRepositoryContract
import com.meghana.atmos.ui.model.ForecastUiModel
import com.meghana.atmos.viewmodel.WeatherViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.*
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class WeatherViewModelTest {

    private val dispatcher = StandardTestDispatcher()

    @Before
    fun setup() {
        Dispatchers.setMain(dispatcher)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `weather state updates on success`() = runTest {

        val testRepo = object : WeatherRepositoryContract {

            override suspend fun fetchWeather(city: String): WeatherEntity {
                return WeatherEntity(
                    city = "Delhi",
                    temperature = 30.0,
                    condition = "Sunny",
                    icon = "",
                    lastUpdated = "2025-12-26"
                )
            }

            override suspend fun fetch3DayForecast(city: String): List<ForecastUiModel> {
                return emptyList()
            }
        }

        val viewModel = WeatherViewModel(testRepo)

        viewModel.loadWeather("Delhi")
        advanceUntilIdle()

        assertEquals("Delhi", viewModel.weather.value?.city)
    }
}
