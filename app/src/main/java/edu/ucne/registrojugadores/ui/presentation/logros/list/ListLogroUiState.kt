package edu.ucne.registrojugadores.ui.presentation.logros.list

import edu.ucne.registrojugadores.domain.logros.model.Logro

data class ListLogroUiState(
    val logros: List<Logro> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null
)