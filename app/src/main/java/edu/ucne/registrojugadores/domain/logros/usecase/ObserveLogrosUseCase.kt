package edu.ucne.registrojugadores.domain.logros.usecase

import edu.ucne.registrojugadores.domain.logros.model.Logro
import edu.ucne.registrojugadores.domain.logros.repository.LogroRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class ObserveLogrosUseCase @Inject constructor(
    private val repository: LogroRepository
) {
    operator fun invoke(): Flow<List<Logro>> = repository.observeLogros()
}