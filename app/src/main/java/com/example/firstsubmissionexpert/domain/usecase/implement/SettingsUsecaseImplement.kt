package com.example.firstsubmissionexpert.domain.usecase.implement

import com.example.firstsubmissionexpert.domain.repository.SettingsRepository
import com.example.firstsubmissionexpert.domain.usecase.SettingsUsecase

class SettingsUsecaseImplement(private val settingsRepository: SettingsRepository): SettingsUsecase {
    override fun setDarkTheme(status: Boolean) {
        settingsRepository.setDarkTheme(status)
    }

    override fun getDarkTheme(): Boolean {
        return settingsRepository.getDarkTheme()
    }
}