package com.eeszen.noteappcompose.ui.manage

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.viewModelScope
import com.eeszen.noteappcompose.data.model.Note
import com.eeszen.noteappcompose.data.model.NoteColor
import com.eeszen.noteappcompose.data.repo.NoteRepo
import com.eeszen.noteappcompose.data.utils.LoadingManager
import dagger.hilt.android.lifecycle.HiltViewModel
import jakarta.inject.Inject
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

@HiltViewModel
class DetailsViewModel @Inject constructor(
    private val repo: NoteRepo,
    private val savedStateHandle: SavedStateHandle
):BaseManageViewModel(){

    private val _note = MutableStateFlow<Note?>(
        Note(title = "",desc = "", color = NoteColor.RED.name)
    )
    val note = _note.asStateFlow()

    private val noteId = savedStateHandle.get<String>("noteId")!!

    init {
        getNoteById(noteId)
    }

    fun getNoteById(id:String){
        viewModelScope.launch (Dispatchers.IO){
            LoadingManager.show()
            repo.getNoteById(noteId)?.let {
                _note.emit(it)
            }
            LoadingManager.hide()
        }
    }
}