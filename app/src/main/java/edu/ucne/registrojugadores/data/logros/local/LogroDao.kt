package edu.ucne.registrojugadores.data.logros.local

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface LogroDao {
    @Query("SELECT * FROM Logros ORDER BY logroId DESC")
    fun getAllLogros(): Flow<List<LogroEntity>>

    @Upsert
    suspend fun insertLogro(logro: LogroEntity)

    @Delete
    suspend fun deleteLogro(logro: LogroEntity)

    @Query("SELECT * FROM Logros WHERE logroId = :id")
    suspend fun getLogroById(id: Int): LogroEntity?
}