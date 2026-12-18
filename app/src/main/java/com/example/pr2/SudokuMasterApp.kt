package com.example.pr2
import android.app.Application
import androidx.room.Database
import com.bignerdranch.android.pr_room_moskvina.data.AppDatabase
import com.bignerdranch.android.pr_room_moskvina.data.StatisticRepository
import com.example.pract_room1_melekhovamarina.data.AppDatabase
import com.example.pract_room1_melekhovamarina.data.StatisticRepository

class SudokuMasterApp : Application() {

    lateinit var statisticRepository: StatisticRepository
        private set

    override fun onCreate() {
        super.onCreate()
        val database = AppDatabase.getDatabase(this)

        statisticRepository = StatisticRepository(database.getStatisticDao())
    }
}