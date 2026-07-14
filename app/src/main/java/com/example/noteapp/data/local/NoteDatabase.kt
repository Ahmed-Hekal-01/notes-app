package com.example.noteapp.data.local

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(
    entities = [NoteEntity::class],
    version = 1,
    exportSchema = false
)
abstract class NoteDatabase : RoomDatabase() {
    abstract val noteDao: INoteDao

    companion object {
        const val DATABASE_NAME = "notes_db"
    }
}
