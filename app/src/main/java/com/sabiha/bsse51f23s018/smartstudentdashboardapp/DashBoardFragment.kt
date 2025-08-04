package com.sabiha.bsse51f23s018.smartstudentdashboardapp

import android.content.Intent
import android.content.SharedPreferences
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView


class DashBoardFragment : Fragment() {
private lateinit var wlcmtext: TextView
private lateinit var cardprofile: CardView
    private lateinit var cardnotes: CardView

    private lateinit var cardtimetable: CardView

    private lateinit var cardannouncement: CardView
    private  lateinit var sharedPreferences: SharedPreferences



    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
      val view = inflater.inflate(R.layout.fragment_dash_board, container, false)
        wlcmtext=view.findViewById<TextView>(R.id.welcomeText)
        cardprofile=view.findViewById<CardView>(R.id.cardProfile)
        cardnotes=view.findViewById<CardView>(R.id.cardNotes)

        cardtimetable=view.findViewById<CardView>(R.id.cardTimetable)
        cardannouncement=view.findViewById<CardView>(R.id.cardAnnouncements)
        cardprofile.setOnClickListener {
val profilefragment= ProfileFragment()
            parentFragmentManager.beginTransaction().replace(R.id.fragment_container,
                ProfileFragment()).addToBackStack(null).commit()
        }
        cardnotes.setOnClickListener {
            val notesfragment= NotesFragment()
            parentFragmentManager.beginTransaction().replace(R.id.fragment_container,
                NotesFragment()).addToBackStack(null).commit()
        }
        cardtimetable.setOnClickListener {
            val timeTableFragment= TimetableFragment()
            parentFragmentManager.beginTransaction().replace(R.id.fragment_container,
                TimetableFragment()).addToBackStack(null).commit()
        }
        cardannouncement.setOnClickListener {
            val announcementFragment= AnnouncementFragment()
            parentFragmentManager.beginTransaction().replace(R.id.fragment_container,
                AnnouncementFragment()).addToBackStack(null).commit()
        }


        sharedPreferences = requireActivity().getSharedPreferences("Mypref", AppCompatActivity.MODE_PRIVATE)
        val name = sharedPreferences.getString("name", "Student")
        wlcmtext.text = "Welcome, $name!"

        val btnStart = view.findViewById<Button>(R.id.btnStartTimer)
        val btnStop = view.findViewById<Button>(R.id.btnStopTimer)

        btnStart.setOnClickListener {
            val intent = Intent(requireContext(), StudyTimerService::class.java)
            requireActivity().startService(intent)
        }

        btnStop.setOnClickListener {
            val intent = Intent(requireContext(), StudyTimerService::class.java)
            requireActivity().stopService(intent)
        }



        return view
    }





}