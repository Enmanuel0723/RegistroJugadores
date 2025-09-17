package edu.ucne.registrojugadores.data.jugadores.local

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Query
import androidx.room.Upsert
import kotlinx.coroutines.flow.Flow

@Dao
interface JugadorDao {
    @Query("""
        select * from jugadores
        order by jugadorId desc
    """)
    fun observeAll(): Flow<List<JugadorEntity>>

    @Query("""
        select * from jugadores
        where jugadorId = :id
    """)
    suspend fun getById(id: Int): JugadorEntity

    @Delete
    suspend fun delete(jugador: JugadorEntity)

    @Upsert
    suspend fun save(jugador: JugadorEntity)

    @Query("delete from jugadores where jugadorId = :id")
    suspend fun deleteById(id: Int)

    @Query("""
        select exists(
            select 1 from jugadores 
            where nombres = :nombres 
            and (:idExcluido is null or jugadorId != :idExcluido)
        )
    """)
    suspend fun existsByNombres(nombres: String, idExcluido: Int): Boolean
}