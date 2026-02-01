package com.cahyagumelar.geomathquiz.data.database

import androidx.room.*
import com.cahyagumelar.geomathquiz.data.entity.Score
import kotlinx.coroutines.flow.Flow

@Dao
interface ScoreDao {
    @Insert
    suspend fun insert(score: Score): Long

    @Query("SELECT * FROM scores WHERE userId = :userId ORDER BY timestamp DESC")
    fun getUserScores(userId: Int): Flow<List<Score>>

    @Query("SELECT * FROM scores ORDER BY score DESC LIMIT 10")
    fun getTopScores(): Flow<List<Score>>

    @Query("SELECT * FROM scores WHERE category = :category ORDER BY score DESC LIMIT 10")
    fun getTopScoresByCategory(category: String): Flow<List<Score>>

    @Query("SELECT MAX(score) FROM scores WHERE userId = :userId AND category = :category")
    suspend fun getHighestScore(userId: Int, category: String): Int?

    @Query("DELETE FROM scores WHERE userId = :userId")
    suspend fun deleteUserScores(userId: Int)
}