package edu.ucne.registrojugadores.ui.presentation.logros.edit

sealed interface EditLogroUiEvent {
    data class OnNombreChanged(val nombre: String) : EditLogroUiEvent
    data class OnDescripcionChanged(val descripcion: String) : EditLogroUiEvent
    data object OnSaveClicked : EditLogroUiEvent
}