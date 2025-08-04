package com.sabiha.bsse51f23s018.smartstudentdashboardapp

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.Fragment
import com.google.android.material.tabs.TabLayout

class TimetableFragment : Fragment() {

    private lateinit var timeTabLayout: TabLayout
    private lateinit var dayTabLayout: TabLayout
    private lateinit var subjectTextView: TextView

    // Sample data: [day][time] -> subject
    private val subjectMap = mapOf(
        "Monday" to listOf("Math", "Physics", "English","Biology","Urdu"),
        "Tuesday" to listOf("Biology", "Islamiyat", "Chemistry","Physics","Free"),
        "Wednesday" to listOf("Physics", "Math", "CS" ,"Break","Biology"),
        "Thursday" to listOf("CS", "English", "Islamiyat"),
        "Friday" to listOf("Chemistry", "Biology", "Physics"),
        "Saturday" to listOf("CS", "Project", "Free")
    )

    private val timeSlots = listOf("07:00 - 08:30", "08:30 - 09:45", "10:00 - 11:15","11:15-12:00","12:00-12:45")

    private var selectedDay = "Monday"
    private var selectedTimeIndex = 0

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_timetable, container, false)

        timeTabLayout = view.findViewById(R.id.timeTabLayout)
        dayTabLayout = view.findViewById(R.id.dayTabLayout)
        subjectTextView = view.findViewById(R.id.subjectTextView)

        setupTabs()
        updateSubject()

        return view
    }

    private fun setupTabs() {
        // Time Tabs
        timeSlots.forEachIndexed { index, time ->
            timeTabLayout.addTab(timeTabLayout.newTab().setText(time), index)
        }

        // Day Tabs
        subjectMap.keys.forEach { day ->
            dayTabLayout.addTab(dayTabLayout.newTab().setText(day))
        }

        // Tab Listeners
        timeTabLayout.addOnTabSelectedListener(object : TabLayout.OnTabSelectedListener {
            override fun onTabSelected(tab: TabLayout.Tab?) {
                selectedTimeIndex = tab?.position ?: 0
                updateSubject()
            }

            override fun onTabUnselected(tab: TabLayout.Tab?) {}
            override fun onTabReselected(tab: TabLayout.Tab?) {}
        })

        dayTabLayout.addOnTabSelectedListener(object : TabLayout.OnTabSelectedListener {
            override fun onTabSelected(tab: TabLayout.Tab?) {
                selectedDay = tab?.text.toString()
                updateSubject()
            }

            override fun onTabUnselected(tab: TabLayout.Tab?) {}
            override fun onTabReselected(tab: TabLayout.Tab?) {}
        })

        // Set default selected tab
        timeTabLayout.selectTab(timeTabLayout.getTabAt(0))
        dayTabLayout.selectTab(dayTabLayout.getTabAt(0))
    }

    private fun updateSubject() {
        val subjects = subjectMap[selectedDay]
        val subject = subjects?.getOrNull(selectedTimeIndex) ?: "No Class"
        subjectTextView.text = "Subject: $subject"
    }
}
