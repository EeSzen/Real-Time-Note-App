package com.eeszen.noteappcompose.data.utils

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import androidx.navigation.NavController
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.consumeAsFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.withContext

fun setRefresh(navController: NavController){
    navController.previousBackStackEntry
        ?.savedStateHandle
        ?.set("refresh",true)
}

suspend fun refreshListener(navController: NavController,callback:() -> Unit){
    navController.currentBackStackEntry
        ?.savedStateHandle
        ?.getStateFlow("refresh",false)
        ?.collect{ if(it) callback()}
}

data class SnackbarEvent(
    val msg: String
)

object SnackbarController{
    private val _events = Channel<SnackbarEvent>()
    val events = _events.receiveAsFlow()

    suspend fun sendEvent(event: SnackbarEvent){
        _events.send(element = event)
    }
}

object LoadingManager {
    val isLoading = mutableStateOf(false)

    suspend fun show(){
//        withContext(Dispatchers.Main){
            isLoading.value = true
//        }
    }

    suspend fun hide(){
//        withContext(Dispatchers.Main){
            isLoading.value = false
//        }
    }
}

@Composable
fun FullScreenLoader(
    bg:Color = Color(0x88000000)
){
    val isLoading by LoadingManager.isLoading

    if (isLoading){
        Dialog(
            onDismissRequest = {},
            properties = DialogProperties(
                usePlatformDefaultWidth = false,
                dismissOnBackPress = false,
                dismissOnClickOutside = false,
                decorFitsSystemWindows = false
            )
        ) {
            Box(
                modifier = Modifier.fillMaxSize()
                    .background(bg),
                contentAlignment = Alignment.Center
            ){
                CircularProgressIndicator(
                    strokeWidth = 6.dp,
                    color = Color.Blue
                )
            }
        }
    }
}






