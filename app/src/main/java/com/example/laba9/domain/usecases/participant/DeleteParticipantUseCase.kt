package com.example.laba9.domain.usecases.participant

import com.example.laba9.domain.models.Participant
import com.example.laba9.domain.repositories.IParticipantRepository

/**
 * Use Case для удаления участника
 */
class DeleteParticipantUseCase(
    private val repository: IParticipantRepository
) {
    suspend operator fun invoke(participant: Participant): Result<Unit> {
        return try {
            repository.deleteParticipant(participant)
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun invokeByName(name: String): Result<Unit> {
        return try {
            val participant = repository.getParticipantByName(name)
            if (participant != null) {
                repository.deleteParticipant(participant)
                Result.success(Unit)
            } else {
                Result.failure(Exception("Участник не найден"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}