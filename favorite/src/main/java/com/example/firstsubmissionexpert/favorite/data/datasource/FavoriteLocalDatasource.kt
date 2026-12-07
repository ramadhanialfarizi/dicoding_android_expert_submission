package com.example.firstsubmissionexpert.favorite.data.datasource

import com.example.firstsubmissionexpert.domain.entity.list.EventDataEntity
import kotlinx.coroutines.flow.Flow

interface FavoriteLocalDatasource {
    fun getAllFavorite(): Flow<List<EventDataEntity>>

    // This function bellow is switch to DetailLocalDatasource in app module
//    suspend fun insertFavorite(data: EventDataEntity)
//
//    suspend fun deleteFavorite(data: EventDataEntity)
//
//    fun isFavorite(id: Int): Flow<Boolean>
}