package com.openclassrooms.notes.services

import com.openclassrooms.notes.data.model.Note
import com.openclassrooms.notes.service.LocalNotesApiService
import org.junit.Assert
import org.junit.Test

class LocalNotesApiServiceTest {

    @Test
    fun getAllNotes_returnsTenNotes() {
        // Given
        val service = LocalNotesApiService()

        // When
        val notes = service.getAllNotes()

        // Then
        Assert.assertEquals(10, notes.size)
    }

    @Test
    fun getAllNotes_returnsNonEmptyTitles() {
        // Given
        val service = LocalNotesApiService()

        // When
        val notes = service.getAllNotes()

        // Then
        Assert.assertTrue(notes.all { it.title.isNotBlank() })
    }

    @Test
    fun getAllNotes_returnsNonEmptyBodies() {
        // Given
        val service = LocalNotesApiService()

        // When
        val notes = service.getAllNotes()

        // Then
        Assert.assertTrue(notes.all { it.body.isNotBlank() })
    }

    @Test
    fun getAllNotes_returnsExpectedFirstNote() {
        // Given
        val service = LocalNotesApiService()

        val expectedNote = Note(
            title = "La vie est belle",
            body = "La vie est belle, pleine de choses à voir et à faire. Profitez de chaque moment et ne laissez jamais personne vous dire que vous ne pouvez pas faire ce que vous voulez."
        )

        // When
        val actualNote = service.getAllNotes().first()

        // Then
        Assert.assertEquals(expectedNote, actualNote)
    }
}