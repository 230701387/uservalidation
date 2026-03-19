package com.example.uservalidation

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        // Edge-to-edge
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // UI elements
        val usernameInput = findViewById<EditText>(R.id.editUsername)
        val idInput = findViewById<EditText>(R.id.editID)
        val button = findViewById<Button>(R.id.btnValidate)
        val resultText = findViewById<TextView>(R.id.textResult)

        button.setOnClickListener {
            val username = usernameInput.text.toString().trim()
            val id = idInput.text.toString().trim()

            // 1. Empty check
            if (username.isEmpty() || id.isEmpty()) {
                resultText.text = "Fields cannot be empty"
                return@setOnClickListener
            }

            // 2. Username → alphabets only
            val nameRegex = Regex("^[A-Za-z]+$")
            if (!username.matches(nameRegex)) {
                resultText.text = "Username must contain only alphabets"
                return@setOnClickListener
            }

            // 3. ID → exactly 4 digits
            val idRegex = Regex("^[0-9]{4}$")
            if (!id.matches(idRegex)) {
                resultText.text = "ID must be exactly 4 digits"
                return@setOnClickListener
            }

            // All valid
            resultText.text = "Valid Username & ID ✅"
        }
    }
}