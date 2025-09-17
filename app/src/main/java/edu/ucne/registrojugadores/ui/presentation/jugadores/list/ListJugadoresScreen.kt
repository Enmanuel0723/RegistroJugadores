package edu.ucne.registrojugadores.ui.presentation.jugadores.list

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import edu.ucne.registrojugadores.domain.jugadores.model.Jugador

@Composable
fun ListJugadoresScreen(
    onDrawer: () -> Unit = {},
    viewModel: ListJugadoresViewModel = hiltViewModel(),
    createJugador: () -> Unit,
    editJugador: (Int) -> Unit,
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    ListJugadoresBody(
        state = state,
        onEvent = viewModel::onEvent,
        createJugador = createJugador,
        editJugador = { editJugador(it) },
        onDrawer = onDrawer
    )
}

@Composable
fun ListJugadoresBody(
    state: ListJugadoresUiState,
    onEvent: (ListJugadoresUiEvent) -> Unit,
    createJugador: () -> Unit,
    editJugador: (Int) -> Unit,
    onDrawer: () -> Unit
) {
    Scaffold(
        topBar = {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("top_bar"),
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(
                    onClick = { onDrawer() },
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.List,
                        contentDescription = null
                    )
                }
                Text(
                    text = "Jugadores",
                    fontWeight = FontWeight.Bold,
                    style = MaterialTheme.typography.titleLarge
                )
            }
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = {
                    onEvent(ListJugadoresUiEvent.CreateNew)
                    createJugador()
                },
                modifier = Modifier.testTag("fab_add")
            ) {
                Icon(
                    imageVector = Icons.Filled.Add,
                    contentDescription = null
                )
            }
        }
    ) { padding ->
        Box(
            modifier = Modifier
                .padding(top = 32.dp)
                .fillMaxSize()
        ) {
            if (state.isLoading) {
                CircularProgressIndicator(
                    modifier = Modifier
                        .align(Alignment.Center)
                        .testTag("loading")
                )
            }
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp)
                    .testTag("jugadores_list")
            ) {
                items(state.jugadores) { jugador ->
                    JugadorCard(
                        jugador = jugador,
                        onClick = {
                            onEvent(ListJugadoresUiEvent.Edit(jugador.jugadorId))
                            editJugador(jugador.jugadorId)
                        },
                        onDelete = { onEvent(ListJugadoresUiEvent.Delete(jugador.jugadorId)) })
                }
            }
        }
    }
}

@Composable
fun JugadorCard(
    jugador: Jugador,
    onClick: (Jugador) -> Unit,
    onDelete: (Int) -> Unit,
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp)
            .testTag("jugador_card_${'$'}{jugador.jugadorId}")
            .clickable { onClick(jugador) }) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    jugador.nombres,
                    style = MaterialTheme.typography.titleMedium
                )
                Text("Partidas: ${jugador.partidas}")
            }
            TextButton(
                onClick = { onDelete(jugador.jugadorId) },
                modifier = Modifier.testTag("delete_button_${'$'}{jugador.jugadorId}")
            ) {
                Icon(Icons.Filled.Delete, null)
            }
        }
    }
}

@Preview
@Composable
private fun ListTaskBodyBodyPreview() {
    MaterialTheme {
        ListJugadoresBody(
            state = ListJugadoresUiState(
                jugadores = listOf(
                    Jugador(
                        jugadorId = 1,
                        nombres = "Prueba1",
                        partidas = 1
                    ),
                    Jugador(
                        jugadorId = 2,
                        nombres = "Prueba2",
                        partidas = 2
                    ),
                    Jugador(
                        jugadorId = 3,
                        nombres = "Prueba3",
                        partidas = 3
                    ),
                )
            ),
            onEvent = {},
            createJugador = {},
            editJugador = {},
            onDrawer = {}
        )
    }
}