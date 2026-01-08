package com.example.storyapp

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.widget.TextView
import android.widget.Toast


class MyReceiver :BroadcastReceiver(){
    override fun onReceive(context: Context?, intent: Intent?) {
        if (intent!!.action==Intent.ACTION_BATTERY_CHANGED){

        //val level=intent.getIntExtra("level",-1);
          //  Toast.makeText(context,level.toString() +"%",Toast.LENGTH_LONG).show()


}

        }

    }

