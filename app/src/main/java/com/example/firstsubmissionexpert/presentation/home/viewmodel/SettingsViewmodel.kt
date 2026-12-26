package com.example.firstsubmissionexpert.presentation.home.viewmodel

import androidx.lifecycle.ViewModel
import com.example.firstsubmissionexpert.domain.usecase.SettingsUsecase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class SettingsViewmodel(private val settingsUsecase: SettingsUsecase): ViewModel() {
    private val _isDark = MutableStateFlow(false)
    val isDark: StateFlow<Boolean> = _isDark.asStateFlow()

    init {
        getTheme()
    }

    private fun getTheme() {
        _isDark.value = settingsUsecase.getDarkTheme()
    }

    fun setTheme(status: Boolean) {
        _isDark.value = status
        settingsUsecase.setDarkTheme(status)
    }
}