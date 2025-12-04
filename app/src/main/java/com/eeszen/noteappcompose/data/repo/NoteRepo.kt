package com.eeszen.noteappcompose.data.repo

import com.eeszen.noteappcompose.data.model.Note
import kotlinx.coroutines.flow.Flow

interface NoteRepo {
    suspend fun getAllNotesFlow(): Flow<List<Note>>
    suspend fun getNoteById(id:String):Note?
    suspend fun addNote(note: Note)
    suspend fun deleteNote(id:String)
    suspend fun updateNote(id:String,note: Note)

    companion object {
        private var instance: NoteRepo? = null

        fun getInstance(): NoteRepo{
            if(instance == null){
                instance = NoteRepoFireImpl()
            }
            return instance!!
        }
    }
}