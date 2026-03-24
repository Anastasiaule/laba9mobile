package com.example.laba9.data.mappers

import com.example.laba9.data.database.Participant as ParticipantEntity
import com.example.laba9.domain.models.Participant
object ParticipantMapper {

    fun toDomain(entity: ParticipantEntity): Participant {
        return Participant(
            id = entity.id,
            name = entity.name,
            type = entity.type,
            createdDate = entity.createdDate,
            monsterId = entity.monsterId,
            health = 100,  // Значение по умолчанию
            maxHealth = 100
        )
    }

    fun toEntity(domain: Participant): ParticipantEntity {
        return ParticipantEntity().apply {
            id = domain.id
            name = domain.name
            type = domain.type
            createdDate = domain.createdDate
            monsterId = domain.monsterId
        }
    }

    fun toDomainList(entities: List<ParticipantEntity>): List<Participant> {
        return entities.map { toDomain(it) }
    }

    fun toEntityList(domains: List<Participant>): List<ParticipantEntity> {
        return domains.map { toEntity(it) }
    }
}