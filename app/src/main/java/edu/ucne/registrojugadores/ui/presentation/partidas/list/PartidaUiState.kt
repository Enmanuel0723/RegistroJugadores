package edu.ucne.registrojugadores.ui.presentation.partidas.list

import edu.ucne.registrojugadores.domain.partidas.model.Partida

data class PartidaUiState(
    val partidas: List<Partida> = emptyList(),
    val isSaving: Boolean = false,
    val isDeleting: Boolean = false,
    val message: String? = null
)