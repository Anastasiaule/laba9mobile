package com.example.laba9.domain.repositories

interface INetworkRepository {
    suspend fun searchMonster(name: String): NetworkMonsterResult
    suspend fun monsterExists(name: String): Boolean

    data class NetworkMonsterResult(
        val name: String,
        val hitPoints: Int,
        val armorClass: Int,
        val challengeRating: Double,
        val type: String,
        val size: String,
        val alignment: String,
        val strength: Int,
        val dexterity: Int,
        val constitution: Int,
        val intelligence: Int,
        val wisdom: Int,
        val charisma: Int,
        val actions: String
    )
}