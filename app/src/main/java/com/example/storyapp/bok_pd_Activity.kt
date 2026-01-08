package com.example.storyapp

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.ListView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.storyapp.R.id.main
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.DatabaseReference
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener

class bok_pd_Activity : AppCompatActivity() {
    private lateinit var bookList: ListView
    private lateinit var databaseReference: DatabaseReference
    private val bookNames = mutableListOf<String>()
    private val pdfUrls = mutableListOf<String>()
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_bok_pd)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(main)) {v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        bookList = findViewById(R.id.book_list)
            databaseReference = FirebaseDatabase.getInstance().reference

            databaseReference.child("books").addValueEventListener(object : ValueEventListener {
                override fun onDataChange(dataSnapshot: DataSnapshot) {
                    bookNames.clear()
                    pdfUrls.clear()
                    for (child in dataSnapshot.children) {
                        val bookName = child.key
                        val pdfUrl = child.child("pdf_url").value as String
                        bookNames.add(bookName.toString())
                        pdfUrls.add(pdfUrl)
                    }
                    val adapter = ArrayAdapter(this@bok_pd_Activity, android.R.layout.simple_list_item_1, bookNames)
                    bookList.adapter = adapter
                }

                override fun onCancelled(databaseError: DatabaseError) {
                    // Handle the error
                }
            })

            bookList.onItemClickListener = AdapterView.OnItemClickListener {_, _, position, _ ->
                val pdfUrl = pdfUrls[position]
                val intent = Intent(Intent.ACTION_VIEW)
                intent.setDataAndType(Uri.parse(pdfUrl), "application/pdf")
                startActivity(intent)
            }
        }
    }

