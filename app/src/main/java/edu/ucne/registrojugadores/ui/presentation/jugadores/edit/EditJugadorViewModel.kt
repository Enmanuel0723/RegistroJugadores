package edu.ucne.registrojugadores.ui.presentation.jugadores.edit

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import edu.ucne.registrojugadores.domain.jugadores.model.Jugador
import edu.ucne.registrojugadores.domain.jugadores.usecase.DeleteJugadorUseCase
import edu.ucne.registrojugadores.domain.jugadores.usecase.GetJugadorUseCase
import edu.ucne.registrojugadores.domain.jugadores.usecase.UpsertJugadorUseCase
import edu.ucne.registrojugadores.domain.jugadores.usecase.ValidateNombresExistsUseCase
import edu.ucne.registrojugadores.domain.jugadores.usecase.validateNombres
import edu.ucne.registrojugadores.domain.jugadores.usecase.validatePartidas
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class EditJugadorViewModel @Inject constructor(
    private val getJugadorUseCase: GetJugadorUseCase,
    private val upsertJugadorUseCase: UpsertJugadorUseCase,
    private val deleteJugadorUseCase: DeleteJugadorUseCase,
    private val validateNombresExistsUseCase: ValidateNombresExistsUseCase,
) : ViewModel() {
    private val _state = MutableStateFlow(EditJugadorUiState())
    val state: StateFlow<EditJugadorUiState> = _state.asStateFlow()

    fun onEvent(event: EditJugadorUiEvent) {
        when (event) {
            is EditJugadorUiEvent.Load -> onLoad(event.id)
            is EditJugadorUiEvent.NombresChanged -> _state.update {
                it.copy(
                    nombres = event.value,
                    errorNombres = null
                )
            }

            is EditJugadorUiEvent.PartidasChanged -> _state.update {
                it.copy(
                    partidas = event.value,
                    errorPartidas = null
                )
            }

            EditJugadorUiEvent.Save -> onSave()
            EditJugadorUiEvent.Delete -> onDelete()
        }
    }

    private fun onLoad(id: Int?) {
        if (id == null || id == 0) {
            _state.update {
                it.copy(
                    isNew = true,
                    jugadorId = null
                )
            }
            return
        }
        viewModelScope.launch {
            val jugador = getJugadorUseCase(id)
            if (jugador != null) {
                _state.update {
                    it.copy(
                        isNew = false,
                        jugadorId = jugador.jugadorId,
                        nombres = jugador.nombres,
                        partidas = jugador.partidas.toString()
                    )
                }
            }
        }
    }

    private fun onSave() {
        viewModelScope.launch {
            val id = state.value.jugadorId ?: 0
            val nombres = state.value.nombres
            val nombresValidation = validateNombres(nombres)
            val nombresDuplicadosValidation = validateNombresExistsUseCase(
                nombres = nombres,
                idExcluido = id
            )
            val partidasValidation = validatePartidas(state.value.partidas)
            if (!nombresValidation.isValid || !partidasValidation.isValid || !nombresDuplicadosValidation.isValid) {
                _state.update {
                    it.copy(
                        errorNombres = nombresValidation.error,
                        errorPartidas = partidasValidation.error,
                        errorNombreVacio = nombresDuplicadosValidation.error
                    )
                }
                return@launch
            }
            _state.update { it.copy(isSaving = true) }
            val jugador = Jugador(
                jugadorId = id,
                nombres = nombres,
                partidas = state.value.partidas.toInt()
            )
            val result = upsertJugadorUseCase(jugador)
            result.onSuccess { newId ->
                _state.update {
                    it.copy(
                        isSaving = false,
                        saved = true,
                        jugadorId = newId
                    )
                }
            }.onFailure { e ->
                _state.update { it.copy(isSaving = false) }
            }
        }
    }

    private fun onDelete() {
        val id = state.value.jugadorId ?: return
        viewModelScope.launch {
            _state.update { it.copy(isDeleting = true) }
            deleteJugadorUseCase(id)
            _state.update {
                it.copy(
                    isDeleting = false,
                    deleted = true
                )
            }
        }
    }
}