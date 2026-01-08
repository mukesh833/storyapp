package com.example.storyapp

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.storyapp.R

class LogoutActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_logout)

        val usernameEditText = findViewById<EditText>(R.id.username)
        val emailEditText = findViewById<EditText>(R.id.email)
        val submitButton = findViewById<Button>(R.id.submitButton)
        val logoutButton = findViewById<Button>(R.id.logoutButton)

        submitButton.setOnClickListener {
            val username = usernameEditText.text.toString()
            val email = emailEditText.text.toString()

            if (username.isNotEmpty() && email.isNotEmpty()) {
                Toast.makeText(this, "User details submitted: Username: $username, Email: $email", Toast.LENGTH_LONG).show()
            } else {
                Toast.makeText(this, "Please enter all details", Toast.LENGTH_SHORT).show()
            }
        }

        logoutButton.setOnClickListener {
            Toast.makeText(this, "Logged out successfully.", Toast.LENGTH_SHORT).show()
            // Add your logout logic here
            finish()
        }
    }
}
