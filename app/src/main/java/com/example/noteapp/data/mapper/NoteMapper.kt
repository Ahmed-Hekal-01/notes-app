package com.example.noteapp.data.mapper

import com.example.noteapp.data.local.NoteEntity
import com.example.noteapp.domain.model.Note
import com.example.noteapp.util.formatToNoteDate

fun NoteEntity.toNoteDomain(): Note {
    return Note(
        id = id,
        title = title,
        description = description,
        timestamp = timestamp,
        dateString = timestamp.formatToNoteDate()
    )
}

fun Note.toNoteEntity(): NoteEntity {
    return NoteEntity(
        id = id,
        title = title,
        description = description,
        timestamp = timestamp
    )
}
