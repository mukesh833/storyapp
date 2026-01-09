package com.example.storyapp

import android.content.ActivityNotFoundException
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class detailActivity : AppCompatActivity() {

    private lateinit var readButton: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_detail)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        readButton = findViewById(R.id.con)
        
        // Improve UI text
        readButton.text = "Read Book (Click to Open PDF)"

        val book = intent.getSerializableExtra("book_data") as? Booksname

        readButton.setOnClickListener {
            if (book != null && !book.link.isNullOrEmpty()) {
                openPdf(book.link!!)
            } else {
                Toast.makeText(this, "No PDF link available for this book.", Toast.LENGTH_SHORT).show()
                // For debugging if book is null but logic should pass
                if (book == null) Toast.makeText(this, "Error receiving book data.", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun openPdf(pdfUrl: String) {
        // As per user request: "Simple WebView, no clutter"
        // We launch our internal PdfViewerActivity which uses Google Docs Viewer in a WebView.
        val intent = Intent(this, PdfViewerActivity::class.java)
        intent.putExtra("pdf_url", pdfUrl)
        startActivity(intent)
    }
}
