# MoodTrackee - Developer Quick Reference

## 🚀 Quick Commands

### Build & Run
```bash
# Clean build
./gradlew clean

# Build debug APK
./gradlew assembleDebug

# Build release APK
./gradlew assembleRelease

# Install on connected device
./gradlew installDebug

# Run unit tests
./gradlew test

# Run instrumented tests
./gradlew connectedAndroidTest

# List all tasks
./gradlew tasks
```

## 📱 App Components Quick Reference

### MainActivity
- **Location**: `app/src/main/java/com/example/metracker/MainActivity.kt`
- **Purpose**: Entry point, manages bottom navigation
- **Navigation Items**: Habits, Mood, Settings

### Fragments

| Fragment | ViewModel | Purpose | Layout |
|----------|-----------|---------|--------|
| HabitTrackerFragment | HabitsViewModel | Manage habits | fragment_habit_tracker.xml |
| MoodJournalFragment | MoodJournalViewModel | Track moods | fragment_mood_journal.xml |
| SettingsFragment | SettingsViewModel | App settings | fragment_settings.xml |

### Data Models

```kotlin
// Habit
data class Habit(
    val id: Int,
    val name: String,
    var isCompleted: Boolean = false
)

// MoodEntry
data class MoodEntry(
    val id: Int,
    val mood: String,
    val timestamp: Date = Date()
)
```

### SharedPreferences Keys

| Feature | Preference File | Key | Data Format |
|---------|----------------|-----|-------------|
| Habits | "habit_tracker" | "habits" | JSON array of Habit |
| Moods | "mood_journal" | "mood_entries" | JSON array of MoodEntry |
| Reminder Enabled | "settings" | "hydration_reminder_enabled" | Boolean |
| Reminder Interval | "settings" | "hydration_reminder_interval" | Long (hours) |

## 🎨 UI Resources

### Important IDs

**Activity Main:**
- `fragment_container` - FrameLayout for fragments
- `bottom_navigation` - BottomNavigationView

**Habit Tracker:**
- `habits_recycler_view` - RecyclerView for habits
- `add_habit_fab` - FloatingActionButton
- `habit_name_input` - EditText in add dialog

**Mood Journal:**
- `mood_recycler_view` - RecyclerView for moods
- `add_mood_fab` - FloatingActionButton

**Settings:**
- `hydration_reminder_switch` - SwitchMaterial
- `reminder_interval_spinner` - Spinner

**Item Layouts:**
- `habit_name` - TextView in item_habit.xml
- `habit_completed_checkbox` - CheckBox in item_habit.xml
- `mood_emoji` - TextView in item_mood.xml
- `mood_timestamp` - TextView in item_mood.xml

### Navigation Menu IDs
- `navigation_habits` - Habits tab
- `navigation_mood` - Mood tab
- `navigation_settings` - Settings tab

## 🔧 Common Code Patterns

### Adding Data to SharedPreferences

```kotlin
// In ViewModel
private val sharedPreferences = application.getSharedPreferences("pref_name", Context.MODE_PRIVATE)
private val gson = Gson()

private fun saveData() {
    val json = gson.toJson(dataList)
    sharedPreferences.edit().putString("key", json).apply()
}
```

### Loading Data from SharedPreferences

```kotlin
private fun loadData() {
    val json = sharedPreferences.getString("key", null)
    if (json != null) {
        val type = object : TypeToken<MutableList<DataClass>>() {}.type
        dataList.clear()
        dataList.addAll(gson.fromJson(json, type))
    }
}
```

### RecyclerView Setup

```kotlin
// In Fragment
val recyclerView: RecyclerView = view.findViewById(R.id.recycler_view)
adapter = CustomAdapter(viewModel.data, onItemClick)
recyclerView.adapter = adapter
recyclerView.layoutManager = LinearLayoutManager(requireContext())
```

### Updating RecyclerView

```kotlin
// After data change
adapter.notifyDataSetChanged() // Refresh all

// Or specific item
adapter.notifyItemInserted(position)
adapter.notifyItemChanged(position)
adapter.notifyItemRemoved(position)
```

### Dialog Creation

```kotlin
AlertDialog.Builder(requireContext())
    .setTitle("Title")
    .setMessage("Message")
    .setPositiveButton("OK") { dialog, which ->
        // Handle positive action
    }
    .setNegativeButton("Cancel", null)
    .show()
```

### WorkManager Setup

