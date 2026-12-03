package com.example.firstsubmissionexpert.domain.repository

import com.example.firstsubmissionexpert.domain.entity.detail.DetailEventEntity

interface DetailEventRepository {
    suspend fun getDetailEvent(eventId: Int): DetailEventEntity
}