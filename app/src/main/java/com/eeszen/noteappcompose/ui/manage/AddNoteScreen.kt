package com.eeszen.noteappcompose.ui.manage

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.focusModifier
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.NavController
import com.eeszen.noteappcompose.data.model.Note
import com.eeszen.noteappcompose.data.utils.setRefresh

@Composable
fun AddNoteScreen(
    navController: NavController
){
    val viewModel: AddNoteViewModel = hiltViewModel()

    LaunchedEffect(Unit) {
        viewModel.finish.collect{
            setRefresh(navController)
            navController.popBackStack()
        }
    }

    Scaffold { paddingValues ->
        Column (
            modifier = Modifier.padding(paddingValues)
        ){
            ManageNote(
                screenTitle = "Add Note",
                buttonTitle = "Add",
                onClick = {title,desc,noteColor ->
                    viewModel.addNote(Note(title = title, desc = desc, color = noteColor.name))
                },
                title = "",
                desc = "",
                navController = navController,
                modifier = Modifier.weight(1f)
            )
        }
    }
}