```kotlin
// Schedule periodic work
val workRequest = PeriodicWorkRequestBuilder<YourWorker>(
    interval, TimeUnit.HOURS
).build()

workManager.enqueueUniquePeriodicWork(
    "work_name",
    ExistingPeriodicWorkPolicy.REPLACE,
    workRequest
)

// Cancel work
workManager.cancelUniqueWork("work_name")
```

## 🐛 Debugging Tips

### Logcat Filters

```kotlin
// Add to code
Log.d("TAG", "Debug message")
Log.e("TAG", "Error message", exception)

// Logcat filter
tag:TAG

// Filter by package
package:com.example.metracker
```

### Common Issues

**App crashes on data load:**
```bash
# Check SharedPreferences
adb shell run-as com.example.metracker cat shared_prefs/habit_tracker.xml
```

**Notification not showing:**
```kotlin
// Check notification permission (Android 13+)
if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
    // Request POST_NOTIFICATIONS permission
}
```

**RecyclerView not updating:**
```kotlin
// Make sure you're calling
adapter.notifyDataSetChanged()
// Or use DiffUtil for better performance
```

## 📦 Adding New Dependencies

1. Edit `gradle/libs.versions.toml`:

```toml
[versions]
newLib = "1.0.0"

[libraries]
new-library = { group = "com.example", name = "library", version.ref = "newLib" }
```

2. Add to `app/build.gradle.kts`:

```kotlin
dependencies {
    implementation(libs.new.library)
}
```

3. Sync Gradle files

## 🧪 Testing Checklist

### Manual Testing

- [ ] Add/delete habits
- [ ] Toggle habit completion
- [ ] Add mood entries
- [ ] Enable/disable reminders
- [ ] Change reminder interval
- [ ] Rotate device (test data persistence)
- [ ] Kill and restart app
- [ ] Test on different Android versions
- [ ] Test in dark mode
- [ ] Test on different screen sizes

### Unit Test Example

```kotlin
@Test
fun addHabit_increasesListSize() {
    val viewModel = HabitsViewModel(application)
    val initialSize = viewModel.habits.size
    viewModel.addHabit("Test Habit")
    assertEquals(initialSize + 1, viewModel.habits.size)
}
```

## 📋 Release Checklist

### Pre-Release
- [ ] Update version code in `app/build.gradle.kts`
- [ ] Update version name in `app/build.gradle.kts`
- [ ] Test on multiple devices
- [ ] Test all features thoroughly
- [ ] Check ProGuard rules
- [ ] Update changelog
- [ ] Create release notes

### Build Release
```bash
# Generate release APK
./gradlew assembleRelease

# Output location:
# app/build/outputs/apk/release/app-release.apk
```

### Post-Release
- [ ] Tag release in Git
- [ ] Upload to Play Store
- [ ] Monitor crash reports
- [ ] Monitor user reviews

## 🔐 Security Notes

### DO NOT commit:
- Keystore files
- Passwords
- API keys
- User data

### Add to .gitignore:
```
*.jks
*.keystore
local.properties
secrets.properties
```

## 📚 Useful Android Studio Shortcuts

| Action | Windows/Linux | Mac |
|--------|--------------|-----|
| Build Project | Ctrl+F9 | Cmd+F9 |
| Run | Shift+F10 | Ctrl+R |
| Debug | Shift+F9 | Ctrl+D |
| Find Class | Ctrl+N | Cmd+O |
| Find File | Ctrl+Shift+N | Cmd+Shift+O |
| Refactor Rename | Shift+F6 | Shift+F6 |
| Extract Method | Ctrl+Alt+M | Cmd+Alt+M |
| Format Code | Ctrl+Alt+L | Cmd+Alt+L |

## 🌐 External Resources

### Official Docs
- [Android Developers](https://developer.android.com/)
- [Kotlin Docs](https://kotlinlang.org/docs/)
- [Material Design](https://material.io/develop/android)

### Libraries
- [Gson](https://github.com/google/gson)
- [WorkManager](https://developer.android.com/topic/libraries/architecture/workmanager)
- [MPAndroidChart](https://github.com/PhilJay/MPAndroidChart)

### Tools
- [Android Asset Studio](http://romannurik.github.io/AndroidAssetStudio/)
- [Material Color Tool](https://material.io/resources/color/)
- [JSON Formatter](https://jsonformatter.org/)

## 📞 Getting Help

1. Check existing documentation (README.md, DOCUMENTATION.md)
2. Search Android Developers documentation
3. Check Stack Overflow
4. Review GitHub Issues
5. Ask in team chat/review

---

**Quick Tip**: Keep this reference handy while developing! 📌
