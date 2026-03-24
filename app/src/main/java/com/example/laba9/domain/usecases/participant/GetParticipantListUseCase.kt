package com.example.laba9.domain.usecases.participant

import com.example.laba9.domain.models.Participant
import com.example.laba9.domain.repositories.IParticipantRepository

/**
 * Use Case для получения списка участников
 * Single Responsibility - только получение списка
 */
class GetParticipantListUseCase(
    private val repository: IParticipantRepository
) {
    suspend operator fun invoke(): List<Participant> {
        return repository.getAllParticipants()
    }
}