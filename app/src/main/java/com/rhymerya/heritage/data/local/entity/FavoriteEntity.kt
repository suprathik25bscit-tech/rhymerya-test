package com.rhymerya.heritage.data.local.entity

import androidx.room.Entity

@Entity(
    tableName = "favorites",
    primaryKeys = ["userId", "rhymeId"]
)
data class FavoriteEntity(
    val userId: Long,
    val rhymeId: String,
    val addedAt: Long = System.currentTimeMillis()
)
