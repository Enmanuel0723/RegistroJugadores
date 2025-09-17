package edu.ucne.registrojugadores.domain.jugadores.usecase

import edu.ucne.registrojugadores.domain.jugadores.repository.JugadorRepository
import javax.inject.Inject

class ValidateNombresExistsUseCase @Inject constructor(
    private val repository: JugadorRepository
) {
    suspend operator fun invoke(nombres: String, idExcluido: Int): ValidationResult {
        val existe = repository.existsByNombres(
            nombres = nombres.trim().lowercase(),
            idExcluido = idExcluido
        )
        return if (existe){
            ValidationResult(
                isValid = false,
                error = "Ya existe un jugador con ese nombre"
            )
        } else {
            ValidationResult(true)
        }
    }
}