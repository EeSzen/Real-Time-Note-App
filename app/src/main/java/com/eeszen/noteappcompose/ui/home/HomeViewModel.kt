package com.eeszen.noteappcompose.ui.home

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.eeszen.noteappcompose.data.model.Note
import com.eeszen.noteappcompose.data.repo.NoteRepo
import dagger.hilt.android.lifecycle.HiltViewModel
import jakarta.inject.Inject
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val repo: NoteRepo
):ViewModel(){
    private val _notes = MutableStateFlow(emptyList<Note>())
    val notes = _notes.asStateFlow()

    init {
        getNotes()
    }

    fun getNotes(){
        viewModelScope.launch (Dispatchers.IO){
            repo.getAllNotesFlow().collect {
                Log.d("HomeViewModel", "Notes received: ${it.size}")
                it.forEach{ note ->
                    Log.d("HomeViewModel", "Note: id=${note.id}, title=${note.title}")
                }
                _notes.value = it
            }
        }
    }

    fun delete(id:String){
        viewModelScope.launch (Dispatchers.IO){
            repo.deleteNote(id)
            getNotes()
        }
    }
}