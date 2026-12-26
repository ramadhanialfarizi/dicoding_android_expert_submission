package com.example.firstsubmissionexpert.favorite.data.datasource

import com.example.firstsubmissionexpert.domain.entity.list.EventDataEntity
import kotlinx.coroutines.flow.Flow

interface FavoriteLocalDatasource {
    fun getAllFavorite(): Flow<List<EventDataEntity>>
}