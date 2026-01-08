package com.example.storyapp

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.DatabaseReference
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener

class boookpdf_Activity : AppCompatActivity() {
    private lateinit var database: DatabaseReference
    private lateinit var bookNameEditText: EditText
    private lateinit var openPdfButton: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_boookpdf)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) {v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        database = FirebaseDatabase.getInstance().reference
        bookNameEditText = findViewById(R.id.bookNameEditText)
        openPdfButton = findViewById(R.id.openPdfButton)

        openPdfButton.setOnClickListener {
            val book_name = bookNameEditText.text.toString().trim()
            if (book_name.isNotEmpty()) {
                fetchPdfUrl(book_name)
            } else {
                Toast.makeText(this, "Please enter a book name", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun fetchPdfUrl(book_name: String) {
        val bookRef = database.child("Sheet1").child(book_name)

        bookRef.addListenerForSingleValueEvent(object : ValueEventListener {
            override fun onDataChange(dataSnapshot: DataSnapshot) {
                if (dataSnapshot.exists()) {
                    val pdfUrl = dataSnapshot.getValue(String::class.java)
                    if (pdfUrl != null) {
                        openPdf(pdfUrl)
                    } else {
                        Toast.makeText(this@boookpdf_Activity, "No URL found for this book", Toast.LENGTH_SHORT).show()
                    }
                } else {
                    Toast.makeText(this@boookpdf_Activity, "Book not found", Toast.LENGTH_SHORT).show()
                }
            }

            override fun onCancelled(databaseError: DatabaseError) {
                Toast.makeText(this@boookpdf_Activity, "Failed to retrieve data", Toast.LENGTH_SHORT).show()
            }
        })
    }

    private fun openPdf(pdfUrl: String) {
        val intent = Intent(Intent.ACTION_VIEW)
        intent.data = Uri.parse(pdfUrl)
        intent.flags = Intent.FLAG_ACTIVITY_NO_HISTORY
        startActivity(intent)
    }

}

