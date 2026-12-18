package com.example.pr2.data

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class StatisticRepository(private val statisticDao: StatisticDao) {

    suspend fun insertNewStatisticData(statisticDbEntity: StatisticDbEntity) {
        withContext(Dispatchers.IO) {
            statisticDao.insertNewStatisticData(statisticDbEntity)
        }
    }

    suspend fun getStatisticForPlayer(login: String): List<StatisticInfoTuple> {
        return withContext(Dispatchers.IO) {
            statisticDao.getStatisticDataForPlayer(login)
        }
    }

    suspend fun removeStatisticDataById(id: Long) {
        withContext(Dispatchers.IO) {
            statisticDao.deleteStatisticDataById(id)
        }
    }

    suspend fun getDifficultyLevels(): List<DifficultyLevelsDbEntity> {
        return withContext(Dispatchers.IO) {
            statisticDao.getAllDifficultyLevels()
        }
    }

    suspend fun getResults(): List<ResultsDbEntity> {
        return withContext(Dispatchers.IO) {
            statisticDao.getAllResults()
        }
    }
}