# NetflixClone 🎬

A highly-structured, multi-module Android Netflix replica designed to demonstrate modern Android development best practices and modular architecture.

## 🚀 Features
- **Now Playing**: Highlights movies and shows currently screening.
- **Popular & Upcoming Sections**: Shows recommendations, categorized lists, and release pipelines.
- **Media Catalog**: Dynamic category lists mimicking the signature Netflix home layout.

## 🛠 Architecture & Modularization
This application utilizes a strict **multi-module Clean Architecture** to facilitate scalability, build speed, and separation of concerns:
- **`app`**: Core application module binding features together.
- **`common-ui`**: Shared UI layouts, design tokens, and Compose themes.
- **`data` & `data-test`**: Central repositories, database access layers, API integrations, and test doubles.
- **`domain`**: Core business entities and use cases.
- **Feature Modules**:
  - `nowplaying`: Visualizes currently-running movies.
  - `popular`: Manages and lists popular shows.
  - `upcoming`: Handles upcoming releases.

## 🛠 Tech Stack
- **Language**: Kotlin
- **UI Framework**: Jetpack Compose
- **Asynchronous Operations**: Coroutines & Flow
- **Dependency Injection**: Dagger Hilt
- **Network Access**: Retrofit