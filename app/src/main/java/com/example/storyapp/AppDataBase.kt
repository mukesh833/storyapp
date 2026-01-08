package com.example.storyapp

import androidx.room.Database
import androidx.room.DatabaseConfiguration
import androidx.room.InvalidationTracker
import androidx.room.RoomDatabase
import androidx.sqlite.db.SupportSQLiteOpenHelper
@Database(entities = [UserEntity::class], version = 1)
 abstract class AppDataBase : RoomDatabase() {



   abstract fun UserDao() :  UserDao
}