package com.eeszen.noteappcompose.ui.manage

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.viewModelScope
import com.eeszen.noteappcompose.data.model.Note
import com.eeszen.noteappcompose.data.model.NoteColor
import com.eeszen.noteappcompose.data.repo.NoteRepo
import com.eeszen.noteappcompose.data.utils.LoadingManager
import com.eeszen.noteappcompose.data.utils.SnackbarController
import com.eeszen.noteappcompose.data.utils.SnackbarEvent
import dagger.hilt.android.lifecycle.HiltViewModel
import jakarta.inject.Inject
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

@HiltViewModel
class UpdateViewModel @Inject constructor(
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

    fun updateNote(title:String,desc:String,color: NoteColor){
        val updatedNote = note.value!!.copy(title = title, desc = desc, color = color.name)
        try{
            validateNote(updatedNote)
            viewModelScope.launch (Dispatchers.IO){
                repo.updateNote(updatedNote.id!!,updatedNote)
                _finish.emit(Unit)
            }
        }catch (e:Exception){
            viewModelScope.launch {
                SnackbarController.sendEvent(
                    SnackbarEvent(e.message.toString())
                )
            }
        }
    }

    fun deleteNote(){
        try{
            viewModelScope.launch (Dispatchers.IO){
                repo.deleteNote(noteId)
                _finish.emit(Unit)
            }
        }catch (e:Exception){
            viewModelScope.launch {
                SnackbarController.sendEvent(
                    SnackbarEvent(e.message.toString())
                )
            }
        }
    }
}