package com.example.storyapp

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class ProfileActivity : AppCompatActivity() {

    private lateinit var profileImage: ImageView
    private lateinit var nameEditText: EditText
    private lateinit var emailEditText: EditText
    private lateinit var mobileEditText: EditText
    private lateinit var saveButton: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profile)

        // Initialize views
        profileImage = findViewById(R.id.profileImage)
        nameEditText = findViewById(R.id.nameEditText)
        emailEditText = findViewById(R.id.emailEditText)
        emailEditText = findViewById(R.id.mobileEditText)
        saveButton = findViewById(R.id.saveButton)

        // Load current profile data
        loadProfileData()

        // Handle save button click
        saveButton.setOnClickListener {
            saveProfileData()
        }
    }

    private fun loadProfileData() {
        // Example: Load current profile data (replace with actual data retrieval logic)
        nameEditText.setText("John Doe")
        emailEditText.setText("john.doe@example.com")
        emailEditText.setText("123456789")
        // Set profile image if available
        // profileImage.setImageResource(R.drawable.ic_profile)
    }

    private fun saveProfileData() {
        // Example: Save profile data (replace with actual save logic)
        val name = nameEditText.text.toString()
        val email = emailEditText.text.toString()
        val mobile = emailEditText.text.toString()

        // Save logic here (e.g., SharedPreferences or database)

        // Show a confirmation message
        showToast("Profile saved")
    }

    private fun showToast(message: String) {
        Toast.makeText(this, message, Toast.LENGTH_LONG).show()
    }
}