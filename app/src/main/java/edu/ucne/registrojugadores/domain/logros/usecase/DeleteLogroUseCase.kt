package edu.ucne.registrojugadores.domain.logros.usecase

import edu.ucne.registrojugadores.domain.logros.repository.LogroRepository
import javax.inject.Inject

class DeleteLogroUseCase @Inject constructor(
    private val repository: LogroRepository
) {
    suspend operator fun invoke(id: Int) = repository.delete(id)
}