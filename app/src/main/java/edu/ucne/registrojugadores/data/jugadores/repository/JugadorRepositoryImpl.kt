package edu.ucne.registrojugadores.data.jugadores.repository

import edu.ucne.registrojugadores.data.jugadores.local.JugadorDao
import edu.ucne.registrojugadores.data.jugadores.mapper.toDomain
import edu.ucne.registrojugadores.data.jugadores.mapper.toEntity
import edu.ucne.registrojugadores.domain.jugadores.model.Jugador
import edu.ucne.registrojugadores.domain.jugadores.repository.JugadorRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class JugadorRepositoryImpl @Inject constructor(
    private val dao: JugadorDao,
) : JugadorRepository {
    override fun observeJugadores(): Flow<List<Jugador>> =
        dao.observeAll().map { list ->
            list.map {
                it.toDomain()
            }
        }

    override suspend fun delete(id: Int) =
        dao.deleteById(id)

    override suspend fun existsByNombres(nombres: String, idExcluido: Int) =
        dao.existsByNombres(nombres, idExcluido)

    override suspend fun getJugador(id: Int): Jugador? =
        dao.getById(id).toDomain()

    override suspend fun upsert(jugador: Jugador): Int {
        dao.save(jugador.toEntity())
        return jugador.jugadorId
    }
}