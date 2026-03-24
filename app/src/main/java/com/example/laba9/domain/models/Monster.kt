package com.example.laba9.domain.models

/**
 * Domain модель монстра
 * Не зависит от фреймворков, чистая Kotlin
 */
data class Monster(
    val id: Long? = null,
    val name: String,
    val type: String,
    val health: Int,
    val damage: Int,
    val description: String = "",
    val challengeRating: Double = 0.0,
    val armorClass: Int = 10,
    val isLegendary: Boolean = false
) {
    fun getDisplayString(): String = "$name (CR $challengeRating) - $health HP, AC $armorClass"

    fun getModifier(score: Int): Int = (score - 10) / 2
}