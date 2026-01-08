package com.example.storyapp
import android.content.DialogInterface
import android.os.Bundle
import android.view.KeyEvent
import android.widget.Button
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class DialogActivity : AppCompatActivity() {
    private lateinit var androidAlert:Button
    private lateinit var customAlert:Button
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_dialog)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }


        androidAlert =findViewById(R.id.androidAlert)
        customAlert =findViewById(R.id.customAlert)


        androidAlert.setOnClickListener {
            var alertDialog:AlertDialog = AlertDialog.Builder(this@DialogActivity)
                .setTitle("Notice")
                .setMessage("Update your app")
                .setIcon(R.drawable.ic_launcher_foreground)
                .setPositiveButton("proced", object : DialogInterface.OnClickListener {
                    override fun onClick(dialog: DialogInterface?, which: Int) {
                        Toast.makeText(this@DialogActivity, "Proceed", Toast.LENGTH_LONG).show()
                    }
                })
                .setNegativeButton("cancel", object : DialogInterface.OnClickListener {
                    override fun onClick(dialog: DialogInterface?, which: Int) {
                        Toast.makeText(this@DialogActivity, "Cancel", Toast.LENGTH_LONG).show()
                    }
                })
                .create()

            alertDialog.show()
        }
    }
}