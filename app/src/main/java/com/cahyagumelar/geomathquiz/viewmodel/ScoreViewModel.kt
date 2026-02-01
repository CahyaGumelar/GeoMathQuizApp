package com.cahyagumelar.geomathquiz.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.asLiveData
import androidx.lifecycle.viewModelScope
import com.cahyagumelar.geomathquiz.data.entity.Score
import com.cahyagumelar.geomathquiz.data.repository.ScoreRepository
import kotlinx.coroutines.launch

class ScoreViewModel(private val repository: ScoreRepository) : ViewModel() {

    fun getTopScores(): LiveData<List<Score>> {
        return repository.getTopScores().asLiveData()
    }

    fun getTopScoresByCategory(category: String): LiveData<List<Score>> {
        return repository.getTopScoresByCategory(category).asLiveData()
    }

    fun getUserScores(userId: Int): LiveData<List<Score>> {
        return repository.getUserScores(userId).asLiveData()
    }

    fun insertScore(score: Score) {
        viewModelScope.launch {
            repository.insert(score)
        }
    }
}