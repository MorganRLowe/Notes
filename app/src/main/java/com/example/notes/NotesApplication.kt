package com.example.notes

import android.app.Application
import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.preferencesDataStore
import com.example.notes.data.AppContainer
import com.example.notes.data.DefaultAppContainer

//name that DataStore writes preferences to
private const val USER_PREFERENCE_NAME = "user_preferences"

//create DataStore for app
private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(
    name = USER_PREFERENCE_NAME
)

class NotesApplication : Application() {
    lateinit var container: AppContainer

    override fun onCreate() {
        super.onCreate()
        //build container, passes context and DataStore
        container = DefaultAppContainer(this, dataStore)
    }
}
