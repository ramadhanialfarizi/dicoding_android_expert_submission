package com.example.firstsubmissionexpert.favorite.domain.repository

import com.example.firstsubmissionexpert.domain.entity.list.EventDataEntity
import kotlinx.coroutines.flow.Flow

interface FavoriteRepository {
    fun getAllFavorite(): Flow<List<EventDataEntity>>
}