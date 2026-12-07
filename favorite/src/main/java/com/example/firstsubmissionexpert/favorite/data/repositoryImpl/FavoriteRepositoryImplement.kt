package com.example.firstsubmissionexpert.favorite.data.repositoryImpl

import com.example.firstsubmissionexpert.data.datasource.DetailEventDatasouce
import com.example.firstsubmissionexpert.domain.entity.list.EventDataEntity
import com.example.firstsubmissionexpert.favorite.data.datasource.FavoriteLocalDatasource
import com.example.firstsubmissionexpert.favorite.domain.repository.FavoriteRepository
import kotlinx.coroutines.flow.Flow

class FavoriteRepositoryImplement(private val favoriteLocalDatasource: FavoriteLocalDatasource): FavoriteRepository {
    override fun getAllFavorite(): Flow<List<EventDataEntity>> {
        return favoriteLocalDatasource.getAllFavorite()
    }

    // This function bellow is switch to DetailLocalDatasource in app module
//    override suspend fun insertFavorite(data: EventDataEntity) {
//        favoriteLocalDatasource.insertFavorite(data)
//    }
//
//    override suspend fun deleteFavorite(data: EventDataEntity) {
//        favoriteLocalDatasource.deleteFavorite(data)
//    }
//
//    override fun isFavorite(id: Int): Flow<Boolean> {
//        return favoriteLocalDatasource.isFavorite(id)
//    }
}