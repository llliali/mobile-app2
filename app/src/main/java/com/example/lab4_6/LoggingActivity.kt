package com.example.lab4_6

import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity
import timber.log.Timber

class LoggingActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_logging)

        // 9. «Посадите дерево» (проинициализируйте) Timber
        if (Timber.treeCount == 0) {
            Timber.plant(Timber.DebugTree())
        }

        val editText = findViewById<EditText>(R.id.edit_text_log)
        val buttonLog = findViewById<Button>(R.id.button_log)
        val buttonTimber = findViewById<Button>(R.id.button_timber)

        // 6. Обработчик для кнопки button_log (verbose сообщение с тегом «From EditText»)
        buttonLog.setOnClickListener {
            val message = editText.text.toString()
            Log.v("From EditText", message)
        }

        // 10. Обработчик для кнопки button_timber (verbose сообщение без тега через Timber)
        buttonTimber.setOnClickListener {
            val message = editText.text.toString()
            Timber.v(message)
        }
    }
}
