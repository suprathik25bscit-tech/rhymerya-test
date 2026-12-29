package com.rhymerya.heritage.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.rhymerya.heritage.data.local.entity.QuizProgressEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface QuizProgressDao {
    @Query("SELECT * FROM quiz_progress WHERE userId = :userId ORDER BY completedAt DESC")
    fun getProgressForUser(userId: Long): Flow<List<QuizProgressEntity>>

    @Insert
    suspend fun insertResult(result: QuizProgressEntity)
}
