package com.example.metracker.ui.settings

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.Spinner
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import com.example.metracker.R
import com.google.android.material.switchmaterial.SwitchMaterial

class SettingsFragment : Fragment() {

    private lateinit var viewModel: SettingsViewModel

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_settings, container, false)

        viewModel = ViewModelProvider(this).get(SettingsViewModel::class.java)

        val reminderSwitch: SwitchMaterial = view.findViewById(R.id.hydration_reminder_switch)
        val intervalSpinner: Spinner = view.findViewById(R.id.reminder_interval_spinner)

        // Set up the spinner
        val intervals = arrayOf(1, 2, 3, 4, 6, 8, 12, 24) // in hours
        val adapter = ArrayAdapter(requireContext(), android.R.layout.simple_spinner_dropdown_item, intervals.map { "$it hours" })
        intervalSpinner.adapter = adapter

        // Set the initial state of the UI
        reminderSwitch.isChecked = viewModel.isHydrationReminderEnabled()
        val currentInterval = viewModel.getHydrationReminderInterval()
        val currentIntervalIndex = intervals.indexOf(currentInterval.toInt())
        if (currentIntervalIndex != -1) {
            intervalSpinner.setSelection(currentIntervalIndex)
        }

        // Set listeners
        reminderSwitch.setOnCheckedChangeListener { _, isChecked ->
            val selectedInterval = intervals[intervalSpinner.selectedItemPosition].toLong()
            viewModel.setHydrationReminder(isChecked, selectedInterval)
        }

        return view
    }
}