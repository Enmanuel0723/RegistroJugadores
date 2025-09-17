package edu.ucne.registrojugadores.domain.jugadores.repository

import edu.ucne.registrojugadores.domain.jugadores.model.Jugador
import kotlinx.coroutines.flow.Flow

interface JugadorRepository {
    fun observeJugadores(): Flow<List<Jugador>>
    suspend fun getJugador(id: Int): Jugador?
    suspend fun upsert(jugador: Jugador): Int
    suspend fun delete(id: Int)
    suspend fun existsByNombres(nombres: String, idExcluido: Int): Boolean
}