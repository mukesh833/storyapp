package com.example.storyapp

import android.os.Bundle
import android.util.Log
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.firebase.database.*

class functionalityActivity : AppCompatActivity() {
    private lateinit var database: DatabaseReference
    private lateinit var rec: RecyclerView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_functionality)

        // Set padding based on system bars (if needed)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val booksList: MutableList<Booksname> = mutableListOf<Booksname>()

        rec=findViewById(R.id.rec)
        database = FirebaseDatabase.getInstance().reference.child("Sheet1")

        database.get().addOnCompleteListener {
            for (snapshot in it.result.children) {
                val book = snapshot.getValue(Booksname::class.java)
                if (book != null) {
                    booksList.add(book)
                }
            }
            Log.d("FIREBASE", "${it.result}")
            if (booksList.isNotEmpty()) {
                Log.d("FIREBASE", "Number of books retrieved: ${booksList.size}")
                rec.layoutManager = LinearLayoutManager(this@functionalityActivity)
                rec.adapter = StoryAdapter(this@functionalityActivity, booksList)
            }
        }
    }
}
