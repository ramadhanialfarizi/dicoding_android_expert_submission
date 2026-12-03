package com.example.core.database

import android.content.Context
import androidx.room.Room
import androidx.room.RoomDatabase

object DatabaseFactory {
    inline fun <reified T : RoomDatabase> buildDatabase(
        context: Context,
        databaseName: String
    ): T {
        return Room.databaseBuilder(
                context.applicationContext,
                T::class.java,
                databaseName
            ).fallbackToDestructiveMigration(false).build()
    }
}