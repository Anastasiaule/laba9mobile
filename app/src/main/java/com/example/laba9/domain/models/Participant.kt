package com.example.laba9.domain.models

import java.util.Date

data class Participant(
    val id: Long? = null,
    val name: String,
    val type: String = "Игрок",  // Было "Player"
    val createdDate: Date = Date(),
    val monsterId: Long? = null,
    val health: Int = 100,        // Добавить значение по умолчанию
    val maxHealth: Int = 100      // Добавить значение по умолчанию
) {
    fun isAlive(): Boolean = health > 0
    fun getHealthPercent(): Float = health.toFloat() / maxHealth.toFloat()
    fun getDisplayName(): String = when (type) {
        "Босс" -> "👑 $name"
        "Монстр" -> "👹 $name"
        else -> "⚔️ $name"
    }
}