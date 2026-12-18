package com.openclassrooms.notes.services

import com.openclassrooms.notes.data.model.Note
import com.openclassrooms.notes.service.NotesApiService

class FakeNotesApiService(
    private val notes: List<Note>
) : NotesApiService {

    override fun addNote(note: Note) {
        TODO("Not yet implemented")
    }

    override fun getAllNotes(): List<Note> {
        return notes
    }
}