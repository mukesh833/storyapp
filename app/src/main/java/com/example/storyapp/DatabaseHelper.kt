package com.example.storyapp

import android.content.Context
import androidx.room.Room

object DatabaseHelper {
    private var INSTANCE: AppDataBase? = null


    fun getInstance(context: Context):  AppDataBase {
        if (INSTANCE == null) {
            synchronized( AppDataBase::class) {
                INSTANCE = Room.databaseBuilder(
                    context.applicationContext,
                    AppDataBase::class.java,
                    "room-database"
                ).build()

            }
        }
        else{

        }
        return INSTANCE!!
    }






}