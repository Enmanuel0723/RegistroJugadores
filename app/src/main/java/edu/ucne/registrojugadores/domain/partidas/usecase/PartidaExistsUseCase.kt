package edu.ucne.registrojugadores.domain.partidas.usecase

import edu.ucne.registrojugadores.domain.partidas.model.Partida
import edu.ucne.registrojugadores.domain.partidas.repository.PartidaRepository
import kotlinx.coroutines.flow.first
import javax.inject.Inject

class PartidaExistsUseCase @Inject constructor(
    private val repository: PartidaRepository
) {
    suspend operator fun invoke(jugador1Id: Int, jugador2Id: Int, fecha: String): Boolean {
        val partidas = repository.getPartidas().first()

        return partidas.any {
            it.jugador1Id == jugador1Id &&
                    it.jugador2Id == jugador2Id &&
                    it.fecha == fecha
        }
    }
}