package com.example.notes.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import com.example.notes.data.Note

//composable for the add/edit dialog popup
@Composable
fun NoteDialog(
    existingNote: Note?,
    //user clicks cancel or outside of box
    onDismiss: () -> Unit,
    //user saves note
    onSave: (title: String, content: String) -> Unit,
   //user deletes
    onDelete: () -> Unit
) {
    //survives screen rotation and shows existing values in edit, empty for adding
    var title by rememberSaveable { mutableStateOf(existingNote?.title ?: "") }
    var content by rememberSaveable { mutableStateOf(existingNote?.content ?: "") }

    val isEditMode = existingNote != null

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(text = if (isEditMode) "Edit Note" else "Add Note") },
        text = {
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                //title field
                OutlinedTextField(
                    value = title,
                    onValueChange = { title = it },
                    label = { Text("Title") },
                    singleLine = true,
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("dialog_title_field")
                )
                //content field
                OutlinedTextField(
                    value = content,
                    onValueChange = { content = it },
                    label = { Text("Content") },
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("dialog_content_field")
                )
            }
        },
        //save button disabled until both fields are filled out/not blank
        confirmButton = {
            TextButton(
                enabled = title.isNotBlank() && content.isNotBlank(),
                onClick = { onSave(title.trim(), content.trim()) },
                modifier = Modifier.testTag("dialog_save_button")
            ) {
                Text("Save")
            }
        },
        dismissButton = {
            Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                if (isEditMode) {
                    TextButton(
                        onClick = onDelete,
                        modifier = Modifier.testTag("dialog_delete_button")
                    ) {
                        Text("Delete")
                    }
                }
                TextButton(
                    onClick = onDismiss,
                    modifier = Modifier.testTag("dialog_cancel_button")
                ) {
                    Text("Cancel")
                }
            }
        }
    )
}
