package com.rhymerya.heritage.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.rhymerya.heritage.data.local.entity.FavoriteEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface FavoriteDao {
    @Query("SELECT rhymeId FROM favorites WHERE userId = :userId ORDER BY addedAt DESC")
    fun getFavoriteIds(userId: Long): Flow<List<String>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun addFavorite(favorite: FavoriteEntity)

    @Query("DELETE FROM favorites WHERE userId = :userId AND rhymeId = :rhymeId")
    suspend fun removeFavorite(userId: Long, rhymeId: String)
}
