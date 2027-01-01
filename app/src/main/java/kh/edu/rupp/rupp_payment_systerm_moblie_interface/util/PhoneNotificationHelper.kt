package kh.edu.rupp.rupp_payment_systerm_moblie_interface.util

import android.Manifest
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Build
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import androidx.core.content.ContextCompat
import kh.edu.rupp.rupp_payment_systerm_moblie_interface.MainActivity
import kh.edu.rupp.rupp_payment_systerm_moblie_interface.R
import kh.edu.rupp.rupp_payment_systerm_moblie_interface.data.remote.dto.NotificationResponse

/**
 * Displays real Android system notifications in the student's phone status bar / notification shade
 * when new payment notifications arrive from the backend.
 */
object PhoneNotificationHelper {
    private const val CHANNEL_ID = "rupp_payment_alerts"
    private const val CHANNEL_NAME = "RUPP Payment Alerts"
    private const val PREFS_NAME = "rupp_phone_notifications"
    private const val KEY_SHOWN_IDS = "shown_notification_ids"

    fun ensureChannel(context: Context) {
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.O) return
        val manager = context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
        if (manager.getNotificationChannel(CHANNEL_ID) != null) return
        val channel = NotificationChannel(
            CHANNEL_ID,
            CHANNEL_NAME,
            NotificationManager.IMPORTANCE_HIGH
        ).apply {
            description = "Alerts when Admin or Finance adds or updates a student payment"
            enableVibration(true)
        }
        manager.createNotificationChannel(channel)
    }

    fun showUnseenNotifications(context: Context, notifications: List<NotificationResponse>): Boolean {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        val shown = prefs.getStringSet(KEY_SHOWN_IDS, emptySet())?.toMutableSet() ?: mutableSetOf()
        val unseen = notifications.filter { !it.read && !shown.contains(it.id.toString()) }
        if (unseen.isEmpty()) return false

        ensureChannel(context)

        val canPost = Build.VERSION.SDK_INT < Build.VERSION_CODES.TIRAMISU ||
            ContextCompat.checkSelfPermission(context, Manifest.permission.POST_NOTIFICATIONS) == PackageManager.PERMISSION_GRANTED

        unseen.forEach { item ->
            if (canPost) {
                val intent = Intent(context, MainActivity::class.java).apply {
                    flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TOP
                }
                val pendingIntent = PendingIntent.getActivity(
                    context,
                    item.id.toInt(),
                    intent,
                    PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
                )

                val notification = NotificationCompat.Builder(context, CHANNEL_ID)
                    .setSmallIcon(R.mipmap.ic_launcher)
                    .setContentTitle(item.title)
                    .setContentText(item.message)
                    .setStyle(NotificationCompat.BigTextStyle().bigText(item.message))
                    .setPriority(NotificationCompat.PRIORITY_HIGH)
                    .setAutoCancel(true)
                    .setContentIntent(pendingIntent)
                    .build()

                runCatching {
                    NotificationManagerCompat.from(context).notify(item.id.toInt(), notification)
                }
            }
            shown.add(item.id.toString())
        }

        prefs.edit().putStringSet(KEY_SHOWN_IDS, shown).apply()
        return true
    }
}
