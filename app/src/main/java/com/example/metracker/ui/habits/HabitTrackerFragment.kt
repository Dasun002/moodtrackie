package com.example.metracker.ui.habits

import android.app.AlertDialog
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.EditText
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.metracker.R
import com.example.metracker.data.Habit
import com.example.metracker.ui.habits.adapters.HabitAdapter
import com.google.android.material.floatingactionbutton.FloatingActionButton

class HabitTrackerFragment : Fragment() {

    private lateinit var viewModel: HabitsViewModel
    private lateinit var habitAdapter: HabitAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_habit_tracker, container, false)

        viewModel = ViewModelProvider(this).get(HabitsViewModel::class.java)

        val habitsRecyclerView: RecyclerView = view.findViewById(R.id.habits_recycler_view)
        habitAdapter = HabitAdapter(viewModel.habits, 
            onHabitClicked = { habit ->
                viewModel.toggleHabitCompleted(habit)
                val habitIndex = viewModel.habits.indexOf(habit)
                if (habitIndex != -1) {
                    habitAdapter.notifyItemChanged(habitIndex)
                }
            },
            onEditClicked = { habit ->
                showEditHabitDialog(habit)
            },
            onDeleteClicked = { habit ->
                showDeleteConfirmationDialog(habit)
            }
        )

        habitsRecyclerView.adapter = habitAdapter
        habitsRecyclerView.layoutManager = LinearLayoutManager(requireContext())

        val addHabitFab: FloatingActionButton = view.findViewById(R.id.add_habit_fab)
        addHabitFab.setOnClickListener {
            showAddHabitDialog()
        }

        return view
    }

    private fun showAddHabitDialog() {
        val builder = AlertDialog.Builder(requireContext())
        val inflater = requireActivity().layoutInflater
        val dialogView = inflater.inflate(R.layout.dialog_add_habit, null)
        val habitNameInput = dialogView.findViewById<EditText>(R.id.habit_name_input)

        builder.setView(dialogView)
            .setTitle("Add a new habit")
            .setPositiveButton("Add") { dialog, which ->
                val habitName = habitNameInput.text.toString()
                if (habitName.isNotEmpty()) {
                    viewModel.addHabit(habitName)
                    habitAdapter.notifyItemInserted(viewModel.habits.size - 1)
                }
            }
            .setNegativeButton("Cancel") { dialog, which ->
                dialog.cancel()
            }

        builder.create().show()
    }

    private fun showEditHabitDialog(habit: Habit) {
        val builder = AlertDialog.Builder(requireContext())
        val inflater = requireActivity().layoutInflater
        val dialogView = inflater.inflate(R.layout.dialog_edit_habit, null)
        val habitNameInput = dialogView.findViewById<EditText>(R.id.habit_name_input)
        
        habitNameInput.setText(habit.name)

        builder.setView(dialogView)
            .setTitle("Edit habit")
            .setPositiveButton("Save") { dialog, which ->
                val habitName = habitNameInput.text.toString()
                if (habitName.isNotEmpty()) {
                    viewModel.editHabit(habit, habitName)
                    val habitIndex = viewModel.habits.indexOf(habit)
                    if (habitIndex != -1) {
                        habitAdapter.notifyItemChanged(habitIndex)
                    }
                }
            }
            .setNegativeButton("Cancel") { dialog, which ->
                dialog.cancel()
            }

        builder.create().show()
    }

    private fun showDeleteConfirmationDialog(habit: Habit) {
        AlertDialog.Builder(requireContext())
            .setTitle("Delete Habit")
            .setMessage("Are you sure you want to delete this habit?")
            .setPositiveButton("Delete") { _, _ ->
                val habitIndex = viewModel.habits.indexOf(habit)
                if (habitIndex != -1) {
                    viewModel.deleteHabit(habit)
                    habitAdapter.notifyItemRemoved(habitIndex)
                }
            }
            .setNegativeButton("Cancel", null)
            .show()
    }
}