package com.example.zd2_v2_giniyatullina.presentation

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.zd2_v2_giniyatullina.R
import com.example.zd2_v2_giniyatullina.data.Dish

//Адаптер для списка блюд

class DishesAdapter(private val onDelete: (Dish) -> Unit) :
    RecyclerView.Adapter<DishesAdapter.DishViewHolder>() {

    private val items = mutableListOf<Dish>()

    fun submit(dishes: List<Dish>) {
        items.clear()
        items.addAll(dishes)
        notifyDataSetChanged()
    }

    override fun getItemCount(): Int = items.size

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): DishViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_dish, parent, false)
        return DishViewHolder(view)
    }

    override fun onBindViewHolder(holder: DishViewHolder, position: Int) {
        val dish = items[position]
        val context = holder.itemView.context

        holder.name.text = dish.name
        holder.calories.text = if (dish.calories.isEmpty()) {
            context.getString(R.string.calories_unknown)
        } else {
            context.getString(R.string.calories_format, dish.calories)
        }
        holder.nutrients.text = dish.nutrients
        holder.nutrients.visibility = if (dish.nutrients.isEmpty()) View.GONE else View.VISIBLE
        holder.delete.setOnClickListener { onDelete(dish) }
    }

    class DishViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val name: TextView = view.findViewById(R.id.dishName)
        val calories: TextView = view.findViewById(R.id.dishCalories)
        val nutrients: TextView = view.findViewById(R.id.dishNutrients)
        val delete: Button = view.findViewById(R.id.deleteButton)
    }
}
