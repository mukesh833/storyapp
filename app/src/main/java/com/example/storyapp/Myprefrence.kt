package com.example.storyapp

import android.content.Context
import android.content.SharedPreferences

class Myprefrence(context:Context) {
    private var prefname="pref"
    private lateinit var prefrence:SharedPreferences
    private lateinit var editor:SharedPreferences.Editor
     private var Namekey="name_key"
    private var IsLogin="login_key"

    init {
        prefrence= context.getSharedPreferences(prefname,Context.MODE_PRIVATE)
        editor=prefrence.edit()

    }
    fun getName():String{
        return prefrence.getString(Namekey,"").toString()
    }
    fun setName(name:String) {
        editor.putString(Namekey,name)
        editor.commit()
    }
    fun getIsLogin():Boolean{
        return prefrence.getBoolean(IsLogin,false)
    }
    fun setIsLogin(login:Boolean) {
        editor.putBoolean(IsLogin,login)
        editor.commit()
    }

    fun logout() {
        editor.clear()
        editor.commit()
    }

    }





