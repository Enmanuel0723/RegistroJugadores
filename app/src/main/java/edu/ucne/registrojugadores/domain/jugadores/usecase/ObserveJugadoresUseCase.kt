package edu.ucne.registrojugadores.domain.jugadores.usecase

import edu.ucne.registrojugadores.domain.jugadores.model.Jugador
import edu.ucne.registrojugadores.domain.jugadores.repository.JugadorRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class ObserveJugadoresUseCase @Inject constructor(
    private val repository: JugadorRepository
) {
    operator fun invoke(): Flow<List<Jugador>> = repository.observeJugadores()
}