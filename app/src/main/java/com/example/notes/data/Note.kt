package com.example.notes.data

import androidx.room.Entity
import androidx.room.PrimaryKey

//create table for notes including column types
@Entity(tableName = "notes")
data class Note(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val title: String,
    val content: String,
    val timestamp: Long = System.currentTimeMillis()
)
