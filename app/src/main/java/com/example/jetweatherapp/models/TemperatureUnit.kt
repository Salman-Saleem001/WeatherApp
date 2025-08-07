package com.example.jetweatherapp.models

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey


@Entity(tableName = "unit_table")
data class TemperatureUnit(
    @PrimaryKey
    @ColumnInfo(name = "unit")
    val unit: String,
)
