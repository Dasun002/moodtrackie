# MoodTrackee - Project Overview

## Quick Start Guide

### What is MoodTrackee?
MoodTrackee is an Android wellness app that helps you:
- ✅ **Track daily habits** - Add, complete, and manage your habits
- 😊 **Journal your moods** - Track how you're feeling with emoji-based entries
- 💧 **Stay hydrated** - Set customizable water drinking reminders

### Project Structure at a Glance

```
MoodTrackee/
│
├── 📱 MainActivity
│   └── Bottom Navigation (3 tabs)
│       │
│       ├── 📋 Habits Tab
│       │   ├── View: HabitTrackerFragment
│       │   ├── Logic: HabitsViewModel
│       │   └── Data: Habit (id, name, isCompleted)
│       │
│       ├── 😊 Mood Tab
│       │   ├── View: MoodJournalFragment
│       │   ├── Logic: MoodJournalViewModel
│       │   └── Data: MoodEntry (id, mood, timestamp)
│       │
│       └── ⚙️ Settings Tab
│           ├── View: SettingsFragment
│           ├── Logic: SettingsViewModel
│           └── Worker: HydrationReminderWorker
│
└── 💾 Data Storage: SharedPreferences + Gson
```

## Features Breakdown

### 🎯 Habit Tracker

**What it does:**
- Add custom habits you want to track
- Mark habits as complete/incomplete daily
- Delete habits you no longer need
- Persists all data locally

**How it works:**
1. Tap the **+** button to add a new habit
2. Enter habit name (e.g., "Drink 8 glasses of water")
3. Tap on habit to toggle completion status
4. Long-press to delete a habit

**Technical Details:**
- Uses RecyclerView for efficient list display
- ViewHolder pattern for item views
- Click listeners for interactions
- Data stored in SharedPreferences as JSON

### 😃 Mood Journal

**What it does:**
- Log your daily moods with emojis
- Track when you felt certain ways
- View mood history with timestamps

**How it works:**
1. Tap the **+** button to add a mood
2. System selects from: 😊, 😂, 😢, 😠, 😍
3. Entry saved with current date/time
4. View all moods in chronological list

**Technical Details:**
- Timestamp format: "Wed, Oct 6, 2025 3:30 PM"
- Automatic date formatting
- Data persisted as JSON array
- Currently random selection (emoji picker planned)

### ⚙️ Hydration Reminders

**What it does:**
- Reminds you to drink water at regular intervals
- Customizable reminder frequency
- Background notifications even when app is closed

**How it works:**
1. Toggle switch to enable reminders
2. Select interval (1, 2, 3, 4, 6, 8, 12, or 24 hours)
3. Receive notifications at chosen intervals
4. Toggle off to stop reminders

**Technical Details:**
- Uses Android WorkManager for reliability
- Periodic work requests
- Notification channel for Android 8.0+
- Settings persist across app restarts

## Architecture Diagram

```
┌─────────────────────────────────────────────────────┐
│                    UI Layer                         │
│  ┌──────────────┐  ┌──────────────┐  ┌───────────┐ │
│  │   Habit      │  │    Mood      │  │ Settings  │ │
│  │  Fragment    │  │   Fragment   │  │ Fragment  │ │
│  └──────┬───────┘  └──────┬───────┘  └─────┬─────┘ │
│         │                 │                 │       │
└─────────┼─────────────────┼─────────────────┼───────┘
          │                 │                 │
┌─────────┼─────────────────┼─────────────────┼───────┐
│         │   ViewModel Layer│                │       │
│  ┌──────▼───────┐  ┌──────▼───────┐  ┌─────▼─────┐ │
│  │   Habits     │  │    Mood      │  │ Settings  │ │
│  │  ViewModel   │  │  ViewModel   │  │ ViewModel │ │
│  └──────┬───────┘  └──────┬───────┘  └─────┬─────┘ │
│         │                 │                 │       │
└─────────┼─────────────────┼─────────────────┼───────┘
          │                 │                 │
┌─────────┼─────────────────┼─────────────────┼───────┐
│         │    Data Layer   │                 │       │
│  ┌──────▼───────┐  ┌──────▼───────┐  ┌─────▼─────┐ │
│  │    Habit     │  │  MoodEntry   │  │   Work    │ │
│  │  Data Model  │  │  Data Model  │  │  Manager  │ │
│  └──────┬───────┘  └──────┬───────┘  └─────┬─────┘ │
│         │                 │                 │       │
└─────────┼─────────────────┼─────────────────┼───────┘
          │                 │                 │
          ▼                 ▼                 ▼
    ┌─────────────────────────────────────────────┐
    │       SharedPreferences (Local Storage)     │
    └─────────────────────────────────────────────┘
```

