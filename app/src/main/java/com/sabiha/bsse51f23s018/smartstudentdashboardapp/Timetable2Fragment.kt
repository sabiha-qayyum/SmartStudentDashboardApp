package com.sabiha.bsse51f23s018.smartstudentdashboardapp

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.viewpager2.widget.ViewPager2
import com.google.android.material.tabs.TabLayout
import com.google.android.material.tabs.TabLayoutMediator


class Timetable2Fragment : Fragment() {
    private lateinit var tablayout: TabLayout
    private lateinit var viewPager: ViewPager2


    private val days = listOf("Mon", "Tue", "Wed", "Thu", "Fri", "Sat")
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        val view= inflater.inflate(R.layout.fragment_timetable2, container, false)
        tablayout=view.findViewById<TabLayout>(R.id.tablayout)
        viewPager=view.findViewById<ViewPager2>(R.id.viewpager2)
        val adapter= TimetablepagerAdapter(this)
        viewPager.adapter=adapter
        TabLayoutMediator(tablayout,viewPager){
            tab,position->tab.text=days[position]
        }.attach()

return view
    }

}