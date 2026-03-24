package com.example.laba9.domain.usecases.monster

import com.example.laba9.domain.models.Monster
import com.example.laba9.domain.repositories.IMonsterRepository

class UpdateMonsterUseCase(
    private val repository: IMonsterRepository
) {
    suspend operator fun invoke(monster: Monster) {
        repository.updateMonster(monster)
    }
}