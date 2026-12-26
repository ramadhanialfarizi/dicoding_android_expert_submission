package com.example.core.database

import android.content.Context
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.core.BuildConfig
import net.sqlcipher.database.SQLiteDatabase
import net.sqlcipher.database.SupportFactory

object DatabaseFactory {
    inline fun <reified T : RoomDatabase> buildDatabase(
        context: Context,
        databaseName: String
    ): T {
        val passPhrase: ByteArray = SQLiteDatabase.getBytes(BuildConfig.DB_KEY.toCharArray())
        val factory = SupportFactory(passPhrase)

        return Room.databaseBuilder(
            context.applicationContext,
            T::class.java,
            databaseName
        ).fallbackToDestructiveMigration(false).openHelperFactory(factory).build()
    }
}