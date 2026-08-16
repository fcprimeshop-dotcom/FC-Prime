package com.example.reminder

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent

class RosaryReminderReceiver : BroadcastReceiver() {

    override fun onReceive(context: Context, intent: Intent) {
        if (intent.action == Intent.ACTION_BOOT_COMPLETED) {
            // Restore scheduled alarm after reboot if enabled
            if (RosaryReminderManager.isReminderEnabled(context)) {
                val hour = RosaryReminderManager.getReminderHour(context)
                val minute = RosaryReminderManager.getReminderMinute(context)
                RosaryReminderManager.scheduleDailyAlarm(context, hour, minute)
            }
        } else {
            // Fired alarm event
            if (RosaryReminderManager.isReminderEnabled(context)) {
                RosaryReminderManager.showNotification(context, isTest = false)
            }
        }
    }
}
