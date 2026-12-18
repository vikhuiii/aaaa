package com.example.pr2.data

import androidx.room.ColumnInfo

data class StatisticInfoTuple(
    val id: Long,
    @ColumnInfo(name = "result_name") val result: String,
    @ColumnInfo(name = "difficulty_name") val difficulty: String,
    @ColumnInfo(name = "time_limit_minutes") val timeLimitMinutes: Int,
    @ColumnInfo(name = "difficulty_color") val difficultyColor: String,
    val mistakes: Long,
    val points: Long,
    @ColumnInfo(name = "player_login") val playerLogin: String
)
