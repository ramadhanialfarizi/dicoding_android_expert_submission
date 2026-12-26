package com.example.firstsubmissionexpert.favorite.domain.usecase

import com.example.firstsubmissionexpert.domain.entity.list.EventDataEntity
import kotlinx.coroutines.flow.Flow

interface FavoriteUsecase {
    fun getAllFavorite(): Flow<List<EventDataEntity>>
}