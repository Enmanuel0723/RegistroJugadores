package edu.ucne.registrojugadores.data.logros.repository

import edu.ucne.registrojugadores.data.logros.local.LogroDao
import edu.ucne.registrojugadores.data.logros.mapper.toDomain
import edu.ucne.registrojugadores.data.logros.mapper.toEntity
import edu.ucne.registrojugadores.domain.logros.model.Logro
import edu.ucne.registrojugadores.domain.logros.repository.LogroRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class LogroRepositoryImpl @Inject constructor(
    private val dao: LogroDao,
) : LogroRepository {
    override suspend fun getLogro(id: Int): Logro? =
        dao.getLogroById(id)?.toDomain()

    override fun observeLogros(): Flow<List<Logro>> = dao.getAllLogros().map { list ->
        list.map { it.toDomain() }
    }

    override suspend fun delete(id: Int) {
        dao.deleteLogro(dao.getLogroById(id)!!)
    }

    override suspend fun upsert(logro: Logro): Int {
        dao.insertLogro(logro.toEntity())
        return logro.logroId
    }
}