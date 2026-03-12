package com.example.myapplication

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_main)

        val weightInput = findViewById<EditText>(R.id.weightInput)
        val saveButton = findViewById<Button>(R.id.saveButton)

        val prefs = getSharedPreferences("weights", MODE_PRIVATE)

        saveButton.setOnClickListener {

            val weight = weightInput.text.toString()

            if (weight.isNotEmpty()) {

                prefs.edit()
                    .putString("weight", weight)
                    .apply()

                println("Weight saved: $weight")
            }
        }
    }
}