package com.eeszen.noteappcompose.data.repo

import android.util.Log
import com.eeszen.noteappcompose.data.model.Note
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.tasks.await

class NoteRepoFireImpl : NoteRepo {
    private val dbRef = FirebaseDatabase.getInstance().getReference("notes")


    // GET ALL NOTES (Real-time Flow)
    override suspend fun getAllNotesFlow() = callbackFlow {
        val listener = object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                val notes = mutableListOf<Note>()
                Log.d("debugging",notes.toString())

                for (noteSnapShot in snapshot.children){
                    noteSnapShot.getValue(Note::class.java)?.let {
                        notes.add(it.copy(noteSnapShot.key))
                    }
                }
                trySend(notes)
            }

            override fun onCancelled(error: DatabaseError) {
                close(error.toException())
            }
        }
        dbRef.addValueEventListener(listener)
        awaitClose()
    }

    // GET SINGLE NOTE
    override suspend fun getNoteById(id: String): Note? {
        val item = dbRef.child(id).get().await()
        return item.key?.let {
            item.getValue(Note::class.java)?.copy(id = it)
        }
    }

    // ADD NEW NOTE
    override suspend fun addNote(note: Note) {
        dbRef.push().setValue(note).await()
    }

    // DELETE NOTE
    override suspend fun deleteNote(id: String) {
        if (id.isBlank()) return
        dbRef.child(id).removeValue().await()
    }

    // UPDATE NOTE
    override suspend fun updateNote(id: String, note: Note) {
        if (id.isBlank()) return
        dbRef.child(id).updateChildren(note.toMap()).await()
    }
}
