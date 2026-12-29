package com.rhymerya.heritage.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.rhymerya.heritage.data.local.entity.HistoryEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface HistoryDao {
    @Query("SELECT rhymeId FROM reading_history WHERE userId = :userId ORDER BY viewedAt DESC LIMIT 20")
    fun getRecentRhymeIds(userId: Long): Flow<List<String>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun recordView(entry: HistoryEntity)
}
