# MKS Movies App

An Android movies, TV shows, and popular people discovery app built with **Kotlin**, **Jetpack Compose**, **Material 3**, **Retrofit**, and **Room**.

## Features

- Browse popular **Movies**, **TV Shows**, and **People** powered by the TMDB API
- Dedicated detail screens for movies, TV shows, and people with expandable overviews
- Save and remove favorites in **My List** (movies, TV shows, and people) persisted locally with **Room**
- Navigate from saved items in **My List** directly to their corresponding detail screen
- Onboarding, Login, and Sign Up screens with Compose Navigation
- Bottom navigation and tabbed dashboard UI

## Tech Stack

- **Language & UI:** Kotlin, Jetpack Compose, Material 3, Compose Navigation
- **Architecture:** MVVM (`MainViewModel`, Repositories, LiveData)
- **Networking:** Retrofit, OkHttp Logging Interceptor, Gson
- **Local Persistence:** Room (with KSP)
- **Image Loading:** Coil, Picasso
- **Async:** Kotlin Coroutines
- **Min SDK:** 24 | **Target/Compile SDK:** 37

## Setup

1. Clone this repository.
2. Copy `local.properties.example` to `local.properties` (or open the project in Android Studio to generate `sdk.dir`).
3. Add your TMDB API key to `local.properties`:
   ```properties
   TMDB_API_KEY=your_tmdb_api_key_here
   ```
4. Sync Gradle and run the `app` configuration on an emulator or device.

> Note: `local.properties` is excluded via `.gitignore` so your API key is never committed to version control.
