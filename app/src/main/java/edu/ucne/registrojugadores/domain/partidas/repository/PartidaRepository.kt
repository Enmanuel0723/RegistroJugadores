package edu.ucne.registrojugadores.domain.partidas.repository

import edu.ucne.registrojugadores.domain.partidas.model.Partida
import kotlinx.coroutines.flow.Flow

interface PartidaRepository {
    fun getPartidas(): Flow<List<Partida>>
    suspend fun getPartidaById(id: Int): Partida?
    suspend fun insertar(partida: Partida)
    suspend fun actualizar(partida: Partida)
    suspend fun eliminar(partida: Partida)
}