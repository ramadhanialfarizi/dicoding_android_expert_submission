package com.example.firstsubmissionexpert

import android.app.Application
import android.content.Context
import com.example.firstsubmissionexpert.domain.usecase.SettingsUsecase
import com.example.firstsubmissionexpert.utils.ThemeHelper
import com.example.firstsubmissionexpert.utils.di.apiModule
import com.example.firstsubmissionexpert.utils.di.databaseModule
import com.example.firstsubmissionexpert.utils.di.datasourceModule
import com.example.firstsubmissionexpert.utils.di.repositoryModule
import com.example.firstsubmissionexpert.utils.di.usecaseModule
import com.example.firstsubmissionexpert.utils.di.viewModelModule
import com.google.android.play.core.splitcompat.SplitCompat
import org.koin.android.ext.android.inject
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.koin.core.context.startKoin
import org.koin.core.logger.Level

class MyApplication: Application() {
    private val settingsUsecase: SettingsUsecase by inject()

    /**
     * berfungsi untuk mengaktifkan SplitCompat di level aplikasi,
     * agar aplikasi bisa langsung menggunakan kode (class) dan resource
     * dari Dynamic Feature Module (:favorite) segera setelah
     * selesai di-download secara on-demand tanpa harus restart aplikasi
     * */
    override fun attachBaseContext(base: Context) {
        super.attachBaseContext(base)
        SplitCompat.install(this)
    }

    override fun onCreate() {
        super.onCreate()

        startKoin {
            androidLogger(Level.ERROR)
            androidContext(this@MyApplication)
            modules(
                listOf(
                    databaseModule,
                    apiModule,
                    datasourceModule,
                    repositoryModule,
                    usecaseModule,
                    viewModelModule,
                )
            )
        }

        ThemeHelper.applyTheme(settingsUsecase.getDarkTheme())
    }
}