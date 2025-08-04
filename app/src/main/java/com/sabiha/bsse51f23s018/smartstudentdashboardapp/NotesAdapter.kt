package com.sabiha.bsse51f23s018.smartstudentdashboardapp

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.appcompat.app.AlertDialog
import androidx.recyclerview.widget.RecyclerView

class NotesAdapter (private val notes: MutableList<Note>,private val onEditNote:(Note, Int)-> Unit,
private  val ondel:(Int)-> Unit): RecyclerView.Adapter<NotesAdapter.NoteViewHolder>() {
    class NoteViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val titelText = itemView.findViewById<TextView>(R.id.titletext)
        val contentTitle = itemView.findViewById<TextView>(R.id.titlecontent)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): NoteViewHolder {
       val view= LayoutInflater.from(parent.context).inflate(R.layout.node_item,parent,false)
        return NoteViewHolder(view)
    }

    override fun onBindViewHolder(holder: NoteViewHolder, position: Int) {
        val currentnote=notes[position]
        holder.titelText.text=currentnote.title
        holder.contentTitle.text=currentnote.content
        holder.itemView.setOnLongClickListener {
            val options = arrayOf("Edit", "Delete")
            val builder = AlertDialog.Builder(holder.itemView.context)
            builder.setItems(options) { _, which ->
                when (which) {
                    0 -> onEditNote(currentnote, position)
                    1 -> ondel(position)
                }
            }
            builder.show()
            true
        }

    }

    override fun getItemCount(): Int {
        return notes.size
    }
}
