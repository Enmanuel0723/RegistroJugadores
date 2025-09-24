package edu.ucne.registrojugadores.domain.logros.usecase

import edu.ucne.registrojugadores.domain.logros.model.Logro
import edu.ucne.registrojugadores.domain.logros.repository.LogroRepository
import javax.inject.Inject

class GetLogroUseCase @Inject constructor(
    private val repository: LogroRepository
) {
    suspend operator fun invoke(id: Int): Logro? = repository.getLogro(id)
}