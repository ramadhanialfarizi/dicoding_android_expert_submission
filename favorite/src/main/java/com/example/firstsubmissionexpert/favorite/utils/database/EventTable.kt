package com.example.firstsubmissionexpert.favorite.utils.database

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.firstsubmissionexpert.favorite.utils.Constant

@Entity(tableName = Constant.TABLE_NAME)
data class EventTable(
    @PrimaryKey
    val id: Int,
    val name: String?,
    val summary: String?,
    val description: String?,
    val imageLogo: String?,
    val mediaCover: String?,
    val category: String?,
    val ownerName: String?,
    val cityName: String?,
    val quota: Int?,
    val registrants: Int?,
    val beginTime: String?,
    val endTime: String?,
    val link: String?,
)
