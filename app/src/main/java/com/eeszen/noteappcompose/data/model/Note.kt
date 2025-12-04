package com.eeszen.noteappcompose.data.model

import androidx.compose.ui.graphics.Color
import androidx.core.graphics.toColorInt
import com.google.firebase.database.Exclude

data class Note (
    val id: String? = null,
    val title: String = "",
    val desc: String = "",
    val color: String = NoteColor.RED.name
) {
    // Helper property to get NoteColor enum from string
    @get:Exclude
    val noteColor: NoteColor
        get() = try {
            NoteColor.valueOf(color)
        } catch (e: Exception) {
            NoteColor.RED
        }
    
    fun toMap(): Map<String, String> {
        return mapOf(
            "title" to title,
            "desc" to desc,
            "color" to color
        )
    }
}

enum class NoteColor(val colorInt: Int) {
    RED("#FF0000".toColorInt()),
    GREEN("#25FF00".toColorInt()),
    BLUE("#002DFF".toColorInt()),
    YELLOW("#FFEB3B".toColorInt()),
    PURPLE("#9300FF".toColorInt());

    val color: Color
        get() = Color(colorInt)
}