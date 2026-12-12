package org.emanuela.medium_weather_app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import org.emanuela.medium_weather_app.ui.WeatherScreen
import org.emanuela.medium_weather_app.ui.theme.Medium_weather_appTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Medium_weather_appTheme {
                WeatherScreen()
            }
        }
    }
}
