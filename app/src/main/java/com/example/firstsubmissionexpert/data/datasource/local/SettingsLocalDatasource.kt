package com.example.firstsubmissionexpert.data.datasource.local

interface SettingsLocalDatasource {
    fun setDarkTheme(status: Boolean)
    fun getDarkTheme(): Boolean
}