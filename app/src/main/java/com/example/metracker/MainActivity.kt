package com.example.metracker

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import androidx.fragment.app.Fragment
import com.example.metracker.R
import com.example.metracker.ui.habits.HabitTrackerFragment
import com.example.metracker.ui.mood.MoodJournalFragment
import com.example.metracker.ui.settings.SettingsFragment
import com.google.android.material.bottomnavigation.BottomNavigationView

class MainActivity : AppCompatActivity() {

    private val habitTrackerFragment = HabitTrackerFragment()
    private val moodJournalFragment = MoodJournalFragment()
    private val settingsFragment = SettingsFragment()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val bottomNavigation: BottomNavigationView = findViewById(R.id.bottom_navigation)

        if (savedInstanceState == null) {
            openFragment(habitTrackerFragment)
        }

        bottomNavigation.setOnItemSelectedListener {
            when(it.itemId) {
                R.id.navigation_habits -> {
                    openFragment(habitTrackerFragment)
                    true
                }
                R.id.navigation_mood -> {
                    openFragment(moodJournalFragment)
                    true
                }
                R.id.navigation_settings -> {
                    openFragment(settingsFragment)
                    true
                }
                else -> false
            }
        }
    }

    private fun openFragment(fragment: Fragment) {
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragment_container, fragment)
            .commit()
    }
}