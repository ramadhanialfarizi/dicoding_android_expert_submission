package com.example.firstsubmissionexpert.data.datasource.local.implement

import com.example.core.sharedPref.SharedPref
import com.example.firstsubmissionexpert.data.datasource.local.SettingsLocalDatasource

class SettingsLocalDatasourceImplement(private val localPref: SharedPref): SettingsLocalDatasource {
    override fun setDarkTheme(status: Boolean) {
        localPref.setDarkTheme(status)
    }

    override fun getDarkTheme(): Boolean {
        return localPref.getDarkTheme()
    }
}