## Data Flow Examples

### Adding a Habit
```
User taps FAB
    ↓
Dialog appears with EditText
    ↓
User enters "Exercise 30 min" and taps Add
    ↓
Fragment calls viewModel.addHabit("Exercise 30 min")
    ↓
ViewModel creates new Habit(id, name, isCompleted=false)
    ↓
ViewModel adds to list and saves to SharedPreferences
    ↓
ViewModel converts list to JSON with Gson
    ↓
Saves to "habit_tracker" preferences
    ↓
Fragment notifies adapter of new item
    ↓
RecyclerView displays new habit in list
```

### Logging a Mood
```
User taps FAB on Mood screen
    ↓
Fragment generates random emoji (😊, 😂, 😢, 😠, 😍)
    ↓
Fragment calls viewModel.addMoodEntry("😊")
    ↓
ViewModel creates MoodEntry(id, "😊", new Date())
    ↓
ViewModel adds to list and saves to SharedPreferences
    ↓
Saves as JSON to "mood_journal" preferences
    ↓
Adapter notified and displays: "😊" + "Wed, Oct 6, 2025 3:30 PM"
```

### Setting Hydration Reminder
```
User toggles switch ON
    ↓
User selects "4 hours" from spinner
    ↓
Fragment calls viewModel.setHydrationReminder(true, 4)
    ↓
ViewModel saves settings to SharedPreferences
    ↓
ViewModel creates PeriodicWorkRequest with 4-hour interval
    ↓
WorkManager schedules HydrationReminderWorker
    ↓
Every 4 hours, worker executes:
    ↓
Worker creates notification channel
    ↓
Worker shows notification: "Time to hydrate!"
```

## Technology Stack Summary

| Component | Technology | Version |
|-----------|-----------|---------|
| Language | Kotlin | 2.0.21 |
| Build Tool | Gradle | 8.13 |
| Android Plugin | AGP | 8.7.3 |
| Min SDK | Android 7.0 | API 24 |
| Target SDK | Android | API 36 |
| UI Framework | Material Design | 1.13.0 |
| Serialization | Gson | 2.10.1 |
| Background Work | WorkManager | 2.9.0 |
| Charts (Future) | MPAndroidChart | v3.1.0 |

## File Organization

```
app/src/main/
│
├── java/com/example/metracker/
│   │
│   ├── MainActivity.kt                    # App entry point
│   │
│   ├── data/                             # Data models
│   │   ├── Habit.kt
│   │   └── MoodEntry.kt
│   │
│   ├── ui/                               # UI components
│   │   ├── habits/
│   │   │   ├── HabitTrackerFragment.kt
│   │   │   ├── HabitsViewModel.kt
│   │   │   └── adapters/
│   │   │       └── HabitAdapter.kt
│   │   │
│   │   ├── mood/
│   │   │   ├── MoodJournalFragment.kt
│   │   │   ├── MoodJournalViewModel.kt
│   │   │   └── adapters/
│   │   │       └── MoodAdapter.kt
│   │   │
│   │   └── settings/
│   │       ├── SettingsFragment.kt
│   │       └── SettingsViewModel.kt
│   │
│   └── workers/                          # Background tasks
│       └── HydrationReminderWorker.kt
│
├── res/                                  # Resources
│   ├── layout/                          # XML layouts
│   │   ├── activity_main.xml
│   │   ├── fragment_habit_tracker.xml
│   │   ├── fragment_mood_journal.xml
│   │   ├── fragment_settings.xml
│   │   ├── item_habit.xml
│   │   ├── item_mood.xml
│   │   └── dialog_add_habit.xml
│   │
│   ├── drawable/                        # Icons & graphics
│   │   ├── ic_habits.xml
│   │   ├── ic_mood.xml
│   │   ├── ic_settings.xml
│   │   └── ic_add.xml
│   │
│   ├── values/                          # String, colors, themes
│   │   ├── strings.xml
│   │   ├── colors.xml
│   │   └── themes.xml
│   │
│   └── menu/                            # Navigation menu
│       └── bottom_nav_menu.xml
│
└── AndroidManifest.xml                  # App configuration
```

