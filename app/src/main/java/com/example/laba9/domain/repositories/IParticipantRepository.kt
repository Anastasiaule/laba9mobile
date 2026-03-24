package com.example.laba9.domain.repositories

import com.example.laba9.domain.models.Participant

interface IParticipantRepository {
    suspend fun getAllParticipants(): List<Participant>
    suspend fun getParticipantByName(name: String): Participant?
    suspend fun addParticipant(participant: Participant): Long
    suspend fun updateParticipant(participant: Participant)
    suspend fun deleteParticipant(participant: Participant)
    suspend fun deleteParticipantByName(name: String): Boolean  // Добавить
    suspend fun clearAllParticipants()
}