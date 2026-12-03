package com.example.firstsubmissionexpert.domain.usecase.implement

import com.example.firstsubmissionexpert.domain.entity.detail.DetailEventEntity
import com.example.firstsubmissionexpert.domain.repository.DetailEventRepository
import com.example.firstsubmissionexpert.domain.usecase.DetailEventUsecase

class DetailEventUsecaseImplement(private val detailEventRepository: DetailEventRepository): DetailEventUsecase {
    override suspend fun getEventDetail(eventId: Int): DetailEventEntity {
        return detailEventRepository.getDetailEvent(eventId)
    }
}