package edu.ucne.registrojugadores.data.partidas.local

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface PartidaDao {
    @Delete
    suspend fun eliminar(partida: PartidaEntity)

    @Update
    suspend fun actualizar(partida: PartidaEntity)

    @Query("""
        select * from partidas 
        order BY fecha desc
    """)
    fun getPartidas(): Flow<List<PartidaEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertar(partida: PartidaEntity)

    @Query("""
        select * from partidas 
        where partidaId = :id limit 1
    """)
    suspend fun getPartidaById(id: Int): PartidaEntity?
}