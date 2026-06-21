# MoodTrackee - Project Documentation

## Architecture Overview

### MVVM Pattern
The app follows the **Model-View-ViewModel (MVVM)** architecture pattern:

- **Model**: Data classes (`Habit`, `MoodEntry`)
- **View**: Fragments and XML layouts
- **ViewModel**: AndroidViewModels that manage UI-related data

### Key Architectural Decisions

1. **Fragment-based Navigation**
   - Uses single Activity with multiple Fragments
   - Bottom navigation for switching between features
   - Each fragment has its own ViewModel

2. **Data Persistence**
   - Currently uses SharedPreferences with Gson serialization
   - ViewModels handle data loading/saving
   - Data is loaded in ViewModel initialization

3. **Background Work**
   - WorkManager for hydration reminders
   - Periodic work requests with configurable intervals
   - Notifications via NotificationCompat

## Feature Details

### 1. Habit Tracker

**User Flow:**
1. User views list of habits in `HabitTrackerFragment`
2. Taps FAB (Floating Action Button) to add new habit
3. Dialog appears with text input (`dialog_add_habit.xml`)
4. User enters habit name and confirms
5. Habit added to list via `HabitsViewModel.addHabit()`
6. Tap habit to mark complete/incomplete
7. Long-press habit to delete (with confirmation dialog)

**Data Flow:**
```
User Input → Fragment → ViewModel → SharedPreferences
                ↓
            Adapter ← RecyclerView
```

**Key Classes:**
- `HabitTrackerFragment`: UI controller
- `HabitsViewModel`: Data management, persistence
- `HabitAdapter`: RecyclerView adapter with click listeners
- `Habit`: Data class (id, name, isCompleted)

**Persistence:**
- Preference file: "habit_tracker"
- Key: "habits"
- Format: JSON array serialized with Gson
- Default data: 3 sample habits if none exist

### 2. Mood Journal

**User Flow:**
1. User views mood entries in `MoodJournalFragment`
2. Taps FAB to add mood
3. Currently: Random emoji selected from predefined list
4. Mood added with timestamp
5. Entry appears in list with formatted date/time

**Data Flow:**
```
FAB Click → Random Mood → ViewModel.addMoodEntry() → SharedPreferences
                                      ↓
                                  Adapter ← RecyclerView
```

**Key Classes:**
- `MoodJournalFragment`: UI controller
- `MoodJournalViewModel`: Data management
- `MoodAdapter`: RecyclerView adapter
- `MoodEntry`: Data class (id, mood emoji, timestamp)

**Persistence:**
- Preference file: "mood_journal"
- Key: "mood_entries"
- Format: JSON array serialized with Gson
- Default data: 2 sample moods if none exist

**Date Formatting:**
- Pattern: "EEE, MMM d, yyyy h:mm a"
- Example: "Mon, Oct 6, 2025 3:30 PM"

### 3. Settings (Hydration Reminders)

**User Flow:**
1. User opens Settings fragment
2. Toggle switch to enable/disable reminders
3. Select interval from spinner (1-24 hours)
4. Settings saved automatically
5. WorkManager schedules/cancels periodic work

**Data Flow:**
```
User Input → SettingsFragment → SettingsViewModel
                                        ↓
                    SharedPreferences + WorkManager
                                        ↓
                              HydrationReminderWorker
                                        ↓
                                  Notification
```

**Key Classes:**
- `SettingsFragment`: UI controller
- `SettingsViewModel`: Settings management, WorkManager integration
- `HydrationReminderWorker`: Background worker for notifications

**WorkManager Configuration:**
- Work name: "hydration_reminder"
- Policy: `ExistingPeriodicWorkPolicy.REPLACE`
- Interval: User-selected (1-24 hours)
- Worker: `HydrationReminderWorker`

**Notification:**
- Channel ID: "hydration_reminder_channel"
- Channel name: "Hydration Reminder"
- Importance: Default
- Title: "Time to hydrate!"
- Text: "Don't forget to drink some water."
- Icon: `ic_habits` (placeholder)

