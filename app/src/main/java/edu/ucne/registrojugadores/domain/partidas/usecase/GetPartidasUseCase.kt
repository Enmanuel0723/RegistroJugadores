package edu.ucne.registrojugadores.domain.partidas.usecase

import edu.ucne.registrojugadores.domain.partidas.model.Partida
import edu.ucne.registrojugadores.domain.partidas.repository.PartidaRepository
import javax.inject.Inject

class GetPartidaUseCase @Inject constructor(
    private val repository: PartidaRepository,
) {
    suspend operator fun invoke(id: Int): Partida? {
        return repository.getPartidaById(id)
    }
}