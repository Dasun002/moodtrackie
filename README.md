# MoodTrackee

An Android application for tracking moods and habits, built with Kotlin.

## Overview

MoodTrackee is a personal wellness Android app that helps users:
- **Track daily habits** with customizable habit lists
- **Monitor moods** using an emoji-based journal
- **Set up hydration reminders** with configurable intervals

## Project Structure

### Core Components

#### MainActivity
- Entry point of the application
- Manages bottom navigation between three main fragments
- Located at: `app/src/main/java/com/example/metracker/MainActivity.kt`

#### Features

1. **Habit Tracker** (`ui/habits/`)
   - `HabitTrackerFragment.kt`: UI for habit management
   - `HabitsViewModel.kt`: Business logic and data management
   - `adapters/HabitAdapter.kt`: RecyclerView adapter
   - **Features:**
     - Add new habits via dialog
     - Mark habits as complete/incomplete
     - Long-press to delete habits
     - Data persisted using SharedPreferences with Gson

2. **Mood Journal** (`ui/mood/`)
   - `MoodJournalFragment.kt`: UI for mood tracking
   - `MoodJournalViewModel.kt`: Mood data management
   - `adapters/MoodAdapter.kt`: RecyclerView adapter
   - **Features:**
     - Track moods using emoji buttons (😊, 😂, 😢, 😠, 😍)
     - Timestamp for each mood entry
     - Data persisted using SharedPreferences with Gson

3. **Settings** (`ui/settings/`)
   - `SettingsFragment.kt`: Settings UI
   - `SettingsViewModel.kt`: Settings logic and WorkManager integration
   - **Features:**
     - Enable/disable hydration reminders
     - Configure reminder intervals (1, 2, 3, 4, 6, 8, 12, 24 hours)
     - Uses Android WorkManager for background tasks

#### Data Models

- **Habit** (`data/Habit.kt`)
  ```kotlin
  data class Habit(
      val id: Int,
      val name: String,
      var isCompleted: Boolean = false
  )
  ```

- **MoodEntry** (`data/MoodEntry.kt`)
  ```kotlin
  data class MoodEntry(
      val id: Int,
      val mood: String,
      val timestamp: Date = Date()
  )
  ```

#### Background Workers

- **HydrationReminderWorker** (`workers/HydrationReminderWorker.kt`)
  - Sends notifications to remind users to drink water
  - Scheduled via WorkManager based on user settings
  - Creates a notification channel for Android O+

## Technology Stack

- **Language:** Kotlin 2.0.21
- **UI Framework:** Android SDK
- **Min SDK:** 24 (Android 7.0)
- **Target SDK:** 36
- **Build Tool:** Gradle 8.13 with Android Gradle Plugin 8.4.0

### Dependencies

- **AndroidX Core KTX** (1.17.0): Kotlin extensions
- **AndroidX AppCompat** (1.7.1): Backward compatibility
- **Material Components** (1.13.0): Material Design UI components
- **Gson** (2.10.1): JSON serialization for data persistence
- **WorkManager** (2.9.0): Background task scheduling
- **MPAndroidChart** (v3.1.0): Charting library (for potential future analytics)

### Testing
- **JUnit** (4.13.2): Unit testing
- **AndroidX JUnit** (1.3.0): Android unit tests
- **Espresso** (3.7.0): UI testing

## UI/UX

### Navigation
The app uses a bottom navigation bar with three tabs:
- **Habits** (ic_habits icon)
- **Mood** (ic_mood icon)
- **Settings** (ic_settings icon)

### Layouts
- `activity_main.xml`: Container for fragments with bottom navigation
- `fragment_habit_tracker.xml`: Habit list with FAB for adding habits
- `fragment_mood_journal.xml`: Mood entries list with FAB for adding moods
- `fragment_settings.xml`: Settings controls
- `item_habit.xml`: Individual habit item layout
- `item_mood.xml`: Individual mood entry layout
- `dialog_add_habit.xml`: Dialog for adding new habits

## Data Persistence

All data is currently stored in SharedPreferences using Gson for serialization:
- **Habits:** Stored in "habit_tracker" preferences
- **Mood Entries:** Stored in "mood_journal" preferences
- **Settings:** Stored in "settings" preferences

## Build & Run

### Prerequisites
- Android Studio (latest stable version recommended)
- JDK 11 or higher
- Android SDK with API level 36

### Building
```bash
./gradlew clean build
```

### Running
1. Open the project in Android Studio
2. Sync Gradle files
3. Run on an emulator or physical device (API 24+)

## Package Structure

```
com.example.metracker/
├── MainActivity.kt
├── data/
│   ├── Habit.kt
│   └── MoodEntry.kt
├── ui/
│   ├── habits/
│   │   ├── HabitTrackerFragment.kt
│   │   ├── HabitsViewModel.kt
│   │   └── adapters/
│   │       └── HabitAdapter.kt
│   ├── mood/
│   │   ├── MoodJournalFragment.kt
│   │   ├── MoodJournalViewModel.kt
│   │   └── adapters/
│   │       └── MoodAdapter.kt
│   └── settings/
│       ├── SettingsFragment.kt
│       └── SettingsViewModel.kt
└── workers/
    └── HydrationReminderWorker.kt
```

## Future Enhancements

Based on the codebase, potential areas for improvement:
1. **Better Mood Selection UI**: Current implementation uses random mood selection
2. **Analytics Dashboard**: MPAndroidChart dependency suggests charting features may be planned
3. **Database Migration**: Consider moving from SharedPreferences to Room database
4. **Notes for Moods/Habits**: Add ability to attach notes to entries
5. **Export/Import Data**: Backup and restore functionality
6. **More Reminder Types**: Extend beyond hydration reminders
7. **Dark Mode**: Theme support is present but may need enhancement

## License

[Add appropriate license information]

## Contributors

[Add contributor information]
