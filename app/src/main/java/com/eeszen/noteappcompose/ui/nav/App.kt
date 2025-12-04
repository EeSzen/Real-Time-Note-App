package com.eeszen.noteappcompose.ui.nav

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.eeszen.noteappcompose.ui.home.HomeScreen
import com.eeszen.noteappcompose.ui.login.LoginScreen
import com.eeszen.noteappcompose.ui.manage.AddNoteScreen
import com.eeszen.noteappcompose.ui.manage.DetailsScreen
import com.eeszen.noteappcompose.ui.manage.UpdateNoteScreen

@Composable
fun App(){
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Screen.Login
    ) {
        composable<Screen.Login> {
            LoginScreen(navController)
        }

        composable<Screen.Home> {
            HomeScreen(navController)
        }

        composable<Screen.Add> {
            AddNoteScreen(navController)
        }

        composable<Screen.Details> {
            DetailsScreen(navController)
        }

        composable<Screen.Update> {
            UpdateNoteScreen(navController)
        }
    }
}