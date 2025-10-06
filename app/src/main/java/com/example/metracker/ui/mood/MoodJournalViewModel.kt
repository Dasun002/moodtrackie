package com.example.metracker.ui.mood

import android.app.Application
import android.content.Context
import androidx.lifecycle.AndroidViewModel
import com.example.metracker.data.MoodEntry
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import java.util.Date

class MoodJournalViewModel(application: Application) : AndroidViewModel(application) {

    private val _moodEntries = mutableListOf<MoodEntry>()
    val moodEntries: List<MoodEntry> = _moodEntries

    private val sharedPreferences = application.getSharedPreferences("mood_journal", Context.MODE_PRIVATE)
    private val gson = Gson()

    init {
        loadMoodEntries()
    }

    fun addMoodEntry(mood: String) {
        _moodEntries.add(MoodEntry(_moodEntries.size + 1, mood))
        saveMoodEntries()
    }

    private fun saveMoodEntries() {
        val json = gson.toJson(_moodEntries)
        sharedPreferences.edit().putString("mood_entries", json).apply()
    }

    private fun loadMoodEntries() {
        val json = sharedPreferences.getString("mood_entries", null)
        if (json != null) {
            val type = object : TypeToken<MutableList<MoodEntry>>() {}.type
            _moodEntries.clear()
            _moodEntries.addAll(gson.fromJson(json, type))
        } else {
            // Add some dummy data if no data is saved
            _moodEntries.add(MoodEntry(1, "😊", Date(System.currentTimeMillis() - 86400000)))
            _moodEntries.add(MoodEntry(2, "😐", Date()))
        }
    }
}