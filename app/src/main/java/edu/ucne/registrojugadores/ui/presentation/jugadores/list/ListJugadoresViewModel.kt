package edu.ucne.registrojugadores.ui.presentation.jugadores.list

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import edu.ucne.registrojugadores.domain.jugadores.usecase.DeleteJugadorUseCase
import edu.ucne.registrojugadores.domain.jugadores.usecase.GetJugadorUseCase
import edu.ucne.registrojugadores.domain.jugadores.usecase.ObserveJugadoresUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ListJugadoresViewModel @Inject constructor(
    private val observeTasksUseCase: ObserveJugadoresUseCase,
    private val deleteTaskUseCase: DeleteJugadorUseCase,
    private val getJugadorUseCase: GetJugadorUseCase,
) : ViewModel() {
    private val _state = MutableStateFlow(ListJugadoresUiState(isLoading = true))
    val state: StateFlow<ListJugadoresUiState> = _state.asStateFlow()

    init {
        onEvent(ListJugadoresUiEvent.Load)
    }

    fun onEvent(event: ListJugadoresUiEvent) {
        when (event) {
            ListJugadoresUiEvent.Load -> observe()
            is ListJugadoresUiEvent.Delete -> onDelete(event.id)
            ListJugadoresUiEvent.CreateNew -> _state.update { it.copy(navigateToCreate = true) }
            is ListJugadoresUiEvent.Edit -> onEdit(event.id)
            is ListJugadoresUiEvent.ShowMessage -> _state.update { it.copy(message = event.message) }
        }
    }

    private fun observe() {
        viewModelScope.launch {
            observeTasksUseCase().collectLatest { list ->
                _state.update {
                    it.copy(
                        isLoading = false,
                        jugadores = list,
                        message = null
                    )
                }
            }
        }
    }

    fun onNavigationHandled() {
        _state.update {
            it.copy(
                navigateToCreate = false,
                navigateToEditId = null
            )
        }
    }

    private fun onEdit(id: Int) {
        viewModelScope.launch {
            val jugadorId = getJugadorUseCase(id)?.jugadorId
            _state.update { it.copy(navigateToEditId = jugadorId) }
        }
    }

    private fun onDelete(id: Int) {
        viewModelScope.launch {
            deleteTaskUseCase(id)
            onEvent(ListJugadoresUiEvent.ShowMessage("Eliminado!"))
        }
    }
}