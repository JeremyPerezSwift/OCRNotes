package com.openclassrooms.notes.repository

import com.openclassrooms.notes.data.model.Note
import com.openclassrooms.notes.services.FakeNotesApiService
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import org.junit.Assert
import org.junit.Test

class NotesRepositoryTest {

    @Test
    fun notes_returnsExpectedNotes() = runBlocking {
        // Given
        val expectedNotes = listOf(
            Note("Titre 1", "Contenu 1"),
            Note("Titre 2", "Contenu 2")
        )

        val service = FakeNotesApiService(expectedNotes)
        val repository = NotesRepository(service)

        // When
        val actualNotes = repository.notes.first()

        // Then
        Assert.assertEquals(expectedNotes, actualNotes)
    }

    @Test
    fun notes_returnsEmptyList_whenServiceReturnsNoNotes() = runBlocking {
        // Given
        val expectedNotes = emptyList<Note>()

        val service = FakeNotesApiService(expectedNotes)
        val repository = NotesRepository(service)

        // When
        val actualNotes = repository.notes.first()

        // Then
        Assert.assertEquals(expectedNotes, actualNotes)
    }
}