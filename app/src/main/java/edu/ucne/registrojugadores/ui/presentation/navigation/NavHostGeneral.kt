package edu.ucne.registrojugadores.ui.presentation.navigation

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.Scaffold
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.toRoute
import edu.ucne.registrojugadores.ui.presentation.jugadores.edit.EditJugadorScreen
import edu.ucne.registrojugadores.ui.presentation.jugadores.list.ListJugadoresScreen
import edu.ucne.registrojugadores.ui.presentation.logros.edit.EditLogroScreen
import edu.ucne.registrojugadores.ui.presentation.logros.list.ListLogroScreen
import edu.ucne.registrojugadores.ui.presentation.partidas.edit.EditPartidaScreen
import edu.ucne.registrojugadores.ui.presentation.partidas.list.ListPartidaScreen
import edu.ucne.registrojugadores.ui.presentation.tictactoe.TicTacToeScreen
import kotlinx.coroutines.launch

@Composable
fun NavHostGeneral(
    nav: NavHostController,
) {
    val scope = rememberCoroutineScope()
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)

    DrawerMenu(
        drawerState = drawerState,
        navHostController = nav
    ) {
        Scaffold { innerPadding ->
            NavHost(
                navController = nav,
                startDestination = Screen.ListJugadoresScreen,
                modifier = Modifier
                    .padding(innerPadding)
                    .fillMaxSize()
            )
            {// JUGADORES
                composable<Screen.ListJugadoresScreen> {
                    ListJugadoresScreen(
                        onDrawer = {
                            scope.launch {
                                drawerState.open()
                            }
                        },
                        createJugador = { nav.navigate(Screen.EditJugadorScreen(0)) },
                        editJugador =  { nav.navigate(Screen.EditJugadorScreen(it)) }
                    )
                }

                composable<Screen.EditJugadorScreen> { backStackEntry ->
                    val args = backStackEntry.toRoute<Screen.EditJugadorScreen>()

                    EditJugadorScreen(
                        goBack = { nav.navigateUp() },
                        jugadorId = args.id
                    )
                }

                // JUEGO CERO MATA CERO
                composable<Screen.TicTacToe> {
                    TicTacToeScreen(
                        onDrawer = {
                            scope.launch {
                                drawerState.open()
                            }
                        }
                    )
                }

                // PARTIDAS
                composable<Screen.ListPartidasScreen> {
                    ListPartidaScreen(
                        onNavigateToCreate = { nav.navigate(Screen.EditPartidaScreen(0)) },
                        onDrawer = {
                            scope.launch {
                                drawerState.open()
                            }
                        }
                    )
                }

                composable<Screen.EditPartidaScreen> { backStackEntry ->
                    val args = backStackEntry.toRoute<Screen.EditPartidaScreen>()

                    EditPartidaScreen(
                        partidaId = args.partidaId,
                        onSaveSuccess = { nav.popBackStack() }
                    )
                }

                // LOGROS
                composable<Screen.ListLogrosScreen> {
                    ListLogroScreen(
                        onNavigateToCreate = { nav.navigate(Screen.EditLogroScreen(0)) },
                        onNavigateToEdit = { nav.navigate(Screen.EditLogroScreen(it)) },
                        onDrawer = {
                            scope.launch {
                                drawerState.open()
                            }
                        }
                    )
                }

                composable<Screen.EditLogroScreen> {
                    EditLogroScreen(
                        onNavigateBack = { nav.navigateUp() }
                    )
                }
            }
        }
    }
}