package edu.ucne.registrojugadores.data.partidas.mapper

import edu.ucne.registrojugadores.data.partidas.local.PartidaEntity
import edu.ucne.registrojugadores.domain.partidas.model.Partida

fun PartidaEntity.toDomain(): Partida {
    return Partida(
        partidaId = this.partidaId,
        fecha = this.fecha,
        jugador1Id = this.jugador1Id,
        jugador2Id = this.jugador2Id,
        ganadorId = this.ganadorId,
        esFinalizada = this.esFinalizada
    )
}

// Domain → Entity
fun Partida.toEntity(): PartidaEntity {
    return PartidaEntity(
        partidaId = this.partidaId,
        fecha = this.fecha,
        jugador1Id = this.jugador1Id,
        jugador2Id = this.jugador2Id,
        ganadorId = this.ganadorId,
        esFinalizada = this.esFinalizada
    )
}

fun List<PartidaEntity>.toDomainList(): List<Partida> {
    return this.map { it.toDomain() }
}