package edu.ucne.registrojugadores.domain.partidas.usecase

import edu.ucne.registrojugadores.domain.partidas.repository.PartidaRepository
import javax.inject.Inject

class ObservePartidaUseCase @Inject constructor(
    private val repository: PartidaRepository
) {
    operator fun invoke() = repository.getPartidas()
}