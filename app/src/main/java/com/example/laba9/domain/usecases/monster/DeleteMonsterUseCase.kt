package com.example.laba9.domain.usecases.monster

import com.example.laba9.domain.models.Monster
import com.example.laba9.domain.repositories.IMonsterRepository

class DeleteMonsterUseCase(
    private val repository: IMonsterRepository
) {
    suspend operator fun invoke(monster: Monster): Boolean {
        return repository.deleteMonster(monster)
    }

    suspend operator fun invoke(name: String): Boolean {
        return repository.deleteMonsterByName(name)
    }
}