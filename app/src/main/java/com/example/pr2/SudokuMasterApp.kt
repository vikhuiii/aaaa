package com.example.pr2

import android.app.Application
import com.example.pr2.data.AppDatabase
import com.example.pr2.data.StatisticRepository

class SudokuMasterApp : Application() {

    lateinit var statisticRepository: StatisticRepository
        private set

    override fun onCreate() {
        super.onCreate()
        val database = AppDatabase.getDatabase(this)
        statisticRepository = StatisticRepository(database.getStatisticDao())
    }
}