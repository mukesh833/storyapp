package com.example.storyapp

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.firebase.Firebase
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.DatabaseReference
import com.google.firebase.database.ValueEventListener
import com.google.firebase.database.database
import com.google.firebase.database.getValue

class UserloginActivity : AppCompatActivity() {
    private lateinit var username: EditText
    private lateinit var useremail: EditText
    private lateinit var usermobile: EditText
    private lateinit var conformbt: Button
    private lateinit var readbt: Button
    private lateinit var dataTv: TextView


    private lateinit var database: DatabaseReference

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_userlogin)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        database = Firebase.database.reference.child("Users")
        username = findViewById(R.id.username)
        useremail = findViewById(R.id.useremail)
        usermobile = findViewById(R.id.usermobile)
        conformbt = findViewById(R.id.conform)
        readbt = findViewById(R.id.readdata)
        dataTv = findViewById(R.id.datat)


        conformbt.setOnClickListener {

            val model = Users(username.text.toString(), useremail.text.toString(), usermobile.text.toString())


            database.child(useremail.text.toString().replace("@","").replace(".","")).setValue(model)
        }

        readbt.setOnClickListener {
                database.child(useremail.text.toString().replace("@", "").replace("@", "")).get().addOnSuccessListener {

                    dataTv.text = it.value.toString()
                }.addOnFailureListener {
                    dataTv.text = it.message.toString()
                }
        }

    }
}



