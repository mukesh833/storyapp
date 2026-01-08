package com.example.storyapp

import android.os.Bundle
import android.service.autofill.UserData
import android.util.Log
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.firebase.Firebase
import com.google.firebase.database.DatabaseReference
import com.google.firebase.database.database

class RealtimedbActivity : AppCompatActivity() {
    private lateinit var bookname:EditText
    private lateinit var bookid:EditText
    private lateinit var bookwriter:EditText
    private lateinit var bookcategory:EditText
    private lateinit var categoryid:EditText
    private lateinit var link:EditText
    private lateinit var cover_image_linkimage:EditText
    private lateinit var image:EditText
    private lateinit var submitbt:Button
    private lateinit var readbt:Button
    private lateinit var dataTv:TextView


    private lateinit var database: DatabaseReference

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_realtimedb)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        database = Firebase.database.reference.child("books")
        categoryid=findViewById(R.id.catid)
        bookcategory=findViewById(R.id.bookcat)

        bookid=findViewById(R.id.bookid)
        bookname=findViewById(R.id.bookname)
        bookwriter=findViewById(R.id.bookwriter)

        link=findViewById(R.id.booklink)
        cover_image_linkimage=findViewById(R.id.coverlink)
        image=findViewById(R.id.bookimg)
        submitbt=findViewById(R.id.submit)
        readbt=findViewById(R.id.read)
        dataTv=findViewById(R.id.data)



        submitbt.setOnClickListener {

           // val model= Booksname(category_id = 6,bookcategory.text.toString(), book_id = 30,bookname.text.toString(),bookwriter.text.toString(),link.text.toString(),cover_image_linkimage.text.toString(),image.text.toString())


            //database.child("books").child(bookname.text.toString()).setValue(model)
        }

        readbt.setOnClickListener {
            database.child(bookcategory.text.toString().replace("@", "").replace("@", "")).get().addOnSuccessListener {

            dataTv.text = it.value.toString()
        }.addOnFailureListener {
            dataTv.text = it.message.toString()
        }

            }


        }


    }
