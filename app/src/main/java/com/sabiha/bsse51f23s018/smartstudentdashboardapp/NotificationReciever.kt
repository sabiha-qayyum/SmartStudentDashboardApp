package com.sabiha.bsse51f23s018.smartstudentdashboardapp

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.media.RingtoneManager

class NotificationReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context?, intent: Intent?) {
        val notificationHelper = NotificationHelper(context!!)
     notificationHelper.showNotification()

//        val alarmUri = RingtoneManager.getDefaultUri(RingtoneManager.TYPE_ALARM)
//        val ringtone = RingtoneManager.getRingtone(context, alarmUri)
//        ringtone.play()

    }
}
