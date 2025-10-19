package com.example.noteapplication.adapter

import android.app.Activity
import android.content.Context
import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.databinding.DataBindingUtil
import androidx.recyclerview.widget.RecyclerView
import com.example.noteapplication.R
import com.example.noteapplication.activities.NewNoteActivity
import com.example.noteapplication.database.NotesDao
import com.example.noteapplication.database.NotesData
import com.example.noteapplication.databinding.RecyclerLayoutBinding

class MyAdapter(private val context: Context, private var notes: MutableList<NotesData>) :
    RecyclerView.Adapter<MyAdapter.MyViewHolder>() {
//    private lateinit var notesDao: NotesDao


    inner class MyViewHolder(val binding: RecyclerLayoutBinding) :
        RecyclerView.ViewHolder(binding.root)


    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MyViewHolder {
        val binding: RecyclerLayoutBinding = RecyclerLayoutBinding.inflate(
            LayoutInflater.from(context), parent, false)
        return MyViewHolder(binding)
    }



    override fun onBindViewHolder(holder: MyViewHolder, position: Int) {
//        holder.binding.recyclerTitleTextView.text = notes[position].title
//        holder.binding.recyclerDescTextView.text = notes[position].description
        val note = notes[position]
        holder.binding.note = note
        holder.binding.executePendingBindings() //مطمئن شدن از اجرای فوری binding ها و جلوگیری از نمایش داده‌ی اشتباه در لیست


        val clickListener = View.OnClickListener {
            val intent = Intent(context, NewNoteActivity::class.java)
            intent.putExtra("showNotes", true)
            intent.putExtra("position", position) // Use adapterPosition
            context.startActivity(intent)
        }

        holder.binding.recyclerConstraint.setOnClickListener(clickListener)
        holder.binding.imageView.setOnClickListener(clickListener)

    }

    override fun getItemCount(): Int {
        return notes.size
    }




}