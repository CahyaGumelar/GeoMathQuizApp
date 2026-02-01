package com.cahyagumelar.geomathquiz.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.cahyagumelar.geomathquiz.utils.Question
import com.cahyagumelar.geomathquiz.utils.QuestionGenerator

class QuizViewModel : ViewModel() {

    private val _questions = MutableLiveData<List<Question>>()
    val questions: LiveData<List<Question>> = _questions

    private val _currentQuestionIndex = MutableLiveData(0)
    val currentQuestionIndex: LiveData<Int> = _currentQuestionIndex

    private val _timeLeft = MutableLiveData(300) // 5 minutes
    val timeLeft: LiveData<Int> = _timeLeft

    private val _userAnswers = MutableLiveData<MutableMap<Int, Double>>(mutableMapOf())
    val userAnswers: LiveData<MutableMap<Int, Double>> = _userAnswers

    fun generateQuestions(category: String) {
        _questions.value = QuestionGenerator.generateQuestions(category, 10)
    }

    fun submitAnswer(questionId: Int, answer: Double) {
        val answers = _userAnswers.value ?: mutableMapOf()
        answers[questionId] = answer
        _userAnswers.value = answers
    }

    fun nextQuestion() {
        val current = _currentQuestionIndex.value ?: 0
        val total = _questions.value?.size ?: 0
        if (current < total - 1) {
            _currentQuestionIndex.value = current + 1
        }
    }

    fun previousQuestion() {
        val current = _currentQuestionIndex.value ?: 0
        if (current > 0) {
            _currentQuestionIndex.value = current - 1
        }
    }

    fun decrementTime() {
        val current = _timeLeft.value ?: 0
        if (current > 0) {
            _timeLeft.value = current - 1
        }
    }

    fun calculateScore(): Triple<Int, Int, Int> {
        val questions = _questions.value ?: return Triple(0, 0, 0)
        val answers = _userAnswers.value ?: mapOf()

        var correct = 0
        questions.forEach { question ->
            val userAnswer = answers[question.id] ?: 0.0
            if (kotlin.math.abs(userAnswer - question.correctAnswer) < 1.0) {
                correct++
            }
        }

        val wrong = questions.size - correct
        val score = (correct.toFloat() / questions.size.toFloat() * 100).toInt()

        return Triple(score, correct, wrong)
    }
}