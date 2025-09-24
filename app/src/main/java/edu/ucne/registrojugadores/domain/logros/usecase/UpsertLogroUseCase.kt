package edu.ucne.registrojugadores.domain.logros.usecase

import edu.ucne.registrojugadores.domain.logros.model.Logro
import edu.ucne.registrojugadores.domain.logros.repository.LogroRepository
import javax.inject.Inject

class UpsertLogroUseCase @Inject constructor(
    private val repository: LogroRepository
) {
    suspend operator fun invoke(logro: Logro): Int {
        return repository.upsert(logro)
    }
}