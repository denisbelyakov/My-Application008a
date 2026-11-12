package com.example.myapplication008.data

import android.content.Context

object SharedPrefManager {
    private const val PREF_NAME = "player_profile_sp"
    private const val KEY_NAME = "player_name"
    private const val KEY_IS_VIP = "is_vip"
    private const val KEY_SOUND_ENABLED = "sound_enabled"
    private const val KEY_STORAGE_TYPE = "storage_type"
    private const val KEY_LAST_SAVED = "last_saved"

    fun savePlayerProfileSync(
        context: Context,
        name: String,
        isVip: Boolean,
        soundEnabled: Boolean,
        timestamp: String
    ) {
        // Synchronous commit() for SharedPreferences as required by Part A
        val pref = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
        pref.edit()
            .putString(KEY_NAME, name)
            .putBoolean(KEY_IS_VIP, isVip)
            .putBoolean(KEY_SOUND_ENABLED, soundEnabled)
            .putString(KEY_STORAGE_TYPE, "SharedPreferences (Verze A)")
            .putString(KEY_LAST_SAVED, timestamp)
            .commit()
    }

    fun getPlayerProfile(context: Context): PlayerProfile {
        val pref = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
        return PlayerProfile(
            name = pref.getString(KEY_NAME, "") ?: "",
            isVip = pref.getBoolean(KEY_IS_VIP, false),
            soundEnabled = pref.getBoolean(KEY_SOUND_ENABLED, true),
            storageType = pref.getString(KEY_STORAGE_TYPE, "SharedPreferences (Verze A)") ?: "SharedPreferences (Verze A)",
            lastSaved = pref.getString(KEY_LAST_SAVED, "Zatím neuloženo") ?: "Zatím neuloženo"
        )
    }
}