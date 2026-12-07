package com.example.firstsubmissionexpert.favorite.domain.repository

import com.example.firstsubmissionexpert.domain.entity.list.EventDataEntity
import kotlinx.coroutines.flow.Flow

interface FavoriteRepository {
    fun getAllFavorite(): Flow<List<EventDataEntity>>

    // This function bellow is switch to DetailLocalDatasource in app module
//    suspend fun insertFavorite(data: EventDataEntity)
//
//    suspend fun deleteFavorite(data: EventDataEntity)
//
//    fun isFavorite(id: Int): Flow<Boolean>
}