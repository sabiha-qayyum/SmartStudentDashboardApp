package com.sabiha.bsse51f23s018.smartstudentdashboardapp

import androidx.fragment.app.Fragment
import androidx.viewpager2.adapter.FragmentStateAdapter

class TimetablepagerAdapter(fragment: Fragment): FragmentStateAdapter(fragment) {
    override fun getItemCount(): Int =6
    override fun createFragment(position: Int):Fragment {
      return when(position){
          0->MondayFragment()
          1->TuesdayFragment()
          2->WednesdayFragment()
          3->ThursdayFragment()
          4 ->FridayFragment()
          5 -> SaturdayFragment()
          else -> MondayFragment()
      }
    }

}