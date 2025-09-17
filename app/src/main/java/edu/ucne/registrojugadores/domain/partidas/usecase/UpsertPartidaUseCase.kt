package edu.ucne.registrojugadores.domain.partidas.usecase

import edu.ucne.registrojugadores.domain.partidas.model.Partida
import edu.ucne.registrojugadores.domain.partidas.repository.PartidaRepository
import javax.inject.Inject

class UpsertPartidaUseCase @Inject constructor(
    private val repository: PartidaRepository
) {
    suspend operator fun invoke(partida: Partida) {
        if (partida.partidaId == 0) repository.insertar(partida)
         else repository.actualizar(partida)
    }
}