package edu.ucne.registrojugadores.data.database

import androidx.room.Database
import androidx.room.RoomDatabase
import edu.ucne.registrojugadores.data.jugadores.local.JugadorDao
import edu.ucne.registrojugadores.data.jugadores.local.JugadorEntity
import edu.ucne.registrojugadores.data.logros.local.LogroDao
import edu.ucne.registrojugadores.data.logros.local.LogroEntity
import edu.ucne.registrojugadores.data.partidas.local.PartidaDao
import edu.ucne.registrojugadores.data.partidas.local.PartidaEntity

@Database(
    entities = [
        JugadorEntity::class,
        PartidaEntity::class,
        LogroEntity::class
    ],
    version = 3,
    exportSchema = false
)
abstract class RegistroJugadoresDb : RoomDatabase() {
    abstract fun jugadorDao(): JugadorDao
    abstract fun partidaDao(): PartidaDao
    abstract fun logroDao(): LogroDao
}