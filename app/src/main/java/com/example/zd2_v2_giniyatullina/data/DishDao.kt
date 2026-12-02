package com.example.zd2_v2_giniyatullina.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query

//Запросы к таблице блюд

//интерфейс доступа к данным
@Dao
interface DishDao {

    @Query("SELECT * FROM dishes ORDER BY id DESC")
    suspend fun getAll(): List<Dish>

    //добавляет новые записи в базу данных
    @Insert
    suspend fun insert(dish: Dish)

    //удаляет
    @Delete
    suspend fun delete(dish: Dish)
}
