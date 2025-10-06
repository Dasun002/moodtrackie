package com.example.metracker.ui.mood

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.metracker.R
import com.example.metracker.ui.mood.adapters.MoodAdapter
import com.google.android.material.floatingactionbutton.FloatingActionButton

class MoodJournalFragment : Fragment() {

    private lateinit var viewModel: MoodJournalViewModel
    private lateinit var moodAdapter: MoodAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_mood_journal, container, false)

        viewModel = ViewModelProvider(this).get(MoodJournalViewModel::class.java)

        val moodRecyclerView: RecyclerView = view.findViewById(R.id.mood_recycler_view)
        moodAdapter = MoodAdapter(viewModel.moodEntries)

        moodRecyclerView.adapter = moodAdapter
        moodRecyclerView.layoutManager = LinearLayoutManager(requireContext())

        val addMoodFab: FloatingActionButton = view.findViewById(R.id.add_mood_fab)
        addMoodFab.setOnClickListener {
            // For now, we'll just add a random mood. We can implement a proper emoji selector later.
            val randomMood = listOf("😊", "😂", "😢", "😠", "😍").random()
            viewModel.addMoodEntry(randomMood)
            moodAdapter.notifyDataSetChanged()
        }

        return view
    }
}