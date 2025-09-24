package edu.ucne.registrojugadores.ui.presentation.logros.list

sealed class ListLogroUiEvent {
    data class OnLogroClicked(val logroId: Int) : ListLogroUiEvent()
}