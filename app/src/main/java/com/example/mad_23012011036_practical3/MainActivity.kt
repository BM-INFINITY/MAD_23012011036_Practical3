package com.example.mad_23012011036_practical3

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.provider.CallLog
import android.provider.MediaStore
import android.provider.AlarmClock
import android.widget.Button
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val webUrl = findViewById<EditText>(R.id.editTextText)
        val phoneInput = findViewById<EditText>(R.id.editTextText1)

        // 1. Browse URL
        findViewById<Button>(R.id.button).setOnClickListener {
            val url = webUrl.text.toString()
            if (url.isNotEmpty()) {
                val intent = Intent(Intent.ACTION_VIEW, Uri.parse("https://$url"))
                startActivity(intent)
            }
        }

        // 2. Make Call
        findViewById<Button>(R.id.button1).setOnClickListener {
            val phone = phoneInput.text.toString()
            if (phone.isNotEmpty()) {
                val callIntent = Intent(Intent.ACTION_DIAL).apply {
                    data = Uri.parse("tel:$phone")
                }
                startActivity(callIntent)
            }
        }

        // 3. Open Call Log
        findViewById<Button>(R.id.button2).setOnClickListener {
            val intent = Intent(Intent.ACTION_VIEW).apply {
                type = CallLog.Calls.CONTENT_TYPE
            }
            startActivity(intent)
        }

        // 4. Open Gallery
        findViewById<Button>(R.id.button3).setOnClickListener {
            val intent = Intent(Intent.ACTION_VIEW).apply {
                type = "image/*"
            }
            startActivity(intent)
        }

        // 5. Open Camera
        findViewById<Button>(R.id.button4).setOnClickListener {
            val cameraIntent = Intent(MediaStore.ACTION_IMAGE_CAPTURE)
            startActivity(cameraIntent)
        }

        // 6. Open Alarm
        findViewById<Button>(R.id.button5).setOnClickListener {
            val alarmIntent = Intent(AlarmClock.ACTION_SHOW_ALARMS)
            startActivity(alarmIntent)
        }

        // 7. Open Login Activity
        findViewById<Button>(R.id.button6).setOnClickListener {
            val loginIntent = Intent(this, LoginActivity::class.java)
            startActivity(loginIntent)
        }
    }
}
