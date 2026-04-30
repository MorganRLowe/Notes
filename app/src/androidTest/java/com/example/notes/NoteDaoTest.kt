package com.example.notes

import android.content.Context
import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.example.notes.data.Note
import com.example.notes.data.NoteDao
import com.example.notes.data.NotesDatabase
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import java.io.IOException

@RunWith(AndroidJUnit4::class)
class NoteDaoTest {

    private lateinit var db: NotesDatabase
    private lateinit var noteDao: NoteDao

    private val note1 = Note(id = 1, title = "Note 1", content = "Content 1", timestamp = 1L)
    private val note2 = Note(id = 2, title = "Note 2", content = "Content 2", timestamp = 2L)

    @Before
    fun createDb() {
        val context: Context = ApplicationProvider.getApplicationContext()
        db = Room.inMemoryDatabaseBuilder(context, NotesDatabase::class.java)
            .allowMainThreadQueries()
            .build()
        noteDao = db.noteDao()
    }

    @After
    @Throws(IOException::class)
    fun closeDb() {
        db.close()
    }

    @Test
    fun testInsertNote() = runTest {
        noteDao.insert(note1)
        val retrieved = noteDao.getNoteById(1)
        assertEquals(note1.title, retrieved?.title)
        assertEquals(note1.content, retrieved?.content)
    }

    @Test
    fun testRetrieveNotes() = runTest {
        noteDao.insert(note1)
        noteDao.insert(note2)
        val allNotes = noteDao.getAllNotes().first()
        assertEquals(2, allNotes.size)
        assertEquals(note2.title, allNotes[0].title)
        assertEquals(note1.title, allNotes[1].title)
    }

    @Test
    fun testUpdateNote() = runTest {
        noteDao.insert(note1)
        val edited = note1.copy(title = "Updated", content = "Updated content")
        noteDao.update(edited)
        val retrieved = noteDao.getNoteById(1)
        assertEquals("Updated", retrieved?.title)
        assertEquals("Updated content", retrieved?.content)
    }

    @Test
    fun testDeleteNote() = runTest {
        noteDao.insert(note1)
        noteDao.delete(note1)
        val retrieved = noteDao.getNoteById(1)
        assertNull(retrieved)
    }
}
