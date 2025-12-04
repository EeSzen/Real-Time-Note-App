package com.eeszen.noteappcompose.ui.manage

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.eeszen.noteappcompose.data.model.NoteColor


@Composable
fun ManageNote(
    screenTitle: String,
    buttonTitle: String,
    onClick: (String, String, NoteColor) -> Unit,
    title: String = "",
    desc: String = "",
    initialColor: NoteColor = NoteColor.RED,
    navController: NavController,
    modifier: Modifier = Modifier
){
    var _title by remember { mutableStateOf(title) }
    var _desc by remember { mutableStateOf(desc) }
    var _selectedColor by remember { mutableStateOf(initialColor) }

    LaunchedEffect(title,desc,initialColor) {
        _title = title
        _desc = desc
        _selectedColor = initialColor
    }

    Column(
        modifier = modifier.padding(16.dp).fillMaxWidth() ,
        verticalArrangement = Arrangement.SpaceBetween,
        horizontalAlignment = Alignment.CenterHorizontally
    ){
        Column(
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                screenTitle ,
                Modifier.fillMaxWidth(),
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center
            )
            Spacer(Modifier.height(20.dp))
            OutlinedTextField(
                value = _title,
                onValueChange = {_title = it},
                label = { Text("Enter your title") },
                shape = RoundedCornerShape(16.dp),
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(Modifier.height(20.dp))
            OutlinedTextField(
                value = _desc,
                onValueChange = {_desc = it},
                label = { Text("Enter your description") },
                shape = RoundedCornerShape(16.dp),
                modifier = Modifier.fillMaxWidth(),
                minLines = 6,
                maxLines = 8
            )
//          Spacer(Modifier.height(20.dp))

//          Spacer(Modifier.weight(1F))
        }

        Column(
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Color buttons (to change the background of the note)
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp)
            ){
                NoteColor.entries.forEach { color ->
                    Button(
                        onClick = { _selectedColor = color },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = color.color,
                            contentColor = Color.White
                        ),
                        modifier = Modifier
                            .weight(1f)
                            .padding(horizontal = 4.dp)
                            .border(
                                width = if (_selectedColor == color) 3.dp else 0.dp,
                                color = if (_selectedColor == color) Color.Black else Color.Transparent,
                                shape = RoundedCornerShape(8.dp)
                            ),
                        shape = RoundedCornerShape(8.dp)
                    ){
                        Spacer(Modifier.height(40.dp))
                    }
                }
            }

            Row (
                verticalAlignment = Alignment.Bottom,
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ){
                Button(
                    onClick = {
                        navController.popBackStack()
                    },
                    modifier = Modifier
                        .weight(1f)
                        .padding(horizontal = 6.dp)

                ) {
                    Text("Back")
                }
                Button(
                    onClick = {
//                        viewModel.addNote(Note(title = title, desc = desc))
                        onClick(_title,_desc,_selectedColor)
                    },
                    modifier = Modifier
                        .weight(1f)
                        .padding(horizontal = 6.dp)

                ) {
                    Text(buttonTitle)
                }
            }
        }
    }
}