## UI Components

### Layouts

1. **activity_main.xml**
   - ConstraintLayout
   - FrameLayout for fragment container
   - BottomNavigationView

2. **fragment_habit_tracker.xml**
   - RecyclerView for habits
   - FloatingActionButton for adding habits

3. **fragment_mood_journal.xml**
   - RecyclerView for mood entries
   - FloatingActionButton for adding moods

4. **fragment_settings.xml**
   - SwitchMaterial for reminder toggle
   - Spinner for interval selection

5. **item_habit.xml**
   - TextView for habit name
   - CheckBox for completion status

6. **item_mood.xml**
   - TextView for mood emoji
   - TextView for timestamp

7. **dialog_add_habit.xml**
   - EditText for habit name input

### Resources

**Drawables:**
- `ic_habits.xml`: Habits tab icon
- `ic_mood.xml`: Mood tab icon
- `ic_settings.xml`: Settings tab icon
- `ic_add.xml`: FAB icon
- Launcher icons (foreground, background)

**Themes:**
- `Theme.MoodTrackee`: Main app theme
- Night theme support in `values-night/`

**Strings:**
- `app_name`: "MoodTrackee"
- `title_habits`: "Habits"
- `title_mood`: "Mood"
- `title_settings`: "Settings"

## Data Persistence Strategy

### Current Implementation: SharedPreferences + Gson

**Advantages:**
- Simple implementation
- No additional dependencies
- Fast for small datasets
- Synchronous access

**Limitations:**
- Not scalable for large datasets
- No relational queries
- No migration support
- All data loaded into memory

### Recommended Migration: Room Database

For future enhancements, consider migrating to Room:

```kotlin
@Entity(tableName = "habits")
data class Habit(
    @PrimaryKey(autoGenerate = true) val id: Int,
    val name: String,
    var isCompleted: Boolean = false,
    val createdAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "mood_entries")
data class MoodEntry(
    @PrimaryKey(autoGenerate = true) val id: Int,
    val mood: String,
    val timestamp: Long,
    val notes: String? = null
)
```

## Testing Strategy

### Current Test Files

1. **ExampleUnitTest.kt** (app/src/test/)
   - Basic JUnit test
   - Package: `com.example.moodtrackee`

2. **ExampleInstrumentedTest.kt** (app/src/androidTest/)
   - Basic instrumented test
   - Package: `com.example.moodtrackee`

### Recommended Test Coverage

**Unit Tests:**
- ViewModel business logic
- Data model validation
- Date formatting utilities

**Instrumented Tests:**
- Fragment UI interactions
- RecyclerView functionality
- Dialog flows
- SharedPreferences persistence

**UI Tests (Espresso):**
- Navigation between fragments
- Adding/deleting habits
- Adding moods
- Settings configuration

## Known Issues & TODOs

### From Code Comments

1. **Mood Selection UI** (MoodJournalFragment.kt:34)
   ```kotlin
   // For now, we'll just add a random mood.
   // We can implement a proper emoji selector later.
   ```
   **Recommendation**: Implement emoji picker or mood selection buttons

2. **Water Icon** (HydrationReminderWorker.kt:34)
   ```kotlin
   .setSmallIcon(R.drawable.ic_habits) // Replace with a proper water icon later
   ```
   **Recommendation**: Add `ic_water.xml` drawable

### Potential Enhancements

1. **Analytics Dashboard**
   - Utilize MPAndroidChart for mood/habit trends
   - Weekly/monthly completion rates
   - Mood patterns over time

2. **Export/Import**
   - JSON export for backup
   - Import from file
   - Cloud sync (Firebase, Drive)

3. **Habit Streaks**
   - Track consecutive days
   - Achievements/badges
   - Streak notifications

4. **Rich Mood Entries**
   - Add notes to mood entries
   - Multiple moods per day
   - Mood intensity slider

5. **Habit Categories**
   - Group habits by category
   - Custom icons per habit
   - Category-based views

6. **Reminder Improvements**
   - Custom reminder messages
   - Different reminder types
   - Sound/vibration preferences

