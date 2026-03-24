package com.example.laba9.domain.usecases.participant

import com.example.laba9.domain.models.Participant
import com.example.laba9.domain.repositories.IParticipantRepository

/**
 * Use Case для добавления участника
 */
class AddParticipantUseCase(
    private val repository: IParticipantRepository
) {
    suspend operator fun invoke(name: String, type: String = "Player"): Result<Participant> {
        return try {
            val existing = repository.getParticipantByName(name)
            if (existing != null) {
                Result.failure(Exception("Участник уже существует"))
            } else {
                val participant = Participant(name = name, type = type,)
                val id = repository.addParticipant(participant)
                Result.success(participant.copy(id = id))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}