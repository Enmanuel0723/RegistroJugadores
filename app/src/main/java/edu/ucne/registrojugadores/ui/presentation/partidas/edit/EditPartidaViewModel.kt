package edu.ucne.registrojugadores.ui.presentation.partidas.edit

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import edu.ucne.registrojugadores.domain.jugadores.model.Jugador
import edu.ucne.registrojugadores.domain.jugadores.usecase.GetJugadorUseCase
import edu.ucne.registrojugadores.domain.jugadores.usecase.ObserveJugadoresUseCase
import edu.ucne.registrojugadores.domain.partidas.model.Partida
import edu.ucne.registrojugadores.domain.partidas.usecase.GetPartidaUseCase
import edu.ucne.registrojugadores.domain.partidas.usecase.UpsertPartidaUseCase
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject
import java.text.SimpleDateFormat
import java.util.*

@HiltViewModel
class EditPartidaViewModel @Inject constructor(
    private val upsertPartidaUseCase: UpsertPartidaUseCase,
    private val getPartidaUseCase: GetPartidaUseCase,
    private val observeJugadores: ObserveJugadoresUseCase,
) : ViewModel() {

    private val _state = MutableStateFlow(EditPartidaUiState())
    val state: StateFlow<EditPartidaUiState> = _state.asStateFlow()

    fun loadPartida(partidaId: Int?) {
        viewModelScope.launch {
            val jugadores = getAllPlayers()
            _state.update { it.copy(jugadores = jugadores) }

            if (partidaId != null) {
                val partida = getPartidaUseCase(partidaId)
                if (partida != null) {
                    _state.update {
                        EditPartidaUiState.fromPartida(partida).copy(
                            jugador1 = jugadores.find { j -> j.jugadorId == partida.jugador1Id },
                            jugador2 = jugadores.find { j -> j.jugadorId == partida.jugador2Id },
                            ganador = partida.ganadorId?.let { id -> jugadores.find { j -> j.jugadorId == id } }
                        )
                    }
                }
            }
        }
    }

    fun onEvent(event: EditPartidaUiEvent) {
        when (event) {
            is EditPartidaUiEvent.SelectJugador1 -> _state.update { it.copy(jugador1 = event.jugador) }
            is EditPartidaUiEvent.SelectJugador2 -> _state.update { it.copy(jugador2 = event.jugador) }
            is EditPartidaUiEvent.SelectGanador -> _state.update { it.copy(ganador = event.jugador) }
            is EditPartidaUiEvent.ToggleFinalizada -> _state.update { it.copy(esFinalizada = event.value) }
            EditPartidaUiEvent.SavePartida -> savePartida()
        }
    }

    private fun savePartida() {
        viewModelScope.launch {
            val currentState = _state.value
            val jugador1Id = currentState.jugador1?.jugadorId ?: return@launch
            val jugador2Id = currentState.jugador2?.jugadorId ?: return@launch
            val ganadorId = currentState.ganador?.jugadorId

            val fecha = SimpleDateFormat("dd-MM-yyyy HH:mm:ss", Locale.getDefault()).format(Date())

            val partida = Partida(
                partidaId = currentState.partidaId ?: 0,
                fecha = fecha,
                jugador1Id = jugador1Id,
                jugador2Id = jugador2Id,
                ganadorId = ganadorId,
                esFinalizada = currentState.esFinalizada
            )
            upsertPartidaUseCase(partida)
            _state.update { it.copy(saved = true) }
        }
    }

    private suspend fun getAllPlayers(): List<Jugador> =
        observeJugadores().first()
}