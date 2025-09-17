package edu.ucne.registrojugadores.domain.jugadores.usecase

import edu.ucne.registrojugadores.domain.jugadores.repository.JugadorRepository
import javax.inject.Inject

class GetJugadorUseCase @Inject constructor(
    private val repository: JugadorRepository
) {
    suspend operator fun invoke(id: Int) = repository.getJugador(id)
}