package com.example.metracker.ui.settings

import android.app.Application
import android.content.Context
import androidx.lifecycle.AndroidViewModel
import androidx.work.ExistingPeriodicWorkPolicy
import androidx.work.PeriodicWorkRequestBuilder
import androidx.work.WorkManager
import com.example.metracker.workers.HydrationReminderWorker
import java.util.concurrent.TimeUnit

class SettingsViewModel(application: Application) : AndroidViewModel(application) {

    private val sharedPreferences = application.getSharedPreferences("settings", Context.MODE_PRIVATE)
    private val workManager = WorkManager.getInstance(application)

    fun setHydrationReminder(enabled: Boolean, intervalHours: Long) {
        sharedPreferences.edit().putBoolean("hydration_reminder_enabled", enabled).apply()
        sharedPreferences.edit().putLong("hydration_reminder_interval", intervalHours).apply()

        if (enabled) {
            val workRequest = PeriodicWorkRequestBuilder<HydrationReminderWorker>(intervalHours, TimeUnit.HOURS).build()
            workManager.enqueueUniquePeriodicWork(
                "hydration_reminder",
                ExistingPeriodicWorkPolicy.REPLACE,
                workRequest
            )
        } else {
            workManager.cancelUniqueWork("hydration_reminder")
        }
    }

    fun isHydrationReminderEnabled(): Boolean {
        return sharedPreferences.getBoolean("hydration_reminder_enabled", false)
    }

    fun getHydrationReminderInterval(): Long {
        return sharedPreferences.getLong("hydration_reminder_interval", 1)
    }
}