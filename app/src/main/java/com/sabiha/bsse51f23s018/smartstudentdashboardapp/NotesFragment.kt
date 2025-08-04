package com.sabiha.bsse51f23s018.smartstudentdashboardapp

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.EditText
import androidx.appcompat.app.AlertDialog
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.floatingactionbutton.FloatingActionButton


class NotesFragment : Fragment() {
    private lateinit var recyclerview: RecyclerView
    private lateinit var Addbtn: FloatingActionButton
private lateinit var noteadapter:NotesAdapter
private lateinit var notetList: MutableList<Note>

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        val view= inflater.inflate(R.layout.fragment_notes, container, false)
        recyclerview=view.findViewById<RecyclerView>(R.id.notesRecyclerView)
        Addbtn=view.findViewById<FloatingActionButton>(R.id.addNoteBtn)
        recyclerview.layoutManager= LinearLayoutManager(requireContext())
        notetList=mutableListOf()
        noteadapter= NotesAdapter(notetList,::editNote,::delNote)
        recyclerview.adapter= noteadapter
        Addbtn.setOnClickListener { showNotedialogue() }
        return view

    }
    private fun showNotedialogue(note: Note?=null,position: Int?=null){
        val dialogview= LayoutInflater.from(requireContext()).inflate(R.layout.dialogue_add_note,null)
        val titleInput=dialogview.findViewById<EditText>(R.id.edtName)
        val contentInput=dialogview.findViewById<EditText>(R.id.edtContent)
        if(note!=null)
        {
             titleInput.setText(note.title)
            contentInput.setText(note.content)
        }
        AlertDialog.Builder(requireContext())
            .setTitle(if(note==null)"Add note" else "Edit Note")
            .setView(dialogview)
            .setPositiveButton ("Save") { _,_->
                val newNote= Note(titleInput.text.toString(),contentInput.text.toString())
                if(note!=null&&position!=null){
                    notetList[position]=newNote
                }
                else{
                    notetList.add(newNote)
                }
                noteadapter.notifyDataSetChanged()
            }
            .setNegativeButton ("No",null).show()


    }
    private  fun editNote(note: Note,position: Int){
        showNotedialogue(note, position  )
    }
    private fun delNote(position: Int){
        AlertDialog.Builder(requireContext())
            .setTitle("Delet Note")
            .setMessage("Are you sure want to delete")
            .setPositiveButton ("Yes"){_,_->
                notetList.removeAt(position)
                    noteadapter.notifyDataSetChanged()
            }
            .setNegativeButton("No",null)
                .show()


    }



}