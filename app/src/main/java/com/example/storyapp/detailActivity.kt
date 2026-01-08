package com.example.storyapp

import android.content.Intent
import android.net.Uri
import android.view.ContextMenu
import android.view.Menu
import android.view.MenuInflater
import android.view.MenuItem
import android.view.View
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.PopupMenu
import androidx.appcompat.widget.Toolbar
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.room.Delete
import com.bumptech.glide.Glide
import com.example.storyapp.databinding.FragmentSettingfragmentBinding
import android.os.Bundle as OsBundle

class detailActivity : AppCompatActivity() {
    private lateinit var pref:Myprefrence
    private lateinit var textview:TextView
    override fun onCreate(savedInstanceState: OsBundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_detail)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        textview=findViewById(R.id.con)
textview.setOnClickListener {
    databaseList()
}






        //val image= findViewById<ImageView>(R.id.image)






        //val imageurl=intent.getStringExtra("image")



        //Glide
          // .with(this)
            //.load(imageurl)
            //.centerCrop()
            //.into(image)
       // image.setOnClickListener {
           // val intent =Intent(this,homeActivity::class.java)
          //  startActivity(intent)
        //}


       //registerForContextMenu(image)




        //Toast.makeText(this,pref.getName(),Toast.LENGTH_LONG).show()
    }

    override fun onCreateContextMenu(
        menu: ContextMenu?,
        v: View?,
        menuInfo: ContextMenu.ContextMenuInfo?
    ) {
        super.onCreateContextMenu(menu, v, menuInfo)
        val inflater=MenuInflater(this)
        inflater.inflate(R.menu.menu_main,menu)


    }

    override fun onContextItemSelected(item: MenuItem): Boolean {
         super.onContextItemSelected(item)
        when(item.itemId) {
            R.id.cut -> {
                Toast.makeText(this, "setting", Toast.LENGTH_LONG).show()
            }

            R.id.copy -> {
                Toast.makeText(this, "setting", Toast.LENGTH_LONG).show()
            }

            R.id.paste -> {
                Toast.makeText(this, "setting", Toast.LENGTH_LONG).show()
            }
        }
            return true


    }





    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
         super.onCreateOptionsMenu(menu)
        val inflater=MenuInflater(this)
       inflater.inflate(R.menu.menu_main,menu)
        return true
    }


    override fun onOptionsItemSelected(item: MenuItem): Boolean { (item)
        when(item.itemId){
            R.id.settings->{
                openSettingsScreen()
                         }
            R.id.delete->{
               opendeletescreen()

            }
            R.id.deactivate->{
               opendeletescreen()

            }
            R.id.profile->{
                openProfileScreen()

            }
            R.id.logout->{
                openlogoutscreen()
            }
        }



        return true
    }
    //profile screen
    private fun openProfileScreen() {
        val intent = Intent(this, ProfileActivity::class.java)
        startActivity(intent)
    }


//setting screen
private fun openSettingsScreen(): Boolean {
    val intent = Intent(this, FragmentSettingfragmentBinding::class.java)
    startActivity(intent)
    return true
}
    private fun opendeletescreen(): Boolean {
        val intent = Intent(this, deleteActivity::class.java)
        startActivity(intent)
        return true
    }

    private fun openlogoutscreen(): Boolean {
        val intent = Intent(this, LogoutActivity::class.java)
        startActivity(intent)
        return true
    }







}