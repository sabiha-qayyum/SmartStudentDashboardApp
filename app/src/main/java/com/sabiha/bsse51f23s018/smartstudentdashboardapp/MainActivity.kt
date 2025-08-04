package com.sabiha.bsse51f23s018.smartstudentdashboardapp

import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import android.Manifest
import android.content.Intent

import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.ActionBarDrawerToggle
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.drawerlayout.widget.DrawerLayout
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.google.android.material.navigation.NavigationView


class MainActivity : AppCompatActivity() {
    private lateinit var drawerLayout: DrawerLayout
    private lateinit var toggle: ActionBarDrawerToggle

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        drawerLayout = findViewById(R.id.main)
        val toolbar = findViewById<Toolbar>(R.id.toolbar)
        setSupportActionBar(toolbar)

        toggle = ActionBarDrawerToggle(
            this,
            drawerLayout,
            toolbar,
            R.string.OpenDrawer,
            R.string.CloseDrawer
        )
        drawerLayout.addDrawerListener(toggle)
        toggle.syncState()

        val navigationView = findViewById<NavigationView>(R.id.navigation)
        val bottomNav = findViewById<BottomNavigationView>(R.id.bottom_bar)
        bottomNav.setOnItemSelectedListener {
            menuitem ->
            when(menuitem.itemId)
            {
                R.id.tab_home->{
                    supportFragmentManager.beginTransaction().replace(R.id.fragment_container,
                        DashBoardFragment())
                        .commit()
                    true
                }
                R.id.tab_notes -> {
                    supportFragmentManager.beginTransaction()
                        .replace(R.id.fragment_container, NotesFragment())
                        .commit()
                    true
                }

                R.id.tab_timetable -> {
                    supportFragmentManager.beginTransaction()
                        .replace(R.id.fragment_container, Timetable2Fragment())
                        .commit()
                    true
                }
                else->false
            }


        }




        // ✅ FIXED NAVIGATION VIEW LISTENER
        navigationView.setNavigationItemSelectedListener { item ->
            when (item.itemId) {
                R.id.dashboard -> {
                    supportFragmentManager.beginTransaction()
                        .replace(R.id.fragment_container, DashBoardFragment())
                        .commit()
                    true
                }

                R.id.Profile -> {
                    supportFragmentManager.beginTransaction()
                        .replace(R.id.fragment_container, ProfileFragment())
                        .commit()
                    true
                }

                R.id.notes -> {
                    supportFragmentManager.beginTransaction()
                        .replace(R.id.fragment_container, NotesFragment())
                        .commit()
                    true
                }

                R.id.timetable -> {
                    supportFragmentManager.beginTransaction()
                        .replace(R.id.fragment_container, Timetable2Fragment())
                        .commit()
                    true
                }

                else -> false
            }
        }
        requestNotificationPermission()

        val notificationHelper = NotificationHelper(this)
        notificationHelper.createNotificationChannel()
        notificationHelper.showNotification()
        scheduleDailyNotification()



    }
    private fun requestNotificationPermission() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            if (ContextCompat.checkSelfPermission(this, Manifest.permission.POST_NOTIFICATIONS)
                != PackageManager.PERMISSION_GRANTED) {
                ActivityCompat.requestPermissions(
                    this,
                    arrayOf(Manifest.permission.POST_NOTIFICATIONS),
                    101
                )
            }
        }
    }
    private fun scheduleDailyNotification() {
        val alarmManager = getSystemService(ALARM_SERVICE) as android.app.AlarmManager
        val intent = Intent(this, NotificationReceiver::class.java)
        val pendingIntent = android.app.PendingIntent.getBroadcast(
            this, 0, intent,
            android.app.PendingIntent.FLAG_IMMUTABLE or android.app.PendingIntent.FLAG_UPDATE_CURRENT
        )

        val calendar = java.util.Calendar.getInstance().apply {
            set(java.util.Calendar.HOUR_OF_DAY, 9) // 9 AM
            set(java.util.Calendar.MINUTE, 0)
            set(java.util.Calendar.SECOND, 0)
        }

        alarmManager.setRepeating(
            android.app.AlarmManager.RTC_WAKEUP,
            calendar.timeInMillis,
            android.app.AlarmManager.INTERVAL_DAY,
            pendingIntent
        )
    }


}
