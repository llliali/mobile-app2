package com.example.lab4_6

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        findViewById<Button>(R.id.nav_toast).setOnClickListener {
            startActivity(Intent(this, ToastActivity::class.java))
        }

        findViewById<Button>(R.id.nav_logging).setOnClickListener {
            startActivity(Intent(this, LoggingActivity::class.java))
        }

        findViewById<Button>(R.id.nav_attributes).setOnClickListener {
            startActivity(Intent(this, AttributesActivity::class.java))
        }
    }
}