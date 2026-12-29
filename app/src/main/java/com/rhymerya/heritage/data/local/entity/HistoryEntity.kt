package com.rhymerya.heritage.data.local.entity

import androidx.room.Entity

@Entity(
    tableName = "reading_history",
    primaryKeys = ["userId", "rhymeId"]
)
data class HistoryEntity(
    val userId: Long,
    val rhymeId: String,
    val viewedAt: Long = System.currentTimeMillis()
)
