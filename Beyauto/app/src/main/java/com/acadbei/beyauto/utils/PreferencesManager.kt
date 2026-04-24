package com.acadbei.beyauto.utils

import android.content.Context
import android.content.SharedPreferences
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class PreferencesManager @Inject constructor(
    context: Context
) {
    private val preferences: SharedPreferences = context.getSharedPreferences(
        "beyauto_prefs",
        Context.MODE_PRIVATE
    )

    fun savePreferredDevice(deviceAddress: String) {
        preferences.edit().putString("preferred_device", deviceAddress).apply()
    }

    fun getPreferredDevice(): String? {
        return preferences.getString("preferred_device", null)
    }

    fun setAutoConnect(enabled: Boolean) {
        preferences.edit().putBoolean("auto_connect", enabled).apply()
    }

    fun isAutoConnectEnabled(): Boolean {
        return preferences.getBoolean("auto_connect", true)
    }

    fun setDarkMode(enabled: Boolean) {
        preferences.edit().putBoolean("dark_mode", enabled).apply()
    }

    fun isDarkModeEnabled(): Boolean {
        return preferences.getBoolean("dark_mode", true)
    }

    fun setVolume(volume: Int) {
        preferences.edit().putInt("volume", volume).apply()
    }

    fun getVolume(): Int {
        return preferences.getInt("volume", 50)
    }
}
