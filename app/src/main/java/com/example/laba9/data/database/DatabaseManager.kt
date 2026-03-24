package com.example.laba9.data.database

import android.content.Context
import org.greenrobot.greendao.database.Database

object DatabaseManager {

    private const val DB_NAME = "battle-db"
    private var daoSession: DaoSession? = null

    val participantDao: ParticipantDao?
        get() = daoSession?.participantDao

    val monsterDao: MonsterDao?
        get() = daoSession?.monsterDao

    fun init(context: Context) {
        val helper = DaoMaster.DevOpenHelper(context, DB_NAME)
        val db: Database = helper.writableDb
        daoSession = DaoMaster(db).newSession()

        if (getAllMonsters().isEmpty()) {
            initDefaultMonsters()
        }
    }

    private fun getAllMonsters(): List<Monster> {
        return try {
            daoSession?.monsterDao?.loadAll() ?: emptyList()
        } catch (e: Exception) {
            emptyList()
        }
    }

    private fun initDefaultMonsters() {
        val defaultMonsters = listOf(
            arrayOf("Орк", "Гоблиноид", 100, 15, "Сильный и агрессивный гуманоид"),
            arrayOf("Гоблин", "Гоблиноид", 50, 8, "Маленький и хитрый"),
            arrayOf("Тролль", "Великан", 120, 20, "Регенерирует здоровье"),
            arrayOf("Дракон", "Дракон", 200, 40, "Древнее летающее существо"),
            arrayOf("Скелет", "Нежить", 40, 10, "Восставший мертвец"),
            arrayOf("Вампир", "Нежить", 80, 25, "Ночной хищник")
        )

        defaultMonsters.forEach { monsterData ->
            val monster = Monster().apply {
                name = monsterData[0] as String
                type = monsterData[1] as String
                health = monsterData[2] as Int
                damage = monsterData[3] as Int
                description = monsterData[4] as String
            }
            daoSession?.monsterDao?.insert(monster)
        }
    }
}