package edu.ucne.registrojugadores.ui.presentation.jugadores.list

sealed interface ListJugadoresUiEvent {
    data object Load : ListJugadoresUiEvent
    data class Delete(val id: Int) : ListJugadoresUiEvent
    data object CreateNew : ListJugadoresUiEvent
    data class Edit(val id: Int) : ListJugadoresUiEvent
    data class ShowMessage(val message: String) : ListJugadoresUiEvent
}