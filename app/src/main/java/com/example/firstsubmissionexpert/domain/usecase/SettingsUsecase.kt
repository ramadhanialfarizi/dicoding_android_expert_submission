package com.example.firstsubmissionexpert.domain.usecase

interface SettingsUsecase {
    fun setDarkTheme(status: Boolean)
    fun getDarkTheme(): Boolean
}