package com.rhymerya.heritage.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.rhymerya.heritage.data.local.dao.FavoriteDao
import com.rhymerya.heritage.data.local.dao.HistoryDao
import com.rhymerya.heritage.data.local.dao.QuizProgressDao
import com.rhymerya.heritage.data.local.dao.UserDao
import com.rhymerya.heritage.data.local.dao.UserSettingsDao
import com.rhymerya.heritage.data.local.entity.FavoriteEntity
import com.rhymerya.heritage.data.local.entity.HistoryEntity
import com.rhymerya.heritage.data.local.entity.QuizProgressEntity
import com.rhymerya.heritage.data.local.entity.UserEntity
import com.rhymerya.heritage.data.local.entity.UserSettingsEntity

@Database(
    entities = [
        UserEntity::class,
        FavoriteEntity::class,
        HistoryEntity::class,
        QuizProgressEntity::class,
        UserSettingsEntity::class
    ],
    version = 3,
    exportSchema = false
)
abstract class RhymeryaDatabase : RoomDatabase() {
    abstract fun userDao(): UserDao
    abstract fun favoriteDao(): FavoriteDao
    abstract fun historyDao(): HistoryDao
    abstract fun quizProgressDao(): QuizProgressDao
    abstract fun userSettingsDao(): UserSettingsDao

    companion object {
        @Volatile
        private var INSTANCE: RhymeryaDatabase? = null

        fun getInstance(context: Context): RhymeryaDatabase {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    RhymeryaDatabase::class.java,
                    "rhymerya_heritage.db"
                ).fallbackToDestructiveMigration().build().also { INSTANCE = it }
            }
        }
    }
}
