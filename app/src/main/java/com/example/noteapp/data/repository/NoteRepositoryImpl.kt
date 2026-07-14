package com.example.noteapp.data.repository

import com.example.noteapp.data.local.INoteDao
import com.example.noteapp.data.mapper.toNoteDomain
import com.example.noteapp.data.mapper.toNoteEntity
import com.example.noteapp.domain.model.Note
import com.example.noteapp.domain.repository.INoteRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

import javax.inject.Inject

class NoteRepositoryImpl @Inject constructor(
    private val dao: INoteDao
) : INoteRepository {

    override fun getAllNotes(): Flow<List<Note>> {
        return dao.getAllNotes().map { entities ->
            entities.map { it.toNoteDomain() }
        }
    }

    override fun searchNotes(query: String): Flow<List<Note>> {
        return dao.searchNotes(query).map { entities ->
            entities.map { it.toNoteDomain() }
        }
    }

    override suspend fun getNoteById(id: Int): Note? {
        return dao.getNoteById(id)?.toNoteDomain()
    }

    override fun getNoteByIdFlow(id: Int): Flow<Note?> {
        return dao.getNoteByIdFlow(id).map { it?.toNoteDomain() }
    }

    override suspend fun insertNote(note: Note) {
        dao.upsertNote(note.toNoteEntity())
    }

    override suspend fun deleteNote(note: Note) {
        dao.deleteNote(note.toNoteEntity())
    }
}
