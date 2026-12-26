package com.example.firstsubmissionexpert.data.repositoryImpl

import com.example.firstsubmissionexpert.data.datasource.local.SettingsLocalDatasource
import com.example.firstsubmissionexpert.domain.repository.SettingsRepository

class SettingsRepositoryImplement(private val settingsLocalDatasource: SettingsLocalDatasource): SettingsRepository {
    override fun setDarkTheme(status: Boolean) {
        settingsLocalDatasource.setDarkTheme(status)
    }

    override fun getDarkTheme(): Boolean {
        return settingsLocalDatasource.getDarkTheme()
    }
}