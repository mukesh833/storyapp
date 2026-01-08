package com.example.storyapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class signupActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_signup)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.buttonSignUp)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets

            

        }
        val emaillayout=findViewById<EditText>(R.id.editTextEmail)
        val namelayout=findViewById<EditText>(R.id.editTextUsername)
        val passwordlayout=findViewById<EditText>(R.id.editTextPassword)
        val signbtn=findViewById<Button>(R.id.buttonSignUp)

        signbtn.text="signup button"
        signbtn.setOnClickListener {

        }

        val namedata=intent.getStringExtra("name");
        val agedata=intent.getIntExtra("age",0);
        Toast.makeText(this,namedata+agedata,Toast.LENGTH_LONG).show()


    }
}