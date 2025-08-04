package com.sabiha.bsse51f23s018.smartstudentdashboardapp

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.core.view.forEach
import com.google.android.material.tabs.TabLayout


class MondayFragment : Fragment() {
    private lateinit var timetablelayout: TabLayout
    private lateinit var subjecttext: TextView
    private  var selectedTimeIndex=0

    private val subjectlist=listOf("Math", "Physics", "Chemistry", "English", "Biology", "Free Period")
    private val timeslot=listOf("8:30AM", "9:30AM", "10:30AM", "11:30AM", "12:30PM", "1:30PM")

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        val view= inflater.inflate(R.layout.fragment_monday, container, false)
        timetablelayout=view.findViewById<TabLayout>(R.id.timeTabLayout)
        subjecttext=view.findViewById<TextView>(R.id.subjectTextView)
        timeslot.forEach { time->
            timetablelayout.addTab(timetablelayout.newTab().setText(time))
        }
        timetablelayout.addOnTabSelectedListener(object : TabLayout.OnTabSelectedListener
        {
            override fun onTabSelected(tab: TabLayout.Tab?){
                selectedTimeIndex=tab?.position ?:0
                updatesubject()
            }
            override fun onTabUnselected(tab: TabLayout.Tab?){}
            override fun onTabReselected(tab: TabLayout.Tab?){}
        })
        updatesubject()

        return  view
    }
    private fun updatesubject(){
        val subject=subjectlist.getOrNull(selectedTimeIndex)?:"No class"
        subjecttext.text="subject: $subject"
    }



}