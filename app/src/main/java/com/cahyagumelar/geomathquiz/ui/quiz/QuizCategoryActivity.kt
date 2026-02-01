package com.cahyagumelar.geomathquiz.ui.quiz

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.cahyagumelar.geomathquiz.databinding.ActivityQuizCategoryBinding
import com.cahyagumelar.geomathquiz.utils.Constants

class QuizCategoryActivity : AppCompatActivity() {
    private lateinit var binding: ActivityQuizCategoryBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityQuizCategoryBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupListeners()
    }

    private fun setupListeners() {
        binding.btnBack.setOnClickListener {
            finish()
        }

        binding.cardBangunDatar.setOnClickListener {
            startQuiz(Constants.CATEGORY_BANGUN_DATAR)
        }

        binding.cardBangunRuang.setOnClickListener {
            startQuiz(Constants.CATEGORY_BANGUN_RUANG)
        }
    }

    private fun startQuiz(category: String) {
        val intent = Intent(this, QuizActivity::class.java)
        intent.putExtra(Constants.EXTRA_CATEGORY, category)
        startActivity(intent)
    }
}