package com.example.firstsubmissionexpert.domain.usecase

import com.example.firstsubmissionexpert.domain.entity.list.ListEventEntity

interface ListEventUsecase {
    suspend fun getListEvent(active: Int, search: String = ""): ListEventEntity
}