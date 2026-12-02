package com.example.zd2_v2_giniyatullina.data

import androidx.room.Entity
import androidx.room.PrimaryKey

//Блюдо, которое хранится в базе данных ROOM

@Entity(tableName = "dishes")
data class Dish(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val name: String,
    val calories: String,
    val nutrients: String
)
