package com.example.firstsubmissionexpert.favorite.utils.di

import com.example.firstsubmissionexpert.favorite.data.datasource.FavoriteLocalDatasource
import com.example.firstsubmissionexpert.favorite.data.datasource.implement.FavoriteLocalDatasourceImplement
import com.example.firstsubmissionexpert.favorite.data.repositoryImpl.FavoriteRepositoryImplement
import com.example.firstsubmissionexpert.favorite.domain.repository.FavoriteRepository
import com.example.firstsubmissionexpert.favorite.domain.usecase.FavoriteUsecase
import com.example.firstsubmissionexpert.favorite.domain.usecase.implementation.FavoriteUsecaseImplement
import com.example.firstsubmissionexpert.favorite.presentation.viewmodel.FavoriteEventViewmodel
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.dsl.module

val favoriteLocalDatasourceModule = module {
    single { FavoriteLocalDatasourceImplement(get()) as FavoriteLocalDatasource }
}

val favoriteRepositoryModule = module {
    single { FavoriteRepositoryImplement(get()) as FavoriteRepository }
}

val favoriteUsecaseModule = module {
    factory { FavoriteUsecaseImplement(get()) as FavoriteUsecase }
}

val favoriteViewModelModule = module {
    viewModel { FavoriteEventViewmodel(get()) }
}

val favoriteModule = listOf(
    favoriteLocalDatasourceModule,
    favoriteRepositoryModule,
    favoriteUsecaseModule,
    favoriteViewModelModule
)
