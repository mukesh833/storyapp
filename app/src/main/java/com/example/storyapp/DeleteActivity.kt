package com.example.storyapp

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.storyapp.R

class deleteActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_delete)

        val usernameEditText = findViewById<EditText>(R.id.username)
        val emailEditText = findViewById<EditText>(R.id.email)
        val deactivateButton = findViewById<Button>(R.id.deactivateButton)
        val deleteButton = findViewById<Button>(R.id.deleteButton)

        deactivateButton.setOnClickListener {
            val username = usernameEditText.text.toString()
            val email = emailEditText.text.toString()

            if (username.isNotEmpty() && email.isNotEmpty()) {
                Toast.makeText(this, "Account deactivated: Username: $username, Email: $email", Toast.LENGTH_LONG).show()
                // Add your deactivate logic here
            } else {
                Toast.makeText(this, "Please enter all details", Toast.LENGTH_SHORT).show()
            }
        }

        deleteButton.setOnClickListener {
            val username = usernameEditText.text.toString()
            val email = emailEditText.text.toString()

            if (username.isNotEmpty() && email.isNotEmpty()) {
                Toast.makeText(this, "Account deleted: Username: $username, Email: $email", Toast.LENGTH_LONG).show()
                // Add your delete logic here
            } else {
                Toast.makeText(this, "Please enter all details", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
