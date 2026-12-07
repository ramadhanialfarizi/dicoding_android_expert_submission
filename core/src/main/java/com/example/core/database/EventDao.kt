package com.example.core.database

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.core.Constant
import kotlinx.coroutines.flow.Flow


/**
 * this function bellow called on:
 * - FavoriteLocalDatasource
 * - DetailEventLocalDatasource
 *
 * */
@Dao
interface EventDao {
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    fun insert(data: EventTable)

    @Delete
    fun delete(event: EventTable)

    @Query("SELECT * from ${Constant.TABLE_NAME}")
    fun getAllEvents(): Flow<List<EventTable>>

    @Query("SELECT EXISTS(SELECT 1 FROM ${Constant.TABLE_NAME} WHERE id = :id)")
    fun isFavorite(id: Int): Flow<Boolean>
}