package com.example.laba9.data.repositories

import com.example.laba9.data.database.MonsterDao
import com.example.laba9.data.mappers.MonsterMapper
import com.example.laba9.domain.models.Monster
import com.example.laba9.domain.repositories.IMonsterRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class MonsterRepositoryImpl(
    private val monsterDao: MonsterDao
) : IMonsterRepository {

    override suspend fun getAllMonsters(): List<Monster> {
        return withContext(Dispatchers.IO) {
            monsterDao.loadAll()
                .let { MonsterMapper.toDomainList(it) }
        }
    }

    override suspend fun getMonsterById(id: Long): Monster? {
        return withContext(Dispatchers.IO) {
            monsterDao.load(id)
                ?.let { MonsterMapper.toDomain(it) }
        }
    }

    override suspend fun getMonsterByName(name: String): Monster? {
        return withContext(Dispatchers.IO) {
            monsterDao.getMonsterByName(name)
                ?.let { MonsterMapper.toDomain(it) }
        }
    }

    override suspend fun addMonster(monster: Monster): Boolean {
        return withContext(Dispatchers.IO) {
            if (monsterDao.getMonsterByName(monster.name) != null) {
                return@withContext false
            }
            val entity = MonsterMapper.toEntity(monster)
            monsterDao.insert(entity)
            true
        }
    }

    override suspend fun updateMonster(monster: Monster) {
        withContext(Dispatchers.IO) {
            val entity = MonsterMapper.toEntity(monster)
            monsterDao.update(entity)
        }
    }

    override suspend fun deleteMonster(monster: Monster): Boolean {
        return withContext(Dispatchers.IO) {
            val entity = MonsterMapper.toEntity(monster)
            monsterDao.delete(entity)
            true
        }
    }

    override suspend fun deleteMonsterByName(name: String): Boolean {
        return withContext(Dispatchers.IO) {
            monsterDao.deleteMonsterByName(name)
        }
    }
}