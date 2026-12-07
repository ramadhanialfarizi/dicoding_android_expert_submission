package com.example.firstsubmissionexpert.domain.repository

interface SettingsRepository {
    fun setDarkTheme(status: Boolean)
    fun getDarkTheme(): Boolean
}