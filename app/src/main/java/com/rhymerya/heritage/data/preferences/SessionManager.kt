package com.rhymerya.heritage.data.preferences

import android.content.Context
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.longPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.sessionDataStore by preferencesDataStore(name = "rhymerya_session")

class SessionManager(private val context: Context) {
    companion object {
        private val KEY_USER_ID = longPreferencesKey("user_id")
        private val KEY_IS_LOGGED_IN = booleanPreferencesKey("is_logged_in")
    }

    val currentUserId: Flow<Long?> = context.sessionDataStore.data.map { prefs ->
        if (prefs[KEY_IS_LOGGED_IN] == true) prefs[KEY_USER_ID] else null
    }

    suspend fun saveSession(userId: Long) {
        context.sessionDataStore.edit { prefs ->
            prefs[KEY_USER_ID] = userId
            prefs[KEY_IS_LOGGED_IN] = true
        }
    }

    suspend fun clearSession() {
        context.sessionDataStore.edit { prefs ->
            prefs.remove(KEY_USER_ID)
            prefs[KEY_IS_LOGGED_IN] = false
        }
    }
}
