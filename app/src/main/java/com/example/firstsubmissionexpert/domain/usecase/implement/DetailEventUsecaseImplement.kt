package com.example.firstsubmissionexpert.domain.usecase.implement

import com.example.firstsubmissionexpert.domain.entity.detail.DetailEventEntity
import com.example.firstsubmissionexpert.domain.entity.list.EventDataEntity
import com.example.firstsubmissionexpert.domain.repository.DetailEventRepository
import com.example.firstsubmissionexpert.domain.usecase.DetailEventUsecase
import kotlinx.coroutines.flow.Flow

class DetailEventUsecaseImplement(private val detailEventRepository: DetailEventRepository) :
    DetailEventUsecase {
    override suspend fun getEventDetail(eventId: Int): DetailEventEntity {
        return detailEventRepository.getDetailEvent(eventId)
    }

    override suspend fun insertFavorite(data: EventDataEntity) {
        detailEventRepository.insertFavorite(data)
    }

    override suspend fun deleteFavorite(data: EventDataEntity) {
        detailEventRepository.deleteFavorite(data)
    }

    override fun isFavorite(id: Int): Flow<Boolean> {
        return detailEventRepository.isFavorite(id)
    }
}