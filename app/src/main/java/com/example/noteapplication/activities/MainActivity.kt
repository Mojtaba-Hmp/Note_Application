package com.example.noteapplication.activities

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.databinding.DataBindingUtil
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.noteapplication.R
import com.example.noteapplication.adapter.MyAdapter
import com.example.noteapplication.database.NotesDao
import com.example.noteapplication.database.NotesDatabase
import com.example.noteapplication.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private lateinit var notesDao: NotesDao
    override fun onCreate(savedInstanceState: Bundle?) {
        binding = DataBindingUtil.setContentView(this, R.layout.activity_main)
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()



        notesDao = NotesDatabase.buildDatabase(this).getNotesDao()


        binding.recyclerView.layoutManager = LinearLayoutManager(this)
        binding.recyclerView.adapter = MyAdapter(this,selectFromDb())

        binding.addButton.setOnClickListener {
            goToNewNoteActivity()
        }

    }



    private fun selectFromDb() = notesDao.getAllNotes()

    private fun goToNewNoteActivity() {
        val intent = Intent(this, NewNoteActivity::class.java)
        startActivity(intent)
    }

}
