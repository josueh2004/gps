package com.example.gps.adapters

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.recyclerview.widget.RecyclerView
import com.example.gps.R
import com.example.gps.models.Models.MenuItem
import com.example.gps.utils.CarritoManager

class MenuAdapter(
    private val items: List<MenuItem>,
    private val context: Context
) : RecyclerView.Adapter<MenuAdapter.MenuViewHolder>() {

    inner class MenuViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val nombre: TextView = itemView.findViewById(R.id.item_nombre)
        val descripcion: TextView = itemView.findViewById(R.id.item_descripcion)
        val precio: TextView = itemView.findViewById(R.id.item_precio)
        val icono: ImageView = itemView.findViewById(R.id.item_icono)
        val btnAgregar: Button = itemView.findViewById(R.id.btn_agregar)

        fun bind(item: MenuItem) {
            nombre.text = item.nombre
            descripcion.text = item.descripcion
            precio.text = "$${item.precio}"
            icono.setImageResource(item.icono)

            btnAgregar.setOnClickListener {
                CarritoManager.agregarAlCarrito(item)
                Toast.makeText(context, "${item.nombre} agregado al carrito", Toast.LENGTH_SHORT).show()
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MenuViewHolder {
        val view = LayoutInflater.from(context).inflate(R.layout.item_menu, parent, false)
        return MenuViewHolder(view)
    }

    override fun onBindViewHolder(holder: MenuViewHolder, position: Int) {
        holder.bind(items[position])
    }

    override fun getItemCount() = items.size
}