package com.example.pr2.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query

@Dao
interface StatisticDao {

    @Insert(entity = StatisticDbEntity::class)
    suspend fun insertNewStatisticData(statistic: StatisticDbEntity)

    @Query(
        "SELECT statistic.id, result_name, difficulty_name, time_limit_minutes, " +
                "difficulty_color, mistakes, points, player_login " +
                "FROM statistic " +
                "INNER JOIN results ON statistic.result_id = results.id " +
                "INNER JOIN difficulty_levels ON statistic.difficult_id = difficulty_levels.id " +
                "WHERE player_login = :login " +
                "ORDER BY statistic.id DESC"
    )
    suspend fun getStatisticDataForPlayer(login: String): List<StatisticInfoTuple>

    @Query("DELETE FROM statistic WHERE id = :statisticId")
    suspend fun deleteStatisticDataById(statisticId: Long)

    @Query("SELECT * FROM difficulty_levels ORDER BY id")
    suspend fun getAllDifficultyLevels(): List<DifficultyLevelsDbEntity>

    @Query("SELECT * FROM results ORDER BY id")
    suspend fun getAllResults(): List<ResultsDbEntity>

    @Insert
    suspend fun insertDifficultyLevels(levels: List<DifficultyLevelsDbEntity>)

    @Insert
    suspend fun insertResults(results: List<ResultsDbEntity>)
}