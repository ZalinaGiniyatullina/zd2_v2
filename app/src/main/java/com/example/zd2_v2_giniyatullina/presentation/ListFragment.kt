package com.example.zd2_v2_giniyatullina.presentation

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.zd2_v2_giniyatullina.R
import com.example.zd2_v2_giniyatullina.data.AppDatabase
import com.example.zd2_v2_giniyatullina.data.Dish
import kotlinx.coroutines.launch

//Экран 4. Список блюд из ROOM

class ListFragment : Fragment(R.layout.fragment_list) {

    private lateinit var recycler: RecyclerView
    private lateinit var emptyText: TextView
    private lateinit var adapter: DishesAdapter

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        recycler = view.findViewById(R.id.recycler)
        emptyText = view.findViewById(R.id.emptyText)

        adapter = DishesAdapter { dish -> deleteDish(dish) }
        recycler.layoutManager = LinearLayoutManager(requireContext())
        recycler.adapter = adapter

        view.findViewById<Button>(R.id.addButton).setOnClickListener {
            (activity as MainActivity).openForm()
        }

        loadDishes()
    }

    private fun loadDishes() {
        viewLifecycleOwner.lifecycleScope.launch {
            val dishes = AppDatabase.get(requireContext()).dishDao().getAll()
            adapter.submit(dishes)
            emptyText.visibility = if (dishes.isEmpty()) View.VISIBLE else View.GONE
        }
    }

    private fun deleteDish(dish: Dish) {
        viewLifecycleOwner.lifecycleScope.launch {
            AppDatabase.get(requireContext()).dishDao().delete(dish)
            loadDishes()
        }
    }
}
