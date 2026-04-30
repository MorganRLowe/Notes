package com.example.notes.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.notes.data.Note
import com.example.notes.ui.theme.NotesTheme

//get viewmodel and get dark mode value
@Composable
fun NotesApp(
    viewModel: NotesViewModel = viewModel(factory = NotesViewModel.Factory)
) {
    val darkMode by viewModel.darkMode.collectAsState()
    NotesTheme(darkTheme = darkMode) {
        NotesScreen(viewModel = viewModel)
    }
}

@Composable
fun NotesScreen(
    viewModel: NotesViewModel = viewModel(factory = NotesViewModel.Factory)
) {
    val uiState by viewModel.uiState.collectAsState()
    val darkMode by viewModel.darkMode.collectAsState()

    NotesScreenContent(
        notes = uiState.notes,
        darkMode = darkMode,
        onDarkModeChange = viewModel::setDarkMode,
        onAddNote = viewModel::addNote,
        onUpdateNote = viewModel::updateNote,
        onDeleteNote = viewModel::deleteNote
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NotesScreenContent(
    notes: List<Note>,
    darkMode: Boolean,
    onDarkModeChange: (Boolean) -> Unit,
    onAddNote: (title: String, content: String) -> Unit,
    onUpdateNote: (Note) -> Unit,
    onDeleteNote: (Note) -> Unit
) {
    //survives screen rotation
    var showDialog by rememberSaveable { mutableStateOf(false) }
    var editingNoteId by rememberSaveable { mutableStateOf<Int?>(null) }
    //look up note being edited and update when changed
    val editingNote = notes.firstOrNull { it.id == editingNoteId }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("📝 My Notes") },
                actions = {
                    //toggle emoji for when you change from light to dark mode
                    Text("☀", modifier = Modifier.padding(end = 4.dp))
                    Switch(
                        checked = darkMode,
                        onCheckedChange = onDarkModeChange,
                        modifier = Modifier.testTag("dark_mode_switch")
                    )
                    Text("🌙", modifier = Modifier.padding(start = 4.dp))
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                )
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = {
                    editingNoteId = null
                    showDialog = true
                },
                modifier = Modifier.testTag("add_note_fab")
            ) {
                Icon(Icons.Default.Add, contentDescription = "Add note")
            }
        },
        containerColor = MaterialTheme.colorScheme.background
    ) { innerPadding ->
        //tapping a note will open dialog to edit
        NotesList(
            notes = notes,
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            onNoteClick = { note ->
                editingNoteId = note.id
                showDialog = true
            }
        )
    }

    if (showDialog) {
        NoteDialog(
            existingNote = editingNote,
            onDismiss = { showDialog = false },
            onSave = { title, content ->
                val current = editingNote
                if (current == null) {
                    onAddNote(title, content)
                } else {
                    onUpdateNote(
                        current.copy(
                            title = title,
                            content = content,
                            timestamp = System.currentTimeMillis()
                        )
                    )
                }
                showDialog = false
            },
            onDelete = {
                editingNote?.let { onDeleteNote(it) }
                showDialog = false
            }
        )
    }
}

@Composable
fun NotesList(
    notes: List<Note>,
    modifier: Modifier = Modifier,
    onNoteClick: (Note) -> Unit
) {
    LazyColumn(
        modifier = modifier
            .padding(horizontal = 16.dp)
            .testTag("notes_list"),
        verticalArrangement = Arrangement.spacedBy(12.dp),
        contentPadding = PaddingValues(vertical = 12.dp)
    ) {
        items(items = notes, key = { note -> note.id }) { note ->
            NoteItem(note = note, onClick = { onNoteClick(note) })
        }
    }
}

@Composable
fun NoteItem(note: Note, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .testTag("note_item_${note.id}")
            .clickable { onClick() },
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant,
            contentColor = MaterialTheme.colorScheme.onSurfaceVariant
        )
    ) {
        Column(
            modifier = Modifier.fillMaxWidth().padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Text(text = note.title, style = MaterialTheme.typography.titleMedium)
            Text(text = note.content, style = MaterialTheme.typography.bodyMedium)
        }
    }
}
