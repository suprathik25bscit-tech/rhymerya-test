package com.rhymerya.heritage.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "user_settings")
data class UserSettingsEntity(
    @PrimaryKey val userId: Long,
    val languageCode: String = "en",
    val themeMode: String = "system", // "light", "dark", "system"
    val fontScale: Float = 1.0f,
    val audioEnabled: Boolean = true,
    val notificationsEnabled: Boolean = true
)
