package com.example.notes

import android.content.Context
import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.example.notes.data.Note
import com.example.notes.data.NoteDao
import com.example.notes.data.NotesDatabase
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import java.io.IOException

@RunWith(AndroidJUnit4::class)
class NoteDaoTest {

    private lateinit var noteDao: NoteDao
    private lateinit var notesDatabase: NotesDatabase

    private val note1 = Note(id = 1, title = "Grocery list", content = "milk, eggs, bread", timestamp = 1L)
    private val note2 = Note(id = 2, title = "Movie night", content = "popcorn and Dune", timestamp = 2L)

    @Before
    fun createDb() {
        val context: Context = ApplicationProvider.getApplicationContext()
        notesDatabase = Room.inMemoryDatabaseBuilder(context, NotesDatabase::class.java)
            .allowMainThreadQueries()
            .build()
        noteDao = notesDatabase.noteDao()
    }

    @After
    @Throws(IOException::class)
    fun closeDb() {
        notesDatabase.close()
    }

    private suspend fun addOneNoteToDb() {
        noteDao.insert(note1)
    }

    private suspend fun addTwoNotesToDb() {
        noteDao.insert(note1)
        noteDao.insert(note2)
    }

    @Test
    @Throws(Exception::class)
    fun testInsertNote() = runBlocking {
        addOneNoteToDb()
        val allNotes = noteDao.getAllNotes().first()
        assertEquals(allNotes[0], note1)
    }

    @Test
    @Throws(Exception::class)
    fun testRetrieveNotes() = runBlocking {
        addTwoNotesToDb()
        val allNotes = noteDao.getAllNotes().first()
        assertEquals(allNotes[0], note2)
        assertEquals(allNotes[1], note1)
    }

    @Test
    @Throws(Exception::class)
    fun testUpdateNote() = runBlocking {
        addTwoNotesToDb()
        noteDao.update(Note(id = 1, title = "Updated 1", content = "Updated content 1", timestamp = 1L))
        noteDao.update(Note(id = 2, title = "Updated 2", content = "Updated content 2", timestamp = 2L))

        val allNotes = noteDao.getAllNotes().first()
        assertEquals(allNotes[0], Note(id = 2, title = "Updated 2", content = "Updated content 2", timestamp = 2L))
        assertEquals(allNotes[1], Note(id = 1, title = "Updated 1", content = "Updated content 1", timestamp = 1L))
    }

    @Test
    @Throws(Exception::class)
    fun testDeleteNote() = runBlocking {
        addTwoNotesToDb()
        noteDao.delete(note1)
        noteDao.delete(note2)
        val allNotes = noteDao.getAllNotes().first()
        assertTrue(allNotes.isEmpty())
    }
}
