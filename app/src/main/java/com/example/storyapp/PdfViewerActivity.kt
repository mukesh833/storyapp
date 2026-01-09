package com.example.storyapp

import android.os.Bundle
import android.webkit.WebChromeClient
import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class PdfViewerActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_pdf_viewer)
        
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val url = intent.getStringExtra("pdf_url")
        val webView = findViewById<WebView>(R.id.webView)
        val progressBar = findViewById<android.widget.ProgressBar>(R.id.progressBar)
        
        webView.settings.javaScriptEnabled = true
        webView.settings.domStorageEnabled = true
        webView.settings.allowFileAccess = true
        webView.settings.builtInZoomControls = true
        webView.settings.displayZoomControls = false
        
        webView.webChromeClient = WebChromeClient()
        
        webView.webViewClient = object : WebViewClient() {
            override fun onPageFinished(view: WebView?, url: String?) {
                super.onPageFinished(view, url)
                progressBar.visibility = android.view.View.GONE
            }
        }

        if (!url.isNullOrEmpty()) {
            var finalUrl = url
            
            // Logic to handle different types of links
            if (url.contains("drive.google.com")) {
                // If it's ALREADY a Google Drive link, don't wrap it in Google Docs Viewer.
                // Just ensure it uses the "/preview" mode which is best for WebViews.
                if (url.contains("/view")) {
                    finalUrl = url.replace("/view", "/preview")
                } else if (!url.contains("/preview")) {
                     // If it doesn't have view or preview, append preview (simplistic approach, usually safe for /file/d/ links)
                     finalUrl = "$url/preview"
                }
            } else {
                 // It is a direct PDF link (e.g. example.com/file.pdf). 
                 // Use Google Docs Viewer to render it.
                 finalUrl = "https://docs.google.com/gview?embedded=true&url=$url"
            }
            
            webView.loadUrl(finalUrl)
        }
    }
}
