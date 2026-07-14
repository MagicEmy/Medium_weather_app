package com.emlicame.medium_weather_app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.emlicame.medium_weather_app.ui.screens.MainScreen
import com.emlicame.medium_weather_app.ui.theme.MediumWeatherAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MediumWeatherAppTheme {
                MainScreen()
            }
        }
    }
}
