package com.example.firstsubmissionexpert.utils

import androidx.appcompat.app.AppCompatDelegate

object ThemeHelper {
    fun applyTheme(isDark: Boolean) {
        val targetMode = if (isDark) {
            AppCompatDelegate.MODE_NIGHT_YES
        } else {
            AppCompatDelegate.MODE_NIGHT_NO
        }
        if (AppCompatDelegate.getDefaultNightMode() != targetMode) {
            AppCompatDelegate.setDefaultNightMode(targetMode)
        }
    }
}
