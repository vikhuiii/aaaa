package com.example.pr2.data

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "difficulty_levels")
data class DifficultyLevelsDbEntity(
    @PrimaryKey val id: Long,
    @ColumnInfo(name = "difficulty_name") val difficultyName: String,
    @ColumnInfo(name = "time_limit_minutes") val timeLimitMinutes: Int,
    @ColumnInfo(name = "difficulty_color") val difficultyColor: String,
    @ColumnInfo(name = "description") val description: String
)