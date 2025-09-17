package edu.ucne.registrojugadores.ui.presentation.jugadores.edit

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowLeft
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import edu.ucne.registrojugadores.ui.presentation.jugadores.edit.EditJugadorUiEvent
import kotlin.Unit

@Composable
fun EditJugadorScreen(
    viewModel: EditJugadorViewModel = hiltViewModel(),
    goBack: () -> Unit,
    jugadorId: Int
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    EditJugadorBody(
        state = state,
        onEvent = viewModel::onEvent,
        goBack = goBack
    )

    LaunchedEffect(jugadorId) {
        viewModel.onEvent(EditJugadorUiEvent.Load(jugadorId))
    }
}

@Composable
private fun EditJugadorBody(
    state: EditJugadorUiState,
    onEvent: (EditJugadorUiEvent) -> Unit,
    goBack: () -> Unit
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
                    onClick = { goBack() },
                    modifier = Modifier.testTag("back_button")
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.KeyboardArrowLeft,
                        contentDescription = null
                    )
                }
                Text(
                    text = "Jugador",
                    fontWeight = FontWeight.Bold,
                    style = MaterialTheme.typography.titleLarge
                )
            }
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
        ) {
            OutlinedTextField(
                value = state.nombres,
                onValueChange = { onEvent(EditJugadorUiEvent.NombresChanged(it)) },
                label = { Text("Nombres") },
                isError = state.errorNombres != null,
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("input_nombres")
            )
            when {
                state.errorNombres != null -> Text(
                    text = state.errorNombres,
                    color = MaterialTheme.colorScheme.error
                )

                state.errorNombreVacio != null -> Text(
                        text = state.errorNombreVacio,
                color = MaterialTheme.colorScheme.error
                    )
            }
            Spacer(Modifier.height(12.dp))
            OutlinedTextField(
                value = state.partidas,
                onValueChange = { onEvent(EditJugadorUiEvent.PartidasChanged(it)) },
                label = { Text("Partidas") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                isError = state.errorPartidas != null,
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("input_partidas")
            )
            if (state.errorPartidas != null) Text(
                state.errorPartidas,
                color = MaterialTheme.colorScheme.error
            )
            Spacer(Modifier.height(16.dp))
            Row {
                Button(
                    onClick = { onEvent(EditJugadorUiEvent.Save) },
                    enabled = !state.isSaving,
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("btn_guardar")
                ) { Text("Guardar") }
                Spacer(Modifier.width(8.dp))
                if (state.jugadorId != null) {
                    OutlinedButton(
                        onClick = { onEvent(EditJugadorUiEvent.Delete) },
                        enabled = !state.isDeleting,
                        modifier = Modifier.testTag("btn_eliminar")
                    ) { Text("Eliminar") }
                }
            }
        }
    }
}

@Preview
@Composable
private fun EditJugadorBodyPreview() {
    val state = EditJugadorUiState()
    MaterialTheme {
        EditJugadorBody(
            state = state,
            onEvent = {},
        ) {}
    }
}