## Key Design Patterns

### 1. MVVM (Model-View-ViewModel)
- **Separation of Concerns**: UI logic separate from business logic
- **Testability**: ViewModels can be unit tested
- **Lifecycle Awareness**: ViewModels survive configuration changes

### 2. Repository Pattern (Implicit)
- ViewModels act as repositories
- Centralized data access
- Could be extracted to separate Repository classes

### 3. Observer Pattern
- RecyclerView adapters observe data changes
- Manual notifications currently used
- Could migrate to LiveData for automatic updates

### 4. ViewHolder Pattern
- Efficient RecyclerView item recycling
- Reduces findViewById() calls
- Smooth scrolling performance

## Development Setup

### Prerequisites
```bash
# Required
✓ Android Studio (latest stable)
✓ JDK 11 or higher
✓ Android SDK with API 24-36

# Optional but recommended
✓ Android Emulator or physical device
✓ Git for version control
```

### Build Commands
```bash
# Clean build
./gradlew clean

# Debug build
./gradlew assembleDebug

# Release build
./gradlew assembleRelease

# Run tests
./gradlew test

# Run on connected device
./gradlew installDebug
```

## Future Roadmap

### Short Term (MVP+)
- [ ] Better mood selection UI (emoji picker)
- [ ] Add water icon for notifications
- [ ] Habit streaks tracking
- [ ] Mood entry notes

### Medium Term
- [ ] Analytics dashboard with charts
- [ ] Weekly/monthly summaries
- [ ] Export/import data
- [ ] Home screen widgets

### Long Term
- [ ] Cloud sync (Firebase)
- [ ] Social features (share achievements)
- [ ] Machine learning (mood predictions)
- [ ] Apple Watch/Wear OS support

## Common Tasks

### Adding a New Feature
1. Create data model (if needed) in `data/`
2. Create ViewModel in appropriate package
3. Create Fragment for UI
4. Add layout XML in `res/layout/`
5. Add to navigation if needed
6. Update MainActivity if new tab required

### Modifying Existing Feature
1. Locate relevant ViewModel
2. Update business logic
3. Modify Fragment if UI changes needed
4. Update layout XML if necessary
5. Test data persistence

### Adding New Dependency
1. Open `gradle/libs.versions.toml`
2. Add version in `[versions]` section
3. Add library in `[libraries]` section
4. Reference in `app/build.gradle.kts`
5. Sync project

## Troubleshooting

### Common Issues

**Build fails:**
- Clean project: `./gradlew clean`
- Invalidate caches in Android Studio
- Check Gradle version compatibility

**App crashes on launch:**
- Check Logcat for stack traces
- Verify SharedPreferences data integrity
- Clear app data on device

**Reminders not working:**
- Check notification permissions (Android 13+)
- Verify WorkManager is scheduled
- Check battery optimization settings

**Data not persisting:**
- Verify SharedPreferences keys
- Check Gson serialization
- Look for exceptions in logs

## Contact & Support

For questions, issues, or contributions:
- GitHub Issues: [Create an issue]
- Pull Requests: [Submit a PR]
- Documentation: See DOCUMENTATION.md for detailed info

---

**Last Updated:** October 2025  
**App Version:** 1.0  
**Min Android Version:** 7.0 (API 24)  
**Target Android Version:** API 36
