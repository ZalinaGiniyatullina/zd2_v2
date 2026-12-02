package com.example.zd2_v2_giniyatullina.presentation

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import com.example.zd2_v2_giniyatullina.R
import com.example.zd2_v2_giniyatullina.data.AppDatabase
import com.example.zd2_v2_giniyatullina.data.Dish
import com.example.zd2_v2_giniyatullina.network.SpoonacularApi
import kotlinx.coroutines.launch

//Экран 3. Форма ввода данных
//Калории можно узнать через API, запись сохраняется в ROOM

class FormFragment : Fragment(R.layout.fragment_form) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        val nameInput = view.findViewById<EditText>(R.id.nameInput)
        val caloriesInput = view.findViewById<EditText>(R.id.caloriesInput)
        val nutrientsText = view.findViewById<TextView>(R.id.nutrientsText)
        val statusText = view.findViewById<TextView>(R.id.statusText)
        val errorText = view.findViewById<TextView>(R.id.errorText)
        val findButton = view.findViewById<Button>(R.id.findButton)

        findButton.setOnClickListener {
            val name = nameInput.text.toString().trim()
            if (name.isEmpty()) {
                errorText.text = getString(R.string.error_empty_name)
                errorText.visibility = View.VISIBLE
                return@setOnClickListener
            }

            errorText.visibility = View.GONE
            statusText.text = getString(R.string.api_loading)
            statusText.visibility = View.VISIBLE
            findButton.isEnabled = false

            SpoonacularApi.loadNutrition(
                context = requireContext(),
                title = name,
                onResult = { calories, nutrients ->
                    if (!isAdded) return@loadNutrition
                    caloriesInput.setText(calories)
                    nutrientsText.text = nutrients
                    nutrientsText.visibility = View.VISIBLE
                    statusText.visibility = View.GONE
                    findButton.isEnabled = true
                },
                onError = { message ->
                    if (!isAdded) return@loadNutrition
                    statusText.text = message
                    findButton.isEnabled = true
                }
            )
        }

        view.findViewById<Button>(R.id.saveButton).setOnClickListener {
            val name = nameInput.text.toString().trim()
            val calories = caloriesInput.text.toString().trim()
            val nutrients = nutrientsText.text.toString().trim()

            if (name.isEmpty()) {
                errorText.text = getString(R.string.error_empty_name)
                errorText.visibility = View.VISIBLE
            } else {
                viewLifecycleOwner.lifecycleScope.launch {
                    AppDatabase.get(requireContext()).dishDao()
                        .insert(Dish(name = name, calories = calories, nutrients = nutrients))
                    (activity as MainActivity).openList()
                }
            }
        }
    }
}
