package com.example.metracker.ui.habits.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.CheckBox
import android.widget.ImageButton
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.metracker.R
import com.example.metracker.data.Habit

class HabitAdapter(
    private val habits: List<Habit>,
    private val onHabitClicked: (Habit) -> Unit,
    private val onEditClicked: (Habit) -> Unit,
    private val onDeleteClicked: (Habit) -> Unit
) : RecyclerView.Adapter<HabitAdapter.HabitViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): HabitViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_habit, parent, false)
        return HabitViewHolder(view)
    }

    override fun onBindViewHolder(holder: HabitViewHolder, position: Int) {
        val habit = habits[position]
        holder.habitName.text = habit.name
        holder.habitCompleted.isChecked = habit.isCompleted
        holder.habitCompleted.setOnCheckedChangeListener { _, _ ->
            onHabitClicked(habit)
        }
        holder.editButton.setOnClickListener {
            onEditClicked(habit)
        }
        holder.deleteButton.setOnClickListener {
            onDeleteClicked(habit)
        }
    }

    override fun getItemCount() = habits.size

    class HabitViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val habitName: TextView = itemView.findViewById(R.id.habit_name)
        val habitCompleted: CheckBox = itemView.findViewById(R.id.habit_completed_checkbox)
        val editButton: ImageButton = itemView.findViewById(R.id.edit_button)
        val deleteButton: ImageButton = itemView.findViewById(R.id.delete_button)
    }
}