package edu.ucne.registrojugadores.domain.jugadores.usecase

data class ValidationResult(
    val isValid: Boolean,
    val error: String? = null
)

fun validateNombres(value: String): ValidationResult {
    value.trim().lowercase()
    if(value.isBlank()) return ValidationResult(false, "El nombre es obligatorio")
    if(value.length < 3) return ValidationResult(false, "Mínimo 3 caracteres")
    return ValidationResult(true)
}

fun validatePartidas(value: String): ValidationResult {
    value.trim()
    if (value.isBlank()) return ValidationResult(false, "La cantidad de partidas es obligatorio")
    val number = value.toIntOrNull() ?: return ValidationResult(false, "Debe ser número entero")
    if (number <= 0) return ValidationResult(false, "Debe ser mayor que 0")
    return ValidationResult(true)
}
