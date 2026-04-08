package com.example.travelmobileapp

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import android.widget.Button

class SecondActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_second)

        val resultText = findViewById<TextView>(R.id.resultText)
        val backButton = findViewById<Button>(R.id.backButton)

        val plan = intent.getStringExtra("plan")
        resultText.text = plan

        backButton.setOnClickListener {
            finish() // goes back to MainActivity
        }
    }
}