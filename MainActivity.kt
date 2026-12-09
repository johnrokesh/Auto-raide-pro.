package com.autoride.assistant

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.provider.Settings
import android.widget.*
import android.graphics.Typeface
import android.view.ViewGroup
import android.content.Context

class MainActivity : Activity() {
    private lateinit var status: TextView
    private lateinit var minFare: EditText
    private lateinit var maxKm: EditText
    private lateinit var enabled: Switch

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val prefs = getSharedPreferences("settings", Context.MODE_PRIVATE)
        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(36, 36, 36, 36)
        }
        fun heading(text: String, size: Float = 22f) = TextView(this).apply {
            this.text = text; textSize = size; setTypeface(null, Typeface.BOLD)
        }
        layout.addView(heading("🚖 AUTO RIDE PRO"))
        layout.addView(TextView(this).apply {
            text = "Rapido • Uber • Ola  |  Driver helper"
            textSize = 15f
        })
        layout.addView(heading("Ride Filter Settings", 18f))
        minFare = EditText(this).apply {
            hint = "குறைந்தபட்ச கட்டணம் (₹)"
            inputType = 2
            setText(prefs.getInt("minFare", 100).toString())
        }
        maxKm = EditText(this).apply {
            hint = "அதிகபட்ச Pickup தூரம் (km)"
            inputType = 2
            setText(prefs.getInt("maxKm", 2).toString())
        }
        enabled = Switch(this).apply {
            text = "Ride notifications கண்காணிக்கவும்"
            isChecked = prefs.getBoolean("enabled", true)
        }
        layout.addView(minFare)
        layout.addView(maxKm)
        layout.addView(enabled)
        val save = Button(this).apply {
            text = "அமைப்புகளை சேமி"
            setOnClickListener {
                prefs.edit()
                    .putInt("minFare", minFare.text.toString().toIntOrNull() ?: 100)
                    .putInt("maxKm", maxKm.text.toString().toIntOrNull() ?: 5)
                    .putBoolean("enabled", enabled.isChecked)
                    .apply()
                Toast.makeText(this@MainActivity, "சேமிக்கப்பட்டது", Toast.LENGTH_SHORT).show()
                refreshStatus()
            }
        }
        layout.addView(save)
        val permission = Button(this).apply {
            text = "Notification Access அனுமதி திற"
            setOnClickListener { startActivity(Intent(Settings.ACTION_NOTIFICATION_LISTENER_SETTINGS)) }
        }
        layout.addView(permission)
        status = TextView(this).apply { textSize = 16f }
        layout.addView(status)
        layout.addView(TextView(this).apply {
            text = "\nகுறிப்பு: இந்த ஆரம்ப பதிப்பு Ride notification-களை மட்டும் வாசித்து filter செய்யும். Ride-ஐ தானாக Accept செய்யாது. Driver app-இல் நீயே சரிபார்த்து Accept செய்ய வேண்டும்."
            textSize = 14f
        })
        setContentView(ScrollView(this).apply { addView(layout) })
        refreshStatus()
    }

    private fun refreshStatus() {
        val prefs = getSharedPreferences("settings", Context.MODE_PRIVATE)
        status.text = "\nகுறைந்தபட்ச கட்டணம்: ₹${prefs.getInt("minFare",100)}" +
            "\nPickup வரம்பு: ${prefs.getInt("maxKm",2)} km" +
            "\nகண்காணிப்பு: ${if (prefs.getBoolean("enabled",true)) "On" else "Off"}" +
            "\n\nஅடுத்த படி: Notification Access-ஐ Settings-ல் இயக்கவும்."
    }
}
