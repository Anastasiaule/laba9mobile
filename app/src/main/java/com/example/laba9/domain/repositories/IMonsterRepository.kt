package com.example.laba9.domain.repositories

import com.example.laba9.domain.models.Monster

interface IMonsterRepository {
    suspend fun getAllMonsters(): List<Monster>
    suspend fun getMonsterById(id: Long): Monster?
    suspend fun getMonsterByName(name: String): Monster?
    suspend fun addMonster(monster: Monster): Boolean
    suspend fun updateMonster(monster: Monster)
    suspend fun deleteMonster(monster: Monster): Boolean
    suspend fun deleteMonsterByName(name: String): Boolean
}