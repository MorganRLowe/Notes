package com.example.notes.data

import kotlinx.coroutines.flow.Flow

class NotesRepository(private val noteDao: NoteDao) {

    //gets live flow from the DAO for notes whenever there is a change
    fun getAllNotesStream(): Flow<List<Note>> = noteDao.getAllNotes()

    suspend fun insertNote(note: Note) = noteDao.insert(note)
    suspend fun updateNote(note: Note) = noteDao.update(note)
    suspend fun deleteNote(note: Note) = noteDao.delete(note)

    suspend fun getNoteById(id: Int): Note? = noteDao.getNoteById(id)
}
