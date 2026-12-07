package com.example.core.sharedPref

import android.content.Context
import androidx.core.content.edit
import com.example.core.Constant

class SharedPref(context: Context) {
    companion object {
        private const val PREF_NAME = Constant.PREF_NAME
        private const val THEME_KEY = Constant.THEME_KEY

        private const val BUY_STATUS_KEY = Constant.BUY_STATUS_KEY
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