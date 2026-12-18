package com.openclassrooms.notes.ui

import com.openclassrooms.notes.data.model.Note
import com.openclassrooms.notes.repository.NotesRepository
import com.openclassrooms.notes.services.FakeNotesApiService
import com.openclassrooms.notes.ui.notes.NotesViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.setMain
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class NotesViewModelTest {

    private val testDispatcher = StandardTestDispatcher()

    @Before
    fun setUp() {
        Dispatchers.setMain(testDispatcher)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun notes_initialStateIsEmpty() = runTest {
        // Given
        val service = FakeNotesApiService(
            listOf(Note("Titre 1", "Contenu 1"))
        )
        val repository = NotesRepository(service)

        // When
        val viewModel = NotesViewModel(repository)

        // Then
        assertTrue(viewModel.notes.value.isEmpty())

        advanceUntilIdle()
    }

    @Test
    fun notes_returnsExpectedNotes() = runTest {
        // Given
        val expectedNotes = listOf(
            Note("Titre 1", "Contenu 1"),
            Note("Titre 2", "Contenu 2")
        )

        val service = FakeNotesApiService(expectedNotes)
        val repository = NotesRepository(service)

        // When
        val viewModel = NotesViewModel(repository)
        advanceUntilIdle()

        // Then
        assertEquals(expectedNotes, viewModel.notes.value)
    }
}