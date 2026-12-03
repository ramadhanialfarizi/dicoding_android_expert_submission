package com.example.firstsubmissionexpert.domain.usecase

import com.example.firstsubmissionexpert.domain.entity.detail.DetailEventEntity

interface DetailEventUsecase {
    suspend fun getEventDetail(eventId: Int): DetailEventEntity
}