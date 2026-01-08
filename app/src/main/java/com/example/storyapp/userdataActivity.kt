package com.example.storyapp

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleCoroutineScope
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.launch

class userdataActivity : AppCompatActivity() {
    private lateinit var nameEt:EditText
    private lateinit var ageEt:EditText
    private lateinit var addressEt:EditText
    private lateinit var saveBt:Button
    private lateinit var dataTv:TextView
    private lateinit var deleteBt:Button
    private lateinit var updateBt:Button




    private lateinit var db:AppDataBase
    private lateinit var userDao: UserDao
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_userdata)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        nameEt=findViewById(R.id.username)
        ageEt=findViewById(R.id.userage)
        addressEt=findViewById(R.id.useraddress)
        saveBt=findViewById(R.id.save)
        dataTv=findViewById(R.id.data)
        deleteBt=findViewById(R.id.del)
        updateBt=findViewById(R.id.update)

        db=DatabaseHelper.getInstance(this,)
        userDao=db.UserDao()


        saveBt.setOnClickListener {

            lifecycleScope.launch {
                val model = UserEntity(
                    id = 0,
                    nameEt.text.toString(),
                    Integer.parseInt(ageEt.text.toString())    ,
                    addressEt.text.toString(),
                    )
                userDao.insertUser(model)

                dataTv.text=userDao.getAllUser().toList().toString()


            }

        }

        updateBt.setOnClickListener {

            lifecycleScope.launch {
                val model = UserEntity(
                    id = 3,
                    nameEt.text.toString(),
                    Integer.parseInt(ageEt.text.toString())    ,
                    addressEt.text.toString())
                userDao.updateUser(model.userName,model.userAddress,model.userAge)

                dataTv.text=userDao.getOnerUser(3).toString()


            }

        }



        deleteBt.setOnClickListener {

            lifecycleScope.launch {
                val model = UserEntity(
                     2,
                    nameEt.text.toString(),
                    Integer.parseInt(ageEt.text.toString())    ,
                    addressEt.text.toString())
                userDao.deleteUser(model)

                dataTv.text=userDao.getAllUser().toList().toString()


            }

        }


    }
}