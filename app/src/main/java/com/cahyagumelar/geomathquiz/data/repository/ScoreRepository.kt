package com.cahyagumelar.geomathquiz.data.repository

import com.cahyagumelar.geomathquiz.data.database.ScoreDao
import com.cahyagumelar.geomathquiz.data.entity.Score
import kotlinx.coroutines.flow.Flow

class ScoreRepository(private val scoreDao: ScoreDao) {

    suspend fun insert(score: Score): Long {
        return scoreDao.insert(score)
    }

    fun getUserScores(userId: Int): Flow<List<Score>> {
        return scoreDao.getUserScores(userId)
    }

    fun getTopScores(): Flow<List<Score>> {
        return scoreDao.getTopScores()
    }

    fun getTopScoresByCategory(category: String): Flow<List<Score>> {
        return scoreDao.getTopScoresByCategory(category)
    }

    suspend fun getHighestScore(userId: Int, category: String): Int? {
        return scoreDao.getHighestScore(userId, category)
    }
}