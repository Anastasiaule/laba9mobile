package com.example.laba9.domain.usecases.network

import com.example.laba9.domain.models.Monster
import com.example.laba9.domain.repositories.INetworkRepository

class SearchMonsterOnlineUseCase(
    private val networkRepository: INetworkRepository
) {
    suspend operator fun invoke(name: String): Result<Monster> {
        return try {
            val result = networkRepository.searchMonster(name)

            val monster = Monster(
                name = result.name.replaceFirstChar { if (it.isLowerCase()) it.titlecase() else it.toString() },
                type = result.type,
                health = result.hitPoints,
                damage = (result.challengeRating * 8 + 5).toInt(),
                description = result.actions.take(200),
                challengeRating = result.challengeRating,
                armorClass = result.armorClass,
                isLegendary = result.challengeRating >= 10
            )

            Result.success(monster)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}