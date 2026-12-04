package com.example.firstsubmissionexpert.presentation.detail.viewmodel

import androidx.lifecycle.ViewModel
import com.example.firstsubmissionexpert.domain.usecase.DetailEventUsecase
import com.example.firstsubmissionexpert.domain.usecase.ListEventUsecase
import com.example.firstsubmissionexpert.presentation.detail.model.DetailEventState
import com.example.firstsubmissionexpert.presentation.home.model.OldEventState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class DetailViewmodel(private val detailEventUsecase: DetailEventUsecase) : ViewModel() {
    private val _detailEventState = MutableStateFlow(DetailEventState())
    val detailEventState: StateFlow<DetailEventState> = _detailEventState.asStateFlow()
}