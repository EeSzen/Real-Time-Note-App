package com.eeszen.noteappcompose.ui.manage

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import com.eeszen.noteappcompose.data.utils.setRefresh
import com.eeszen.noteappcompose.ui.nav.Screen

@Composable
fun UpdateNoteScreen (
    navController: NavController
){
    val viewModel : UpdateViewModel = hiltViewModel()

    val note = viewModel.note.collectAsStateWithLifecycle().value

    LaunchedEffect (Unit){
        viewModel.finish.collect{
            setRefresh(navController)
            navController.navigate(Screen.Home)
        }
    }

    Scaffold { paddingValues ->
        Column (
            modifier = Modifier.fillMaxSize().padding(paddingValues),
            horizontalAlignment = Alignment.CenterHorizontally
        ){
            ManageNote(
                screenTitle = "Update Note",
                buttonTitle = "Update",
                onClick = { title, desc, noteColor ->
                    viewModel.updateNote(title = title, desc = desc, color = noteColor)
                },
                title = note!!.title,
                desc = note.desc,
                initialColor = note.noteColor,
                navController = navController,
                modifier = Modifier.weight(1f)
            )
            Button(
                modifier = Modifier.fillMaxWidth().padding(12.dp),
                colors = ButtonDefaults.buttonColors(Color.Red),
                onClick = { viewModel.deleteNote() }
            ) {
                Text("Delete")
            }
        }
    }
}