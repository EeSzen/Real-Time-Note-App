package com.eeszen.noteappcompose.ui.nav

import kotlinx.serialization.Serializable

@Serializable
sealed class Screen {
    @Serializable data object Home: Screen()
    @Serializable data object Add: Screen()
    @Serializable data class Update(val noteId:String): Screen()
    @Serializable data object Login: Screen()
    @Serializable data class Details(val noteId: String): Screen()
}