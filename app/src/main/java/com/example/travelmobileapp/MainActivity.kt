package com.example.travelmobileapp

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.text.Editable
import android.widget.TextView
import android.text.TextWatcher
import androidx.appcompat.app.AppCompatActivity
import android.content.Intent

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // 👇 PUT findViewById HERE
        val input = findViewById<EditText>(R.id.destinationInput)
        val button = findViewById<Button>(R.id.planButton)

        // 👇 THEN your logic
        input.addTextChangedListener(object : TextWatcher {
            override fun afterTextChanged(s: Editable?) {
                val isNotEmpty = s.toString().trim().isNotEmpty()

                button.isEnabled = isNotEmpty

                if (isNotEmpty) {
                    button.setBackgroundTintList(
                        android.content.res.ColorStateList.valueOf(
                            android.graphics.Color.parseColor("#2196F3")
                        )
                    )
                } else {
                    button.setBackgroundTintList(
                        android.content.res.ColorStateList.valueOf(
                            android.graphics.Color.parseColor("#A9A9A9")
                        )
                    )
                }
            }

            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
        })

        button.setOnClickListener {
            val destination = input.text.toString()

            val plan = when (destination.lowercase()) {
                "paris" -> "Visit Eiffel Tower 🗼\nGo to Louvre 🎨\nEat pastries 🥐"
                "hawaii" -> "Relax on beach 🏖️\nSnorkel 🤿\nSee volcano 🌋"
                else -> "Explore $destination\nTry local food 🍜\nTake photos 📸"
            }

            val intent = Intent(this, SecondActivity::class.java)
            intent.putExtra("plan", plan)
            startActivity(intent)
        }
    }

}

