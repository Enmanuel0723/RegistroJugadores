package edu.ucne.registrojugadores.ui.presentation.jugadores.edit

data class EditJugadorUiState(
    val jugadorId: Int? = null,
    val nombres: String = "",
    val partidas: String = "",
    val errorNombres: String? = null,
    val errorPartidas: String? = null,
    val errorNombreVacio: String? = null,
    val isSaving: Boolean = false,
    val isDeleting: Boolean = false,
    val isNew: Boolean = true,
    val saved: Boolean = false,
    val deleted: Boolean = false
)
