package com.example.zd2_v2_giniyatullina.presentation

import android.os.Bundle
import androidx.activity.OnBackPressedCallback
import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentActivity
import androidx.fragment.app.commit
import com.example.zd2_v2_giniyatullina.R

class MainActivity : FragmentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        if (savedInstanceState == null) {
            openLogin()
        }

        // Кнопка "Назад": с формы и списка возвращаемся в меню.
        onBackPressedDispatcher.addCallback(this, object : OnBackPressedCallback(true) {
            override fun handleOnBackPressed() {
                val current = supportFragmentManager.findFragmentById(R.id.container)
                if (current is FormFragment || current is ListFragment) {
                    openMenu()
                } else {
                    finish()
                }
            }
        })
    }

    fun openLogin() = show(LoginFragment())

    fun openMenu() = show(MenuFragment())

    fun openForm() = show(FormFragment())

    fun openList() = show(ListFragment())

    private fun show(fragment: Fragment) {
        supportFragmentManager.commit {
            replace(R.id.container, fragment)
        }
    }
}
