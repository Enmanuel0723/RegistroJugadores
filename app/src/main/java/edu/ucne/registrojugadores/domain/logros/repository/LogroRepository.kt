package edu.ucne.registrojugadores.domain.logros.repository

import edu.ucne.registrojugadores.domain.logros.model.Logro
import kotlinx.coroutines.flow.Flow

interface LogroRepository {
    suspend fun getLogro(id: Int): Logro?
    suspend fun delete(id: Int)
    suspend fun upsert(logro: Logro): Int
    fun observeLogros(): Flow<List<Logro>>
}