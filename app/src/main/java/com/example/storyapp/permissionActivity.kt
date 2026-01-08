package com.example.storyapp

import android.Manifest.permission.LOCATION_HARDWARE
import android.content.Intent
import android.content.pm.PackageManager
import android.graphics.Bitmap
import android.os.Bundle
import android.provider.ContactsContract
import android.provider.MediaStore
import android.widget.Button
import android.widget.ImageView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class permissionActivity : AppCompatActivity() {
    private lateinit var img: ImageView
    private lateinit var btn: Button
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_permission)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        img = findViewById(R.id.img)
        btn = findViewById(R.id.btn)

        btn.setOnClickListener {
            if (checkpermission()) {
                val i=Intent(MediaStore.ACTION_IMAGE_CAPTURE)
                startActivityForResult(i,100)
            } else {
                requestpermission()
            }

        }
    }

    fun checkpermission(): Boolean {
        if (ContextCompat.checkSelfPermission(
                this@permissionActivity,
                android.Manifest.permission.CAMERA
            ) != PackageManager.PERMISSION_GRANTED
        ) {
            return false
        } else {
            return true
        }

    }
fun requestpermission() {
    ActivityCompat.requestPermissions(
        this, (arrayOf(android.Manifest.permission.CAMERA,
            android.Manifest.permission.LOCATION_HARDWARE,android.Manifest.permission.CALL_PHONE)),100)
}

    override fun onRequestPermissionsResult(
        requestCode: Int,
        permissions: Array<out String>,
        grantResults: IntArray
    ) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults)
        if (grantResults.size>0 && grantResults.get(0)==PackageManager.PERMISSION_GRANTED){
            Toast.makeText(applicationContext,"permission granted",Toast.LENGTH_LONG).show()
    }
}


    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if(resultCode==100){
            val photo=data!!.extras!!.get("data") as Bitmap
            img.setImageBitmap(photo as Bitmap?)
        }

















    }

}
















