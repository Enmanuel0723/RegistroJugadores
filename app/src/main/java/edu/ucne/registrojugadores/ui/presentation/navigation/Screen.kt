package edu.ucne.registrojugadores.ui.presentation.navigation

import kotlinx.serialization.Serializable

@Serializable
sealed class Screen
{
    @Serializable
    data object ListJugadoresScreen : Screen()

    @Serializable
    data class EditJugadorScreen(val id: Int) : Screen()

    @Serializable
    data object TicTacToe : Screen()

    @Serializable
    data object ListPartidasScreen : Screen()

    @Serializable
    data class EditPartidaScreen(val partidaId: Int) : Screen()

    @Serializable
    data object ListLogrosScreen : Screen()

    @Serializable
    data class EditLogroScreen(val id: Int) : Screen()
}