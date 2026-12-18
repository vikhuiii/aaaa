package com.example.pr2.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.sqlite.db.SupportSQLiteDatabase
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

@Database(
    version = 1,
    entities = [
        DifficultyLevelsDbEntity::class,
        ResultsDbEntity::class,
        StatisticDbEntity::class
    ],
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {

    abstract fun getStatisticDao(): StatisticDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "sudoku_master.db"
                )
                    .addCallback(seedCallback)
                    .build()
                INSTANCE = instance
                instance
            }
        }

        private val seedCallback = object : RoomDatabase.Callback() {
            override fun onCreate(db: SupportSQLiteDatabase) {
                super.onCreate(db)
                INSTANCE?.let { database ->
                    CoroutineScope(Dispatchers.IO).launch {
                        val dao = database.getStatisticDao()
                        dao.insertDifficultyLevels(
                            listOf(
                                DifficultyLevelsDbEntity(
                                    1, "Лёгкий", 15, "#38E4C1",
                                    "Для разминки: скрыто минимум чисел"
                                ),
                                DifficultyLevelsDbEntity(
                                    2, "Средний", 25, "#FFC857",
                                    "Стандартная сетка 9x9 без подсказок"
                                ),
                                DifficultyLevelsDbEntity(
                                    3, "Сложный", 40, "#FF5C5C",
                                    "Максимум скрытых чисел, для профи"
                                )
                            )
                        )
                        dao.insertResults(
                            listOf(
                                ResultsDbEntity(1, "Победа"),
                                ResultsDbEntity(2, "Поражение")
                            )
                        )
                    }
                }
            }
        }
    }
}