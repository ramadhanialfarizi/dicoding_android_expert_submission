package com.example.firstsubmissionexpert.favorite.utils.database

import android.content.Context
import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.core.database.DatabaseFactory
import com.example.firstsubmissionexpert.favorite.utils.Constant

@Database(entities = [EventTable::class], version = 1, exportSchema = false)
abstract class AppDatabase: RoomDatabase() {
    abstract fun eventDao(): EventDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        @JvmStatic
        fun getDatabase(context: Context): AppDatabase {
            if (INSTANCE == null) {
                synchronized(AppDatabase::class.java) {
                    INSTANCE = DatabaseFactory.buildDatabase<AppDatabase>(
                        context,
                        Constant.DATABASE_NAME
                    ).also { INSTANCE = it }
                }
            }
            return INSTANCE as AppDatabase
        }
    }
}