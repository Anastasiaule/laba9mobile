package com.example.laba9.data.repositories

import com.example.laba9.data.database.ParticipantDao
import com.example.laba9.data.mappers.ParticipantMapper
import com.example.laba9.domain.models.Participant
import com.example.laba9.domain.repositories.IParticipantRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class ParticipantRepositoryImpl(
    private val participantDao: ParticipantDao
) : IParticipantRepository {

    override suspend fun getAllParticipants(): List<Participant> {
        return withContext(Dispatchers.IO) {
            participantDao.loadAll()
                .let { ParticipantMapper.toDomainList(it) }
        }
    }

    override suspend fun getParticipantByName(name: String): Participant? {
        return withContext(Dispatchers.IO) {
            participantDao.getParticipantByName(name)
                ?.let { ParticipantMapper.toDomain(it) }
        }
    }

    override suspend fun addParticipant(participant: Participant): Long {
        return withContext(Dispatchers.IO) {
            val entity = ParticipantMapper.toEntity(participant)
            participantDao.insert(entity)
            entity.id ?: -1
        }
    }

    override suspend fun updateParticipant(participant: Participant) {
        withContext(Dispatchers.IO) {
            val entity = ParticipantMapper.toEntity(participant)
            participantDao.update(entity)
        }
    }

    override suspend fun deleteParticipant(participant: Participant) {
        withContext(Dispatchers.IO) {
            val entity = ParticipantMapper.toEntity(participant)
            participantDao.delete(entity)
        }
    }

    override suspend fun deleteParticipantByName(name: String): Boolean {
        return withContext(Dispatchers.IO) {
            val participant = participantDao.getParticipantByName(name)
            if (participant != null) {
                participantDao.delete(participant)
                true
            } else {
                false
            }
        }
    }

    override suspend fun clearAllParticipants() {
        withContext(Dispatchers.IO) {
            participantDao.deleteAll()
        }
    }
}