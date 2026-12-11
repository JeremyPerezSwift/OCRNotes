package com.openclassrooms.notes.di

import com.openclassrooms.notes.service.LocalNotesApiService
import com.openclassrooms.notes.service.NotesApiService
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

/**
 * Provides the application dependencies.
 */
@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    /**
     * Provides the local implementation of NotesApiService.
     */
    @Provides
    @Singleton
    fun provideNotesApiService(): NotesApiService {
        return LocalNotesApiService()
    }
}

