package com.autoride.assistant

import android.service.notification.NotificationListenerService
import android.service.notification.StatusBarNotification
import android.app.Notification
import android.content.Context
import android.util.Log

class RideNotificationListener : NotificationListenerService() {
    override fun onNotificationPosted(sbn: StatusBarNotification) {
        val prefs = getSharedPreferences("settings", Context.MODE_PRIVATE)
        if (!prefs.getBoolean("enabled", true)) return

        val packageName = sbn.packageName.lowercase()
        // Package-name matching is intentionally broad; confirm the official driver apps
        // installed on the phone before relying on notifications.
        val looksLikeRideApp = listOf("uber", "rapido", "ola").any { packageName.contains(it) }
        if (!looksLikeRideApp) return

        val extras = sbn.notification.extras
        val title = extras.getCharSequence(Notification.EXTRA_TITLE)?.toString().orEmpty()
        val body = extras.getCharSequence(Notification.EXTRA_TEXT)?.toString().orEmpty()
        val bigText = extras.getCharSequence(Notification.EXTRA_BIG_TEXT)?.toString().orEmpty()
        val content = listOf(title, body, bigText).filter { it.isNotBlank() }.joinToString(" | ")
        Log.i("AutoRideAssistant", "Ride app notification from $packageName: $content")

        // Safe MVP: do not click Accept, use Accessibility, or trigger a booking.
        // Notification formats vary by app, language, and version. Parsing is not
        // reliable enough to make an unattended accept/reject decision.
    }
}
