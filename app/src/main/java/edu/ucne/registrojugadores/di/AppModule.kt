package edu.ucne.registrojugadores.di

import android.content.Context
import androidx.room.Room
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import edu.ucne.registrojugadores.data.database.RegistroJugadoresDb
import edu.ucne.registrojugadores.data.logros.local.LogroDao
import javax.inject.Singleton

@InstallIn(SingletonComponent::class)
@Module
object AppModule {
    @Provides
    @Singleton
    fun provideRegistroJugadoresDb(@ApplicationContext appContext: Context) =
        Room.databaseBuilder(
            appContext,
            RegistroJugadoresDb::class.java,
            "RegistroJugadores.db"
        ).fallbackToDestructiveMigration()
            .build()

    @Provides
    @Singleton
    fun provideJugadorDao(registroJugadoresDb: RegistroJugadoresDb) =
        registroJugadoresDb.jugadorDao()

    @Provides
    @Singleton
    fun providePartidaDao(registroJugadoresDb: RegistroJugadoresDb) =
        registroJugadoresDb.partidaDao()

    @Provides
    @Singleton
    fun provideLogroDao(registroJugadoresDb: RegistroJugadoresDb) =
        registroJugadoresDb.logroDao()
}