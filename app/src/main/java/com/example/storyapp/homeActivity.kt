package com.example.storyapp

import android.content.Intent
import android.media.MediaPlayer
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import android.widget.SeekBar
import android.widget.Toast
import android.widget.VideoView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.fragment.app.Fragment
import com.google.android.gms.common.api.internal.ListenerHolder.Notifier
import com.google.android.material.bottomnavigation.BottomNavigationView

class homeActivity : AppCompatActivity() {

    private lateinit var pref:Myprefrence


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_home)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val bottomnav = findViewById<BottomNavigationView>(R.id.bottomnav)


        pref =Myprefrence(this)






        LoadFragment(homefragment())
        bottomnav.setOnItemSelectedListener { item ->


            when (item.itemId) {
                R.id.homem -> {
                    LoadFragment(homefragment())
                    return@setOnItemSelectedListener true

                }

                R.id.search-> {
                    LoadFragment(Search1Fragment())
                    return@setOnItemSelectedListener true

                }



                R.id.library -> {
                    LoadFragment(libraryFragment())
                    return@setOnItemSelectedListener true

                }

                else -> {
                    return@setOnItemSelectedListener true
                }
            }




        }


    }
    fun LoadFragment(current: Fragment){
        supportFragmentManager.beginTransaction().replace(R.id.container2,current).commit()
    }
}

