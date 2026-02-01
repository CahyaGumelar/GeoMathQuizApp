package com.cahyagumelar.geomathquiz.ui.highscore

import android.os.Bundle
import android.view.View
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.cahyagumelar.geomathquiz.R
import com.cahyagumelar.geomathquiz.data.database.AppDatabase
import com.cahyagumelar.geomathquiz.data.repository.ScoreRepository
import com.cahyagumelar.geomathquiz.databinding.ActivityHighScoreBinding
import com.cahyagumelar.geomathquiz.utils.Constants
import com.cahyagumelar.geomathquiz.viewmodel.ScoreViewModel

class HighScoreActivity : AppCompatActivity() {
    private lateinit var binding: ActivityHighScoreBinding
    private lateinit var adapter: HighScoreAdapter

    private val viewModel: ScoreViewModel by viewModels {
        object : ViewModelProvider.Factory {
            override fun <T : ViewModel> create(modelClass: Class<T>): T {
                val database = AppDatabase.getDatabase(applicationContext)
                val repository = ScoreRepository(database.scoreDao())
                @Suppress("UNCHECKED_CAST")
                return ScoreViewModel(repository) as T
            }
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityHighScoreBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupRecyclerView()
        setupListeners()
        loadAllScores()
    }

    private fun setupRecyclerView() {
        adapter = HighScoreAdapter(emptyList())
        binding.rvHighScore.adapter = adapter
    }

    private fun setupListeners() {
        binding.btnBack.setOnClickListener {
            finish()
        }

        binding.chipGroup.setOnCheckedChangeListener { _, checkedId ->
            when (checkedId) {
                R.id.chipAll -> loadAllScores()
                R.id.chipBangunDatar -> loadScoresByCategory(Constants.CATEGORY_BANGUN_DATAR)
                R.id.chipBangunRuang -> loadScoresByCategory(Constants.CATEGORY_BANGUN_RUANG)
            }
        }
    }

    private fun loadAllScores() {
        viewModel.getTopScores().observe(this) { scores ->
            if (scores.isEmpty()) {
                binding.rvHighScore.visibility = View.GONE
                binding.emptyState.visibility = View.VISIBLE
            } else {
                binding.rvHighScore.visibility = View.VISIBLE
                binding.emptyState.visibility = View.GONE
                adapter.updateScores(scores)
            }
        }
    }

    private fun loadScoresByCategory(category: String) {
        viewModel.getTopScoresByCategory(category).observe(this) { scores ->
            if (scores.isEmpty()) {
                binding.rvHighScore.visibility = View.GONE
                binding.emptyState.visibility = View.VISIBLE
            } else {
                binding.rvHighScore.visibility = View.VISIBLE
                binding.emptyState.visibility = View.GONE
                adapter.updateScores(scores)
            }
        }
    }
}