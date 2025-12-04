package com.eeszen.noteappcompose.ui.manage

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import com.eeszen.noteappcompose.ui.nav.Screen

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetailsScreen (
    navController: NavController
){
    val viewModel : DetailsViewModel = hiltViewModel()
    val note = viewModel.note.collectAsStateWithLifecycle().value

    Scaffold(
        topBar = {
            TopAppBar(
                modifier = Modifier.fillMaxWidth(),
                title = {
                    Text(
                        text = "Details",
                        textAlign = TextAlign.Center,
                        fontWeight = FontWeight.Bold,
                        fontSize = 30.sp
                    )
                }
            )
        }
    ){paddingValues ->
        if (note != null) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(paddingValues)
                    .background(note.noteColor.color),
                contentAlignment = Alignment.Center
            ) {
                Column (
                    modifier = Modifier.fillMaxSize().padding(8.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ){
                    Text(note.title, fontSize = 24.sp, fontWeight = FontWeight.Bold)

                    Spacer(Modifier.height(8.dp))

                    Text(note.desc)

                    Spacer(Modifier.weight(1F))

                    Row (
                        verticalAlignment = Alignment.Bottom
                    ){
                        Button(
                            onClick = {
                                navController.popBackStack()
                            },
                            modifier = Modifier.padding(6.dp).weight(1f)
                        ){
                            Text("Back")
                        }

                        Button(
                            onClick = {
                                navController.navigate(Screen.Update(note.id!!))
                            },
                            modifier = Modifier.padding(6.dp).weight(1f)
                        ) {
                            Text("Edit")
                        }
                    }

                }
            }
        }
    }
}