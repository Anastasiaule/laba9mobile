package com.example.laba9.domain.usecases.monster

import com.example.laba9.domain.models.Monster
import com.example.laba9.domain.repositories.IMonsterRepository

class AddMonsterUseCase(
    private val repository: IMonsterRepository
) {
    suspend operator fun invoke(monster: Monster): Boolean {
        return repository.addMonster(monster)
    }
}