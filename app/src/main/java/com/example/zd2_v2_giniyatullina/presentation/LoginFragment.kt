package com.example.zd2_v2_giniyatullina.presentation

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.fragment.app.Fragment
import com.example.zd2_v2_giniyatullina.R
import com.example.zd2_v2_giniyatullina.data.UserPrefs

//Экран 1. Приветствие и авторизация
//Проверяет поля на пустоту и сохраняет пользователя в SharedPreferences (JSON)

class LoginFragment : Fragment(R.layout.fragment_login) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        val nameInput = view.findViewById<EditText>(R.id.nameInput)
        val passwordInput = view.findViewById<EditText>(R.id.passwordInput)
        val errorText = view.findViewById<TextView>(R.id.errorText)

        // Подставляем ранее сохранённые данные пользователя.
        val saved = UserPrefs.load(requireContext())
        nameInput.setText(saved?.optString("name", ""))
        passwordInput.setText(saved?.optString("password", ""))

        view.findViewById<Button>(R.id.loginButton).setOnClickListener {
            val name = nameInput.text.toString().trim()
            val password = passwordInput.text.toString().trim()

            if (name.isEmpty() || password.isEmpty()) {
                // Проверка ввода на пустоту
                errorText.text = getString(R.string.error_empty_fields)
                errorText.visibility = View.VISIBLE
            } else {
                UserPrefs.save(requireContext(), name, password)
                (activity as MainActivity).openMenu()
            }
        }
    }
}
