package com.example.myapplication008.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "player_profile_ds")

object DataStoreManager {
    private val KEY_NAME = stringPreferencesKey("player_name")
    private val KEY_IS_VIP = booleanPreferencesKey("is_vip")
    private val KEY_SOUND_ENABLED = booleanPreferencesKey("sound_enabled")
    private val KEY_STORAGE_TYPE = stringPreferencesKey("storage_type")
    private val KEY_LAST_SAVED = stringPreferencesKey("last_saved")

    suspend fun savePlayerProfile(
        context: Context,
        name: String,
        isVip: Boolean,
        soundEnabled: Boolean,
        storageType: String,
        timestamp: String
    ) {
        context.dataStore.edit { preferences ->
            preferences[KEY_NAME] = name
            preferences[KEY_IS_VIP] = isVip
            preferences[KEY_SOUND_ENABLED] = soundEnabled
            preferences[KEY_STORAGE_TYPE] = storageType
            preferences[KEY_LAST_SAVED] = timestamp
        }
    }

    fun getPlayerProfileFlow(context: Context): Flow<PlayerProfile> {
        return context.dataStore.data.map { preferences ->
            PlayerProfile(
                name = preferences[KEY_NAME] ?: "",
                isVip = preferences[KEY_IS_VIP] ?: false,
                soundEnabled = preferences[KEY_SOUND_ENABLED] ?: true,
                storageType = preferences[KEY_STORAGE_TYPE] ?: "DataStore (Verze B)",
                lastSaved = preferences[KEY_LAST_SAVED] ?: "Zatím neuloženo"
            )
        }
    }
}