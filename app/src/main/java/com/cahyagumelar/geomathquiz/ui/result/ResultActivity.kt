package com.cahyagumelar.geomathquiz.ui.result

import android.content.Intent
import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.cahyagumelar.geomathquiz.data.database.AppDatabase
import com.cahyagumelar.geomathquiz.data.entity.Score
import com.cahyagumelar.geomathquiz.data.repository.ScoreRepository
import com.cahyagumelar.geomathquiz.databinding.ActivityResultBinding
import com.cahyagumelar.geomathquiz.ui.main.MainActivity
import com.cahyagumelar.geomathquiz.ui.quiz.QuizActivity
import com.cahyagumelar.geomathquiz.utils.Constants
import com.cahyagumelar.geomathquiz.utils.SessionManager
import com.cahyagumelar.geomathquiz.viewmodel.ScoreViewModel

class ResultActivity : AppCompatActivity() {
    private lateinit var binding: ActivityResultBinding
    private lateinit var sessionManager: SessionManager
    private var category: String = ""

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
        binding = ActivityResultBinding.inflate(layoutInflater)
        setContentView(binding.root)

        sessionManager = SessionManager(this)

        category = intent.getStringExtra(Constants.EXTRA_CATEGORY) ?: ""
        val score = intent.getIntExtra(Constants.EXTRA_SCORE, 0)
        val correct = intent.getIntExtra(Constants.EXTRA_CORRECT, 0)
        val wrong = intent.getIntExtra(Constants.EXTRA_WRONG, 0)
        val total = intent.getIntExtra(Constants.EXTRA_TOTAL, 10)

        displayResult(score, correct, wrong, total)
        saveScore(score, correct, wrong, total)
        setupListeners()
    }

    private fun displayResult(score: Int, correct: Int, wrong: Int, total: Int) {
        binding.tvScore.text = score.toString()
        binding.tvCorrect.text = correct.toString()
        binding.tvWrong.text = wrong.toString()

        // Update trophy based on score
        binding.tvTrophy.text = when {
            score >= 90 -> "🥇"
            score >= 75 -> "🥈"
            score >= 60 -> "🥉"
            else -> "🏆"
        }

        // Update message based on score
        binding.tvMessage.text = when {
            score >= 90 -> "Luar biasa! Kamu hebat!"
            score >= 75 -> "Bagus sekali! Pertahankan!"
            score >= 60 -> "Bagus! Terus belajar ya!"
            else -> "Semangat! Coba lagi!"
        }
    }

    private fun saveScore(score: Int, correct: Int, wrong: Int, total: Int) {
        val userId = sessionManager.getUserId()
        val username = sessionManager.getUsername()

        val scoreEntity = Score(
            userId = userId,
            username = username,
            category = category,
            score = score,
            totalQuestions = total,
            correctAnswers = correct,
            wrongAnswers = wrong
        )

        viewModel.insertScore(scoreEntity)
    }

    private fun setupListeners() {
        binding.btnBackToMenu.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP
            startActivity(intent)
            finish()
        }

        binding.btnRetry.setOnClickListener {
            val intent = Intent(this, QuizActivity::class.java)
            intent.putExtra(Constants.EXTRA_CATEGORY, category)
            startActivity(intent)
            finish()
        }
    }

    override fun onBackPressed() {
        val intent = Intent(this, MainActivity::class.java)
        intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP
        startActivity(intent)
        finish()
    }
}