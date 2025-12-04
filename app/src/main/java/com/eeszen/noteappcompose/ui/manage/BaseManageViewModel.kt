package com.eeszen.noteappcompose.ui.manage

import androidx.lifecycle.ViewModel
import com.eeszen.noteappcompose.data.model.Note
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.asSharedFlow

abstract class BaseManageViewModel :ViewModel(){
    protected val _finish = MutableSharedFlow<Unit>()
    val finish = _finish.asSharedFlow()

    fun validateNote(note: Note){
        require(note.title.isNotBlank()){
            "Title cannot be empty"
        }
        require(note.desc.isNotBlank()){
            "Description cannot be empty"
        }
    }
}