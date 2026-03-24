package com.example.laba9.domain.usecases.participant

import com.example.laba9.domain.models.Participant
import com.example.laba9.domain.repositories.IParticipantRepository

class UpdateParticipantUseCase(
    private val repository: IParticipantRepository
) {
    suspend operator fun invoke(participant: Participant): Result<Unit> {
        return try {
            repository.updateParticipant(participant)
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}