7. **Widgets**
   - Home screen widget for quick entry
   - Habit checklist widget
   - Mood tracker widget

## Performance Considerations

### Current Performance

- **Memory**: All habits and moods loaded into memory
- **UI**: RecyclerView for efficient list rendering
- **Persistence**: Synchronous SharedPreferences operations

### Optimization Opportunities

1. **Lazy Loading**
   - Load only recent mood entries
   - Paginate historical data

2. **Background Threading**
   - Move Gson serialization off main thread
   - Use Kotlin Coroutines for async operations

3. **ViewModel LiveData**
   - Use LiveData for reactive UI updates
   - Avoid manual adapter notifications

4. **Image Optimization**
   - Use vector drawables (already done)
   - Minimize launcher icon sizes

## Build Configuration

### Gradle Files

**Root build.gradle.kts:**
- Plugin management
- Kotlin version: 2.0.21
- AGP version: 8.7.3

**App build.gradle.kts:**
- compileSdk: 36
- minSdk: 24
- targetSdk: 36
- Java compatibility: 11

**gradle.properties:**
- Android build optimizations
- Kotlin incremental compilation

### ProGuard/R8

Currently using default ProGuard rules:
```gradle
proguardFiles(
    getDefaultProguardFile("proguard-android-optimize.txt"),
    "proguard-rules.pro"
)
```

**Important for release:**
- Keep Gson model classes
- Keep WorkManager worker classes
- Test minified build thoroughly

## Security Considerations

### Data Privacy

1. **Local Storage**: All data stored locally
2. **No Network**: App currently offline-only
3. **No Analytics**: No user tracking

### Permissions

**Current:**
- No special permissions required

**Future (if adding features):**
- `POST_NOTIFICATIONS`: For Android 13+ (API 33)
- `SCHEDULE_EXACT_ALARM`: For precise reminders
- `INTERNET`: If adding cloud sync

## Deployment Checklist

### Pre-Release

- [ ] Update version code/name in build.gradle.kts
- [ ] Test on multiple Android versions (24-36)
- [ ] Test on different screen sizes
- [ ] Replace placeholder water icon
- [ ] Improve mood selection UI
- [ ] Add proper app icon
- [ ] Write privacy policy (if needed)
- [ ] Test ProGuard release build
- [ ] Add crash reporting (Firebase Crashlytics)

### Release Configuration

```gradle
buildTypes {
    release {
        isMinifyEnabled = true
        isShrinkResources = true
        proguardFiles(...)
        signingConfig = signingConfigs.getByName("release")
    }
}
```

### Post-Release

- Monitor crash reports
- Gather user feedback
- Plan feature updates based on usage data
- Consider adding analytics (with user consent)

## Contributing Guidelines

### Code Style

- Follow Kotlin coding conventions
- Use meaningful variable names
- Add comments for complex logic
- Keep functions small and focused

### Git Workflow

1. Create feature branch from main
2. Make changes with clear commits
3. Test thoroughly
4. Submit pull request
5. Code review before merge

### Pull Request Template

```markdown
## Description
[Brief description of changes]

## Type of Change
- [ ] Bug fix
- [ ] New feature
- [ ] Breaking change
- [ ] Documentation update

## Testing
- [ ] Unit tests added/updated
- [ ] UI tests added/updated
- [ ] Manual testing completed

## Screenshots
[If applicable]
```

## Resources

### Android Documentation
- [ViewModel](https://developer.android.com/topic/libraries/architecture/viewmodel)
- [LiveData](https://developer.android.com/topic/libraries/architecture/livedata)
- [WorkManager](https://developer.android.com/topic/libraries/architecture/workmanager)
- [Material Design](https://material.io/develop/android)

### Libraries
- [Gson](https://github.com/google/gson)
- [MPAndroidChart](https://github.com/PhilJay/MPAndroidChart)

### Design Resources
- [Material Design Icons](https://fonts.google.com/icons)
- [Material Color Tool](https://material.io/resources/color/)
