package com.example.storyapp

import androidx.room.Entity
import androidx.room.PrimaryKey


@Entity(tableName = "user")
data class UserEntity(
    @PrimaryKey(autoGenerate = true)
    var id :Int = 0,
    var userName :String,
    var userAge :Int,
    var userAddress  :String,

)
