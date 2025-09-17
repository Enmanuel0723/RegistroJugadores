package edu.ucne.registrojugadores.data.database

import androidx.room.Database
import androidx.room.RoomDatabase
import edu.ucne.registrojugadores.data.jugadores.local.JugadorDao
import edu.ucne.registrojugadores.data.jugadores.local.JugadorEntity
import edu.ucne.registrojugadores.data.partidas.local.PartidaDao
import edu.ucne.registrojugadores.data.partidas.local.PartidaEntity

@Database(
    entities = [
        JugadorEntity::class,
        PartidaEntity::class
    ],
    version = 2,
    exportSchema = false
)
abstract class RegistroJugadoresDb : RoomDatabase() {
    abstract fun jugadorDao(): JugadorDao
    abstract fun partidaDao(): PartidaDao
}