package com.example.firstsubmissionexpert

import android.app.Application
import com.example.firstsubmissionexpert.utils.di.datasourceModule
import com.example.firstsubmissionexpert.utils.di.repositoryModule
import com.example.firstsubmissionexpert.utils.di.usecaseModule
import com.example.firstsubmissionexpert.utils.di.viewModelModule
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.koin.core.context.startKoin
import org.koin.core.logger.Level

class MyApplication: Application() {
    override fun onCreate() {
        super.onCreate()

        startKoin {
            androidLogger(Level.ERROR)
            androidContext(this@MyApplication)
            modules(
                listOf(
                    datasourceModule,
                    repositoryModule,
                    usecaseModule,
                    viewModelModule,
                )
            )
        }
    }
}