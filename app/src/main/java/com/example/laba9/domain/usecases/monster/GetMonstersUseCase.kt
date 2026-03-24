package com.example.laba9.domain.usecases.monster

import com.example.laba9.domain.models.Monster
import com.example.laba9.domain.repositories.IMonsterRepository

class GetMonstersUseCase(
    private val repository: IMonsterRepository
) {
    suspend operator fun invoke(): List<Monster> {
        return repository.getAllMonsters()
    }

    suspend fun getByName(name: String): Monster? {
        return repository.getMonsterByName(name)
    }
}