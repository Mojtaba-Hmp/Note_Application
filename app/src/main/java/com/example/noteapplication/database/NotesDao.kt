package com.example.noteapplication.database

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query


@Dao
interface NotesDao {


    @Query("SELECT * FROM notes")
    fun getAllNotes(): MutableList<NotesData>

    @Insert
    fun insertNotes(notesData: NotesData)

    @Query("DELETE FROM notes WHERE id = :id")
    fun deleteNotes(id: Int)

    @Query("UPDATE notes Set title = :newTitle , description = :newDesc WHERE id = :id")
    fun editNotes(newTitle: String , newDesc: String , id: Int)


}