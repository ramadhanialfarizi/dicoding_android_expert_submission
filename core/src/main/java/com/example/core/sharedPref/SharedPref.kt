package com.example.core.sharedPref

import android.content.Context
import androidx.core.content.edit

class SharedPref(context: Context) {
    companion object {
        private const val PREF_NAME = "shared_pref"
        private const val THEME_KEY = "theme_key"

        private const val BUY_STATUS_KEY = "buy_status"
    }

    private val preference = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)

    fun setDarkTheme(status: Boolean) {
        preference.edit { putBoolean(THEME_KEY, status) }
    }

    fun getDarkTheme(): Boolean {
        return preference.getBoolean(THEME_KEY, false)
    }

    fun setBuyStatus(status: Boolean) {
        preference.edit { putBoolean(BUY_STATUS_KEY, status) }
    }

    fun getBuyStatus(): Boolean {
        return preference.getBoolean(BUY_STATUS_KEY, false)
    }
}