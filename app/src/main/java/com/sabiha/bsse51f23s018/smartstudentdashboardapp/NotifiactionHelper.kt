//package com.sabiha.bsse51f23s018.smartstudentdashboardapp
//
//import android.R.attr.description
//import android.app.NotificationChannel
//import android.app.NotificationManager
//import android.content.Context
//import android.media.RingtoneManager
//import android.net.Uri
//import android.os.Build
//import androidx.core.app.NotificationCompat
//import androidx.core.app.NotificationManagerCompat
//
//class NotificationHelper(private val context: Context) {
//    fun createNotificationChannel() {
//        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
//            val name = "StudyReminderChannel"
//            val descriptionText = "Channel for daily study reminder"
//            val importance = NotificationManager.IMPORTANCE_DEFAULT
//            val channel = NotificationChannel("STUDY_REMINDER", name, importance).apply {
//                description = descriptionText
//            }
//            val notificationManager: NotificationManager =
//                context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
//            notificationManager.createNotificationChannel(channel)
//        }
//    }
//
//    fun showNotification() {
//        val builder = NotificationCompat.Builder(context, "STUDY_REMINDER")
//            .setSmallIcon(R.drawable.ic_notification)
//            .setContentTitle("Study Reminder")
//            .setContentText("Don't forget to study today!")
//            .setPriority(NotificationCompat.PRIORITY_DEFAULT)
//
//        val notificationManager = NotificationManagerCompat.from(context)
//        notificationManager.notify(1, builder.build())
//
//
//
//    }
//}
package com.sabiha.bsse51f23s018.smartstudentdashboardapp

import android.Manifest
import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import android.content.pm.PackageManager
import android.os.Build
import androidx.core.app.ActivityCompat
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat

class NotificationHelper(private val context: Context) {

    fun createNotificationChannel() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val name = "StudyReminderChannel"
            val descriptionText = "Channel for daily study reminder"
            val importance = NotificationManager.IMPORTANCE_HIGH
            val channel = NotificationChannel("STUDY_REMINDER", name, importance).apply {
                description = descriptionText
            }

            val notificationManager: NotificationManager =
                context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
            notificationManager.createNotificationChannel(channel)
        }
    }

    fun showNotification() {
        // Runtime permission check for Android 13+
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            if (ActivityCompat.checkSelfPermission(
                    context,
                    Manifest.permission.POST_NOTIFICATIONS
                ) != PackageManager.PERMISSION_GRANTED
            ) {
                // If permission is not granted, return (don’t show notification)
                return
            }
        }

        val builder = NotificationCompat.Builder(context, "STUDY_REMINDER")
            .setSmallIcon(R.drawable.ic_notification)
            .setContentTitle("Study Reminder")
            .setContentText("Don't forget to study today!")
            .setPriority(NotificationCompat.PRIORITY_DEFAULT)

        val notificationManager = NotificationManagerCompat.from(context)
        notificationManager.notify(1, builder.build())
    }
}

