package com.example.noteapplication.activities


import android.content.Intent
import android.os.Build
import android.os.Bundle
import android.text.InputType
import android.view.View
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.annotation.RequiresApi
import androidx.appcompat.app.AppCompatActivity
import androidx.databinding.DataBindingUtil
import com.example.noteapplication.R
import com.example.noteapplication.database.NotesDao
import com.example.noteapplication.database.NotesData
import com.example.noteapplication.database.NotesDatabase
import com.example.noteapplication.databinding.ActivityNewNoteBinding

class NewNoteActivity : AppCompatActivity() {
    private lateinit var binding: ActivityNewNoteBinding
    private lateinit var notesDao: NotesDao
    private var showNote: Boolean = false


    @RequiresApi(Build.VERSION_CODES.TIRAMISU)
    override fun onCreate(savedInstanceState: Bundle?) {
        binding = DataBindingUtil.setContentView(this, R.layout.activity_new_note)
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        notesDao = NotesDatabase.buildDatabase(this).getNotesDao()

        val intent = intent
        showNote = intent.getBooleanExtra("showNotes", false)
        val position = intent.getIntExtra("position", 0)

        if (showNote) {
            binding.titleTextView.text = "نمایش یادداشت"
            binding.saveButton.visibility = View.GONE
            binding.titleEditText.inputType =InputType.TYPE_NULL
            binding.descEditText.inputType = InputType.TYPE_NULL
            binding.titleEditText.setText(notesList()[position].title)
            binding.descEditText.setText(notesList()[position].description)
            binding.deleteButton.visibility = View.VISIBLE
            binding.editButton.visibility = View.VISIBLE
            binding.deleteButton.setOnClickListener {
                deletenotes(notesList()[position].id)
                Toast.makeText(this, "یادداشت حذف شد", Toast.LENGTH_SHORT).show()

                goToMainActivity()
            }
            binding.editButton.setOnClickListener {
                binding.editButton.visibility = View.GONE
                binding.deleteButton.visibility = View.GONE
                binding.confirmEditButton.visibility = View.VISIBLE
                binding.titleEditText.inputType = InputType.TYPE_CLASS_TEXT
                binding.descEditText.inputType = InputType.TYPE_TEXT_FLAG_MULTI_LINE
                binding.confirmEditButton.setOnClickListener {
                    val newTitle = binding.titleEditText.text.toString()
                    val newDesc = binding.descEditText.text.toString()
                    editnotes(newTitle,newDesc,notesList()[position].id)
                    Toast.makeText(this, "یادداشت ویرایش شد", Toast.LENGTH_SHORT).show()

                    goToMainActivity()
                }
            }
        }

        binding.saveButton.setOnClickListener {
            val title = binding.titleEditText.text.toString()
            val desc = binding.descEditText.text.toString()
            val notesData = NotesData(title = title, description = desc)
            insertToDb(notesData)
            Toast.makeText(this, "یادداشت اضافه شد", Toast.LENGTH_SHORT).show()

            goToMainActivity()

            finish()
        }
    }

    private fun insertToDb(notesData: NotesData) = notesDao.insertNotes(notesData)


    private fun notesList() = notesDao.getAllNotes()

    private fun deletenotes(myId:Int) = notesDao.deleteNotes(myId)

    private fun editnotes(newTitle:String,newDesc:String,id:Int) = notesDao.editNotes(newTitle,newDesc,id)

    private fun goToMainActivity() {
        val intent = Intent(this, MainActivity::class.java)
        startActivity(intent)
    }
}

