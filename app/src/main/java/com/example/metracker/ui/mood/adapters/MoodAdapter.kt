package com.example.metracker.ui.mood.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.metracker.R
import com.example.metracker.data.MoodEntry
import java.text.SimpleDateFormat
import java.util.Locale

class MoodAdapter(
    private val moodEntries: List<MoodEntry>
) : RecyclerView.Adapter<MoodAdapter.MoodViewHolder>() {

    private val dateFormatter = SimpleDateFormat("EEE, MMM d, yyyy h:mm a", Locale.getDefault())

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MoodViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_mood, parent, false)
        return MoodViewHolder(view)
    }

    override fun onBindViewHolder(holder: MoodViewHolder, position: Int) {
        val moodEntry = moodEntries[position]
        holder.moodEmoji.text = moodEntry.mood
        holder.moodTimestamp.text = dateFormatter.format(moodEntry.timestamp)
    }

    override fun getItemCount() = moodEntries.size

    class MoodViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val moodEmoji: TextView = itemView.findViewById(R.id.mood_emoji)
        val moodTimestamp: TextView = itemView.findViewById(R.id.mood_timestamp)
    }
}