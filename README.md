# Weather Application - Module 02

This repository contains the second module of a 3-part series dedicated to building a complete weather application for Android.

## 📱 Project Overview

Weather App (Modules 01-03): a progressive project covering UI structure, API integration, and design.

## 🗂️ Project Structure

### Module 01: Structure and Logic ✅
Project name: `weather_app`

- Bottom navigation with three tabs, switchable by tap and swipe.
- Top app bar with a search field and a geolocation button.

### Module 02: API and Data Management 🔄 CURRENT
Project name: `medium_weather_app`

- Location permission requested at launch, with a clear message if it is denied.
- GPS geolocation of the device.
- City search with suggestions (Open-Meteo Geocoding API).
- Real weather data in the three tabs (Open-Meteo Forecast API):
  - **Currently:** temperature, weather description, wind speed.
  - **Today:** hourly temperature, weather description, wind speed.
  - **Weekly:** daily min/max temperature and weather description.
- Error handling for invalid cities and missing network connection.

### Module 03: Design 📋
Project name: `advanced_weather_app`

- Data visualization (charts and graphs) and UI/UX polish.

## 🧩 Architecture (Module 02)

- Starts from the Module 01 codebase.
- UI state moves to a `ViewModel` shared by the three tabs, so search results and errors stay consistent across tabs.

## 🛠️ Technology Stack

- **Language:** Kotlin
- **UI:** Jetpack Compose, Material 3
- **API:** Open-Meteo (Forecast and Geocoding)

## 🚀 Getting Started

1. Open the `medium_weather_app/` folder in Android Studio.
2. Let Gradle sync.
3. Run on an emulator or a device (minSdk 26).

## 🎯 Learning Objectives (Module 02)

- Runtime permissions and device location.
- Networking and JSON parsing in Kotlin.
- State management with `ViewModel`.
- Error handling and loading states.

## 📖 Documentation References

- Weather API: [Open-Meteo Documentation](https://open-meteo.com/en/docs)
- Geocoding API: [Open-Meteo Geocoding](https://open-meteo.com/en/docs/geocoding-api)