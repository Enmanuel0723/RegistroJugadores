package edu.ucne.registrojugadores.data.logros.mapper

import edu.ucne.registrojugadores.data.logros.local.LogroEntity
import edu.ucne.registrojugadores.domain.logros.model.Logro

fun Logro.toEntity(): LogroEntity {
    return LogroEntity(
        logroId = this.logroId,
        nombre = this.nombre,
        descripcion = this.descripcion
    )
}

fun LogroEntity.toDomain(): Logro {
    return Logro(
        logroId = this.logroId,
        nombre = this.nombre,
        descripcion = this.descripcion
    )
}

fun List<LogroEntity>.toDomainList(): List<Logro> {
    return this.map { it.toDomain() }
}