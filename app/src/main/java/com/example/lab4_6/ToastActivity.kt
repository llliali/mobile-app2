package com.example.lab4_6

import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class ToastActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_toast)

        // a. создавался объект button, который был ссылкой на кнопку
        val buttonOk: Button = findViewById(R.id.button_ok)

        // b. объекту в button устанавливался обработчик OnClickListener
        buttonOk.setOnClickListener {
            // Создаем Toast с текстом «Кнопка ОК» и отображаем его
            Toast.makeText(this, "Кнопка ОК", Toast.LENGTH_SHORT).show()
        }
    }
}
