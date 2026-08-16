package com.example.reminder

import android.app.AlarmManager
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.content.SharedPreferences
import android.os.Build
import androidx.core.app.NotificationCompat
import com.example.MainActivity
import com.example.R
import java.util.Calendar

object RosaryReminderManager {

    private const val PREFS_NAME = "rosary_reminder_prefs"
    private const val KEY_REMINDER_ENABLED = "key_reminder_enabled"
    private const val KEY_REMINDER_HOUR = "key_reminder_hour"
    private const val KEY_REMINDER_MINUTE = "key_reminder_minute"
    private const val KEY_REMINDER_LABEL = "key_reminder_label"

    const val CHANNEL_ID = "rosary_daily_reminder_channel"
    const val NOTIFICATION_ID = 1001
    private const val ALARM_REQUEST_CODE = 2001

    fun getPreferences(context: Context): SharedPreferences {
        return context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
    }

    fun isReminderEnabled(context: Context): Boolean {
        return getPreferences(context).getBoolean(KEY_REMINDER_ENABLED, false)
    }

    fun getReminderHour(context: Context): Int {
        return getPreferences(context).getInt(KEY_REMINDER_HOUR, 18) // Default 18:00 (Hora da Ave Maria)
    }

    fun getReminderMinute(context: Context): Int {
        return getPreferences(context).getInt(KEY_REMINDER_MINUTE, 0)
    }

    fun getReminderLabel(context: Context): String {
        return getPreferences(context).getString(KEY_REMINDER_LABEL, "Hora da Ave Maria") ?: "Hora da Ave Maria"
    }

    fun saveReminderSettings(
        context: Context,
        enabled: Boolean,
        hour: Int,
        minute: Int,
        label: String = ""
    ) {
        val prefs = getPreferences(context)
        prefs.edit()
            .putBoolean(KEY_REMINDER_ENABLED, enabled)
            .putInt(KEY_REMINDER_HOUR, hour)
            .putInt(KEY_REMINDER_MINUTE, minute)
            .putString(KEY_REMINDER_LABEL, label)
            .apply()

        if (enabled) {
            scheduleDailyAlarm(context, hour, minute)
        } else {
            cancelDailyAlarm(context)
        }
    }

    fun createNotificationChannel(context: Context) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val name = "Lembrete do Santo Terço"
            val descriptionText = "Notificações diárias para lembrar de rezar o Santo Terço"
            val importance = NotificationManager.IMPORTANCE_DEFAULT
            val channel = NotificationChannel(CHANNEL_ID, name, importance).apply {
                description = descriptionText
                enableVibration(true)
            }
            val notificationManager = context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
            notificationManager.createNotificationChannel(channel)
        }
    }

    private fun getMysteryOfDayInfo(): Pair<String, String> {
        val calendar = Calendar.getInstance()
        return when (calendar.get(Calendar.DAY_OF_WEEK)) {
            Calendar.MONDAY, Calendar.SATURDAY -> Pair("Mistérios Gozosos", "Meditação sobre a Encarnação e a Infância de Jesus")
            Calendar.TUESDAY, Calendar.FRIDAY -> Pair("Mistérios Dolorosos", "Meditação sobre a Paixão e Morte do Senhor")
            Calendar.WEDNESDAY, Calendar.SUNDAY -> Pair("Mistérios Gloriosos", "Meditação sobre a Ressurreição e a Glória do Céu")
            Calendar.THURSDAY -> Pair("Mistérios Luminosos", "Meditação sobre a Vida Pública e os Milagres de Jesus")
            else -> Pair("Santo Terço", "Meditação dos mistérios da salvação")
        }
    }

    fun showNotification(context: Context, isTest: Boolean = false) {
        createNotificationChannel(context)

        val (mysteryTitle, mysteryDesc) = getMysteryOfDayInfo()

        val intent = Intent(context, MainActivity::class.java).apply {
            flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TOP
            putExtra("open_tab", 3) // Open Rosary tab
        }

        val pendingIntent = PendingIntent.getActivity(
            context,
            0,
            intent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )

        val title = if (isTest) "🔔 Lembrete Ativado: Hora do Santo Terço" else "📿 Hora do Santo Terço ($mysteryTitle)"
        val contentText = if (isTest)
            "Perfeito! Seu aviso está configurado. Hoje meditamos os $mysteryTitle."
        else
            "Reserve 15 minutos de oração com Maria. Hoje: $mysteryTitle ($mysteryDesc). Toque para rezar."

        val notification = NotificationCompat.Builder(context, CHANNEL_ID)
            .setSmallIcon(android.R.drawable.ic_dialog_info)
            .setContentTitle(title)
            .setContentText(contentText)
            .setStyle(NotificationCompat.BigTextStyle().bigText(contentText))
            .setPriority(NotificationCompat.PRIORITY_DEFAULT)
            .setContentIntent(pendingIntent)
            .setAutoCancel(true)
            .build()

        val notificationManager = context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
        notificationManager.notify(NOTIFICATION_ID, notification)
    }

    fun scheduleDailyAlarm(context: Context, hour: Int, minute: Int) {
        val alarmManager = context.getSystemService(Context.ALARM_SERVICE) as? AlarmManager ?: return

        val intent = Intent(context, RosaryReminderReceiver::class.java).apply {
            action = "com.example.action.ROSARY_REMINDER"
        }

        val pendingIntent = PendingIntent.getBroadcast(
            context,
            ALARM_REQUEST_CODE,
            intent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )

        val calendar = Calendar.getInstance().apply {
            timeInMillis = System.currentTimeMillis()
            set(Calendar.HOUR_OF_DAY, hour)
            set(Calendar.MINUTE, minute)
            set(Calendar.SECOND, 0)
            set(Calendar.MILLISECOND, 0)

            // If time has already passed today, schedule for tomorrow
            if (timeInMillis <= System.currentTimeMillis()) {
                add(Calendar.DAY_OF_YEAR, 1)
            }
        }

        try {
            alarmManager.setRepeating(
                AlarmManager.RTC_WAKEUP,
                calendar.timeInMillis,
                AlarmManager.INTERVAL_DAY,
                pendingIntent
            )
        } catch (e: SecurityException) {
            // Fallback for strict exact alarm restrictions
            try {
                alarmManager.set(
                    AlarmManager.RTC_WAKEUP,
                    calendar.timeInMillis,
                    pendingIntent
                )
            } catch (_: Exception) {}
        }
    }

    fun cancelDailyAlarm(context: Context) {
        val alarmManager = context.getSystemService(Context.ALARM_SERVICE) as? AlarmManager ?: return
        val intent = Intent(context, RosaryReminderReceiver::class.java).apply {
            action = "com.example.action.ROSARY_REMINDER"
        }
        val pendingIntent = PendingIntent.getBroadcast(
            context,
            ALARM_REQUEST_CODE,
            intent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )
        alarmManager.cancel(pendingIntent)
    }
}
