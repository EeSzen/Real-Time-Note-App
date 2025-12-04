package com.eeszen.noteappcompose.ui.manage

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.eeszen.noteappcompose.data.model.Note
import com.eeszen.noteappcompose.data.repo.NoteRepo
import com.eeszen.noteappcompose.data.utils.SnackbarController
import com.eeszen.noteappcompose.data.utils.SnackbarEvent
import dagger.hilt.android.lifecycle.HiltViewModel
import jakarta.inject.Inject
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

@HiltViewModel
class AddNoteViewModel @Inject constructor(
    private val repo: NoteRepo
):BaseManageViewModel(){

    fun addNote(note: Note){
        try {
            viewModelScope.launch (Dispatchers.IO){
                repo.addNote(note)
                _finish.emit(Unit)
            }
        }catch (e:Exception){
            viewModelScope.launch {
                SnackbarController.sendEvent(
                    SnackbarEvent(e.message.toString())
                )
                Log.d("Debug", e.message.toString())
            }
        }

    }
}