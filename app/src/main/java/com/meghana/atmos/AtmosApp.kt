package com.meghana.atmos

import android.app.Application
import androidx.room.Room
import com.meghana.atmos.data.api.WeatherApiService
import com.meghana.atmos.data.db.WeatherDatabase
import com.meghana.atmos.data.repository.WeatherRepository
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class AtmosApp : Application() {

    lateinit var repository: WeatherRepository
        private set

    override fun onCreate() {
        super.onCreate()

        val retrofit = Retrofit.Builder()
            .baseUrl("https://api.weatherapi.com/v1/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()

        val api = retrofit.create(WeatherApiService::class.java)

        val db = Room.databaseBuilder(
            applicationContext,
            WeatherDatabase::class.java,
            "weather_db"
        ).build()

        repository = WeatherRepository(api, db.weatherDao())
    }
}
