package com.example.laba9.data.mappers

import com.example.laba9.data.database.Monster as MonsterEntity
import com.example.laba9.domain.models.Monster

object MonsterMapper {

    fun toDomain(entity: MonsterEntity): Monster {
        return Monster(
            id = entity.id,
            name = entity.name,
            type = entity.type,
            health = entity.health,
            damage = entity.damage,
            description = entity.description ?: "",
            challengeRating = 0.0,  // Значение по умолчанию
            armorClass = 10
        )
    }

    fun toEntity(domain: Monster): MonsterEntity {
        return MonsterEntity().apply {
            id = domain.id
            name = domain.name
            type = domain.type
            health = domain.health
            damage = domain.damage
            description = domain.description
        }
    }

    fun toDomainList(entities: List<MonsterEntity>): List<Monster> {
        return entities.map { toDomain(it) }
    }

    fun toEntityList(domains: List<Monster>): List<MonsterEntity> {
        return domains.map { toEntity(it) }
    }
}