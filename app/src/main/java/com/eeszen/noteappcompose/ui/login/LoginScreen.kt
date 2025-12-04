package com.eeszen.noteappcompose.ui.login

import android.util.Log
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.NavController
import com.eeszen.noteappcompose.data.service.AuthService
import com.eeszen.noteappcompose.ui.nav.Screen
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

@Composable
fun LoginScreen(
    navController: NavController
){
    val scope = CoroutineScope(Dispatchers.IO)
    val context = LocalContext.current
    val authService = AuthService.getInstance()

    fun signIn(){
        scope.launch {
            authService.signIn(context)
        }
    }

    LaunchedEffect(Unit) {
        authService.user.collect{
            Log.d("debug", it.toString())
            if (it != null) {
                navController.navigate(Screen.Home){
                    popUpTo(Screen.Login)
                }
            }
        }
    }

    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ){
        Button(
            onClick = {signIn()}
        ) {
            Text("Sign-in with google")
        }
    }
}