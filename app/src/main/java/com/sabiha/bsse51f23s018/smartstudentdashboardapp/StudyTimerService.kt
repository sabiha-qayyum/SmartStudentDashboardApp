package com.sabiha.bsse51f23s018.smartstudentdashboardapp

import android.app.*
import android.content.Intent
import android.os.*
import androidx.core.app.NotificationCompat

class StudyTimerService : Service() {

    private var startTime = 0L
    private lateinit var handler: Handler
    private lateinit var runnable: Runnable

    override fun onCreate() {
        super.onCreate()
        handler = Handler(Looper.getMainLooper())
    }

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        startTime = SystemClock.elapsedRealtime()
        startForeground(1, buildNotification("Studying: 00:00:00"))

        runnable = object : Runnable {
            override fun run() {
                val elapsedMillis = SystemClock.elapsedRealtime() - startTime
                val formattedTime = formatTime(elapsedMillis)
                val notification = buildNotification("Studying: $formattedTime")
                val notificationManager =
                    getSystemService(NOTIFICATION_SERVICE) as NotificationManager
                notificationManager.notify(1, notification)

                handler.postDelayed(this, 1000)
            }
        }

        handler.post(runnable)
        return START_STICKY
    }

    private fun formatTime(ms: Long): String {
        val seconds = ms / 1000
        val h = seconds / 3600
        val m = (seconds % 3600) / 60
        val s = seconds % 60
        return String.format("%02d:%02d:%02d", h, m, s)
    }

    private fun buildNotification(content: String): Notification {
        val channelId = "study_timer_channel"
        val channelName = "Study Timer"
        val notificationManager = getSystemService(NOTIFICATION_SERVICE) as NotificationManager

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel =
                NotificationChannel(channelId, channelName, NotificationManager.IMPORTANCE_LOW)
            notificationManager.createNotificationChannel(channel)
        }

        return NotificationCompat.Builder(this, channelId)
            .setContentTitle("Smart Study Tracker")
            .setContentText(content)
            .setSmallIcon(R.drawable.ic_launcher_foreground)
            .build()
    }

    override fun onDestroy() {
        handler.removeCallbacks(runnable)
        super.onDestroy()
    }

    override fun onBind(intent: Intent?): IBinder? = null
}
