# BattleBucks 🏆

A real-time competitive leaderboard application for Android.

## How to Run the Project

**METHOD 1 : From Source Code :**
1.  **Clone the repository** to your local machine.
2.  **Open in Android Studio**.
3.  **Sync Gradle** to download dependencies.
4.  **Run the app**:
    *   Connect an Android device or start an emulator.
    *   Click the **Run** button in Android Studio.
5.  **Run Tests**:
    *   Execute `./gradlew test` to run local unit tests.

**METHOD 2 : From Apk :**
1. Download and install the apk to your android device using Package Manager and Installer.
2. Open the app installed on your phone.

## Architecture Overview

The project follows **Clean Architecture** principles using the **MVVM (Model-View-ViewModel)** pattern:

*   **Reactive Flow**: Data flows from the `ScoreGenerator` through the `LeaderboardEngine` to the UI using Kotlin `StateFlow`.
*   **Unidirectional Data Flow (UDF)**: The UI emits no events back to the engine in this version; it purely observes and renders state.
*   **Dependency Management**: Currently uses a manual Service Locator pattern via `AppModule` for simplicity and speed of development.

## Module Responsibilities

*   **`gameengine`**: Responsible for the core game data models (`Player`, `ScoreUpdate`) and the `ScoreGenerator` which simulates real-time score changes.
*   **`leaderboardengine`**: The "brain" of the app. It contains the `RankingCalculator` (business logic for ranks) and `LeaderboardEngineImpl` (manages the background processing of updates).
*   **`viewmodel`**: Manages UI state and handles the lifecycle of the leaderboard repository.
*   **`ui`**: Jetpack Compose layer responsible for rendering the leaderboard, including `PlayerRow` and `RankBadge` components with highlight effects.

## Trade-offs Made

*   **Manual Dependency Injection**: Used a simple `object AppModule` instead of Hilt/Koin to minimize boilerplate and setup time for the MVP.
*   **In-Memory State**: Player data is stored in memory. This is ideal for performance in a live session but lacks persistence across app restarts.
*   **Full List Re-calculation**: On every score update, the entire list is re-sorted (O(N log N)). For the current player count (6-100), this is extremely fast and simpler than maintaining a complex tree-based ranking structure.


## Future Improvements

With more time, the following enhancements would be prioritized:

1.  **Framework-based DI**: Migrate to **Hilt** to improve testability and modularity.
2.  **Persistence**: Integrate **Room Database** to save the state of the leaderboard between sessions.
3.  **Advanced UI**: Add animations for score increments and a "Global vs. Friends" filter system.
