package com.example.storyapp

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update


@Dao
interface UserDao {


    @Query("select * from user")
    suspend fun getAllUser():List<UserEntity>



    @Query("select * from user where id =:id")
    suspend fun getOnerUser(id:Int):UserEntity



    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun  insertUser(user :UserEntity)



    @Query("update user SET userAddress= :address ,userage= :age WHERE userName=:name")
    suspend fun updateUser(name:String,address:String,age:Int)



    @Delete
    suspend fun deleteUser(user: UserEntity)







}