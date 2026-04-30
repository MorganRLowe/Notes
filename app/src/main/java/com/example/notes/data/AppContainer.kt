package com.example.notes.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences

//interface is the contract and anything inheriting must implement
interface AppContainer {
    val notesRepository: NotesRepository
    val userPreferencesRepository: UserPreferencesRepository
}

//creates the notes and userPreferences repositories
class DefaultAppContainer(
    context: Context,
    dataStore: DataStore<Preferences>
) : AppContainer {
    override val notesRepository: NotesRepository =
        NotesRepository(NotesDatabase.getDatabase(context).noteDao())

    override val userPreferencesRepository: UserPreferencesRepository =
        UserPreferencesRepository(dataStore)
}
