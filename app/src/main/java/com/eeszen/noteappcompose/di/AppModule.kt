package com.eeszen.noteappcompose.di

import com.eeszen.noteappcompose.data.repo.NoteRepo
import com.eeszen.noteappcompose.data.repo.NoteRepoFireImpl
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import jakarta.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
class AppModule {

    @Provides
    @Singleton
    fun greetings(): String{
        return "Greetings from DI"
    }

    @Provides
    @Singleton
    fun provideRepo(): NoteRepo {
        return NoteRepo.getInstance()
    }
}