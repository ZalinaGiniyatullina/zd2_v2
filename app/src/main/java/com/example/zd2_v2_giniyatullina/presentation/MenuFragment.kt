package com.example.zd2_v2_giniyatullina.presentation

import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.fragment.app.Fragment
import com.example.zd2_v2_giniyatullina.R
import com.example.zd2_v2_giniyatullina.data.UserPrefs

//Экран 2. Меню со значками

class MenuFragment : Fragment(R.layout.fragment_menu) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        val name = UserPrefs.getName(requireContext())
        view.findViewById<TextView>(R.id.userName).text = getString(R.string.menu_hello, name)

        view.findViewById<View>(R.id.menuAdd).setOnClickListener {
            (activity as MainActivity).openForm()
        }

        view.findViewById<View>(R.id.menuList).setOnClickListener {
            (activity as MainActivity).openList()
        }

        view.findViewById<View>(R.id.menuExit).setOnClickListener {
            UserPrefs.clear(requireContext())
            (activity as MainActivity).openLogin()
        }
    }
}
