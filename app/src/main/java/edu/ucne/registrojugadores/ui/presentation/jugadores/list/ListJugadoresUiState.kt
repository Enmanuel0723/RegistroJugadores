package edu.ucne.registrojugadores.ui.presentation.jugadores.list

import edu.ucne.registrojugadores.domain.jugadores.model.Jugador

data class ListJugadoresUiState(
    val isLoading: Boolean = false,
    val jugadores: List<Jugador> = emptyList(),
    val message: String? = null,
    val navigateToCreate: Boolean = false,
    val navigateToEditId: Int? = null
)