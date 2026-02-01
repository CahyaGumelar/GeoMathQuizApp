package com.cahyagumelar.geomathquiz.ui.quiz

import android.content.Intent
import android.os.Bundle
import android.os.CountDownTimer
import android.view.ViewGroup
import android.widget.LinearLayout
import android.widget.RadioButton
import android.widget.TextView
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import com.cahyagumelar.geomathquiz.R
import com.cahyagumelar.geomathquiz.databinding.ActivityQuizBinding
import com.cahyagumelar.geomathquiz.ui.result.ResultActivity
import com.cahyagumelar.geomathquiz.utils.Constants
import com.cahyagumelar.geomathquiz.utils.Question
import com.cahyagumelar.geomathquiz.viewmodel.QuizViewModel

class QuizActivity : AppCompatActivity() {
    private lateinit var binding: ActivityQuizBinding
    private val viewModel: QuizViewModel by viewModels()
    private var category: String = ""
    private var timer: CountDownTimer? = null
    private var currentQuestions: List<Question> = emptyList()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityQuizBinding.inflate(layoutInflater)
        setContentView(binding.root)

        category = intent.getStringExtra(Constants.EXTRA_CATEGORY) ?: ""

        setupViewModel()
        setupListeners()
        startTimer()
    }

    private fun setupViewModel() {
        viewModel.generateQuestions(category)

        viewModel.questions.observe(this) { questions ->
            currentQuestions = questions
            updateQuestion()
        }

        viewModel.currentQuestionIndex.observe(this) {
            updateQuestion()
        }

        viewModel.timeLeft.observe(this) { timeLeft ->
            updateTimer(timeLeft)
        }
    }

    private fun setupListeners() {
        binding.btnPrevious.setOnClickListener {
            viewModel.previousQuestion()
        }

        binding.btnNext.setOnClickListener {
            viewModel.nextQuestion()
        }

        binding.btnSubmit.setOnClickListener {
            submitAnswer()
        }
    }

    private fun updateQuestion() {
        val index = viewModel.currentQuestionIndex.value ?: 0
        if (currentQuestions.isEmpty() || index >= currentQuestions.size) return

        val question = currentQuestions[index]

        // Update question number
        binding.tvQuestionNumber.text = "${index + 1}/${currentQuestions.size}"
        binding.tvQuestionLabel.text = "Soal #${index + 1}"

        // Update progress
        val progress = ((index.toFloat() / currentQuestions.size.toFloat()) * 100).toInt()
        binding.progressBar.progress = progress

        // Update question text
        binding.tvQuestion.text = question.questionText
        binding.tvFormula.text = "💡 ${question.formula}"

        // Update parameters
        binding.paramsContainer.removeAllViews()
        question.params.forEach { (key, value) ->
            val paramView = layoutInflater.inflate(
                android.R.layout.simple_list_item_2,
                binding.paramsContainer,
                false
            )
            paramView.findViewById<TextView>(android.R.id.text1).apply {
                text = key.replace("_", "-").capitalize()
                setTextColor(ContextCompat.getColor(this@QuizActivity, R.color.gray_600))
            }
            paramView.findViewById<TextView>(android.R.id.text2).apply {
                text = value.toString()
                setTextColor(ContextCompat.getColor(this@QuizActivity, R.color.gray_800))
            }
            binding.paramsContainer.addView(paramView)
        }

        // Update options
        binding.optionsGroup.removeAllViews()
        question.options.forEachIndexed { idx, option ->
            val radioButton = RadioButton(this).apply {
                id = idx
                text = option.toString()
                textSize = 14f
                setTextColor(ContextCompat.getColor(this@QuizActivity, R.color.gray_800))
                setPadding(32, 24, 32, 24)

                val params = LinearLayout.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT,
                    ViewGroup.LayoutParams.WRAP_CONTENT
                )
                params.bottomMargin = 16
                layoutParams = params
            }
            binding.optionsGroup.addView(radioButton)
        }

        // Check if already answered
        val userAnswers = viewModel.userAnswers.value ?: mapOf()
        val previousAnswer = userAnswers[question.id]
        if (previousAnswer != null) {
            val optionIndex = question.options.indexOf(previousAnswer)
            if (optionIndex >= 0) {
                binding.optionsGroup.check(optionIndex)
            }
        } else {
            binding.optionsGroup.clearCheck()
        }

        // Update navigation buttons
        binding.btnPrevious.isEnabled = index > 0
        binding.btnNext.isEnabled = index < currentQuestions.size - 1
    }

    private fun submitAnswer() {
        val selectedId = binding.optionsGroup.checkedRadioButtonId
        if (selectedId == -1) {
            Toast.makeText(this, "Pilih jawaban terlebih dahulu!", Toast.LENGTH_SHORT).show()
            return
        }

        val index = viewModel.currentQuestionIndex.value ?: 0
        val question = currentQuestions[index]
        val selectedAnswer = question.options[selectedId]

        viewModel.submitAnswer(question.id, selectedAnswer)

        // Check if it's the last question
        if (index == currentQuestions.size - 1) {
            finishQuiz()
        } else {
            viewModel.nextQuestion()
        }
    }

    private fun startTimer() {
        timer = object : CountDownTimer(300000, 1000) { // 5 minutes
            override fun onTick(millisUntilFinished: Long) {
                viewModel.decrementTime()
            }

            override fun onFinish() {
                finishQuiz()
            }
        }.start()
    }

    private fun updateTimer(seconds: Int) {
        val minutes = seconds / 60
        val secs = seconds % 60
        binding.tvTimer.text = String.format("%02d:%02d", minutes, secs)

        if (seconds <= 60) {
            binding.tvTimer.setTextColor(ContextCompat.getColor(this, R.color.red_500))
        }
    }

    private fun finishQuiz() {
        timer?.cancel()

        val (score, correct, wrong) = viewModel.calculateScore()

        val intent = Intent(this, ResultActivity::class.java).apply {
            putExtra(Constants.EXTRA_CATEGORY, category)
            putExtra(Constants.EXTRA_SCORE, score)
            putExtra(Constants.EXTRA_CORRECT, correct)
            putExtra(Constants.EXTRA_WRONG, wrong)
            putExtra(Constants.EXTRA_TOTAL, currentQuestions.size)
        }

        startActivity(intent)
        finish()
    }

    override fun onBackPressed() {
        AlertDialog.Builder(this)
            .setTitle("Konfirmasi")
            .setMessage("Apakah Anda yakin ingin keluar? Progress quiz akan hilang.")
            .setPositiveButton("Ya") { _, _ ->
                super.onBackPressed()
            }
            .setNegativeButton("Tidak", null)
            .show()
    }

    override fun onDestroy() {
        timer?.cancel()
        super.onDestroy()
    }
}