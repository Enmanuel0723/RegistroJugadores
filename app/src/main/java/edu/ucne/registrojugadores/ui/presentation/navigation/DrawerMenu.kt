package edu.ucne.registrojugadores.ui.presentation.navigation

import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AddReaction
import androidx.compose.material.icons.filled.Leaderboard
import androidx.compose.material.icons.filled.Scoreboard
import androidx.compose.material.icons.filled.SportsEsports
import androidx.compose.material3.DrawerState
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import kotlinx.coroutines.launch

@Composable
fun DrawerMenu(
    drawerState: DrawerState,
    navHostController: NavHostController,
    content: @Composable () -> Unit
) {
    val selectedItem = remember { mutableStateOf("Jugadores") }
    val scope = rememberCoroutineScope()

    fun handleItemClick(destination: Screen, item: String) {
        navHostController.navigate(destination)
        selectedItem.value = item
        scope.launch { drawerState.close() }
    }
    ModalNavigationDrawer(
        drawerContent = {
            ModalDrawerSheet(
                modifier = Modifier.width(280.dp)
            ) {
                Spacer(modifier = Modifier.height(16.dp))
                Text(
                    text = "Menú",
                    style = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.Bold,
                    color = Color.DarkGray,
                    modifier = Modifier.padding(16.dp)
                )
                HorizontalDivider()
                Spacer(modifier = Modifier.height(16.dp))

                LazyColumn {
                    item {
                        DrawerItem(
                            title = "Jugadores",
                            icon = Icons.Filled.AddReaction,
                            isSelected = selectedItem.value == "Jugadores"
                        ) {
                            handleItemClick(Screen.ListJugadoresScreen, it)
                        }
                        DrawerItem(
                            title = "Partidas",
                            icon = Icons.Filled.Scoreboard,
                            isSelected = selectedItem.value == "Partidas"
                        ) {
                            handleItemClick(Screen.ListPartidasScreen, it)
                        }
                        DrawerItem(
                            title = "Tic Tac Toe",
                            icon = Icons.Filled.SportsEsports,
                            isSelected = selectedItem.value == "Tic Tac Toe"
                        ) {
                            handleItemClick(Screen.TicTacToe, it)
                        }
                        DrawerItem(
                            title = "Logros",
                            icon = Icons.Filled.Leaderboard,
                            isSelected = selectedItem.value == "Logros"
                        ) {
                            handleItemClick(Screen.ListLogrosScreen, it)
                        }
                    }
                }
            }
        },
        drawerState = drawerState
    ){
        content()
    }
}