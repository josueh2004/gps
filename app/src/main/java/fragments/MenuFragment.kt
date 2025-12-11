package com.example.gps.fragments

import com.example.gps.adapters.MenuAdapter
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.gps.R
import com.example.gps.models.Models.MenuItem

class MenuFragment : Fragment() {
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_menu, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val recyclerView = view.findViewById<RecyclerView>(R.id.menu_recycler)
        recyclerView.layoutManager = GridLayoutManager(requireContext(), 2)

        val menuItems = listOf(
            MenuItem(1, "Hamburguesa", "Con queso y tomate", 8.99, R.drawable.ic_menu),
            MenuItem(2, "Pizza", "Pepperoni y queso", 12.99, R.drawable.ic_menu),
            MenuItem(3, "Tacos", "3 tacos al pastor", 7.99, R.drawable.ic_menu),
            MenuItem(4, "Ensalada", "Ensalada César", 6.99, R.drawable.ic_menu),
            MenuItem(5, "Pollo Frito", "Piezas crujientes", 9.99, R.drawable.ic_menu),
            MenuItem(6, "Sándwich", "Jamón y queso", 5.99, R.drawable.ic_menu)
        )

        val adapter = MenuAdapter(menuItems, requireContext())
        recyclerView.adapter = adapter
    }
}