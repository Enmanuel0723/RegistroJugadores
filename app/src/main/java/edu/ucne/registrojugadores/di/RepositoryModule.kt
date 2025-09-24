package edu.ucne.registrojugadores.di

import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import edu.ucne.registrojugadores.data.jugadores.repository.JugadorRepositoryImpl
import edu.ucne.registrojugadores.data.logros.repository.LogroRepositoryImpl
import edu.ucne.registrojugadores.data.partidas.repository.PartidaRepositoryImpl
import edu.ucne.registrojugadores.domain.jugadores.repository.JugadorRepository
import edu.ucne.registrojugadores.domain.logros.repository.LogroRepository
import edu.ucne.registrojugadores.domain.partidas.repository.PartidaRepository
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {
    @Binds
    @Singleton
    abstract fun bindJugadorRepository(
        jugadorRepositoryImpl: JugadorRepositoryImpl
    ): JugadorRepository

    @Binds
    @Singleton
    abstract fun bindPartidaRepository(
        partidaRepositoryImpl: PartidaRepositoryImpl
    ): PartidaRepository

    @Binds
    @Singleton
    abstract fun bindLogroRepository(
        logroRepositoryImpl: LogroRepositoryImpl
    ): LogroRepository
}