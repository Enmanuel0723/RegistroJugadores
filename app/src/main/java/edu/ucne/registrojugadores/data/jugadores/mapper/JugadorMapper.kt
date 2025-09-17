package edu.ucne.registrojugadores.data.jugadores.mapper

import edu.ucne.registrojugadores.data.jugadores.local.JugadorEntity
import edu.ucne.registrojugadores.domain.jugadores.model.Jugador

fun JugadorEntity.toDomain(): Jugador = Jugador(
    jugadorId = jugadorId,
    nombres = nombres,
    partidas = partidas
)

fun Jugador.toEntity(): JugadorEntity = JugadorEntity(
    jugadorId = jugadorId,
    nombres = nombres,
    partidas = partidas
)