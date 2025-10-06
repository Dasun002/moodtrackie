package com.example.metracker.ui.habits

import android.app.Application
import android.content.Context
import androidx.lifecycle.AndroidViewModel
import com.example.metracker.data.Habit
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

class HabitsViewModel(application: Application) : AndroidViewModel(application) {

    private val _habits = mutableListOf<Habit>()
    val habits: List<Habit> = _habits

    private val sharedPreferences = application.getSharedPreferences("habit_tracker", Context.MODE_PRIVATE)
    private val gson = Gson()

    init {
        loadHabits()
    }

    fun addHabit(habitName: String) {
        val newId = (_habits.maxOfOrNull { it.id } ?: 0) + 1
        _habits.add(Habit(id = newId, name = habitName))
        saveHabits()
    }

    fun deleteHabit(habit: Habit) {
        _habits.remove(habit)
        saveHabits()
    }

    fun editHabit(habit: Habit, newName: String) {
        habit.name = newName
        saveHabits()
    }

    fun toggleHabitCompleted(habit: Habit) {
        habit.isCompleted = !habit.isCompleted
        saveHabits()
    }

    private fun saveHabits() {
        val json = gson.toJson(_habits)
        sharedPreferences.edit().putString("habits", json).apply()
    }

    private fun loadHabits() {
        val json = sharedPreferences.getString("habits", null)
        if (json != null) {
            val type = object : TypeToken<MutableList<Habit>>() {}.type
            _habits.clear()
            _habits.addAll(gson.fromJson(json, type))
        } else {
            // Add some dummy data if no data is saved
            _habits.add(Habit(1, "Drink 8 glasses of water"))
            _habits.add(Habit(2, "Meditate for 10 minutes"))
            _habits.add(Habit(3, "Walk 10,000 steps"))
        }
    }
}