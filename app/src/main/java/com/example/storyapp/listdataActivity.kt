package com.example.storyapp

import android.os.Bundle
import android.view.View
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.Spinner
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.navigation.NavigationBarView.OnItemSelectedListener

class listdataActivity : AppCompatActivity() {
    private lateinit var pref:Myprefrence
    private lateinit var spinner:Spinner
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_listdata)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }





        pref = Myprefrence(this)




        spinner=findViewById(R.id.spinner)
        val mood= arrayOf("thrills","fantasy","Romantic","horror","dramatic")
        val ad:ArrayAdapter<String> = ArrayAdapter(this,android.R.layout.simple_list_item_1,mood)
        ad.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinner.adapter= ad
        spinner.onItemSelectedListener = object : AdapterView.OnItemSelectedListener{
            override fun onNothingSelected(parent: AdapterView<*>?) {

            }

            override fun onItemSelected(parent: AdapterView<*>?, view: View?, position: Int, id: Long) {


                pref.setName(mood[position])
                if (mood[position]=="fantasy")
pref.setIsLogin(true)
                Toast.makeText(applicationContext,mood[position],Toast.LENGTH_LONG).show()

            }

        }



    }
}