package com.example.gps.fragments

import adapters.CarritoAdapter
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.gps.R
import com.example.gps.utils.CarritoManager


class CarritoFragment : Fragment() {
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_carrito, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val recyclerView = view.findViewById<RecyclerView>(R.id.carrito_recycler)
        recyclerView.layoutManager = LinearLayoutManager(requireContext())

        val txtTotal = view.findViewById<TextView>(R.id.txt_total)
        val etDireccion = view.findViewById<EditText>(R.id.et_direccion)
        val btnConfirmar = view.findViewById<Button>(R.id.btn_confirmar)

        recyclerView.adapter = CarritoAdapter(CarritoManager.obtenerCarrito().toMutableList())

        actualizarTotal(txtTotal)

        btnConfirmar.setOnClickListener {
            if (etDireccion.text.isEmpty()) {
                Toast.makeText(requireContext(), "Ingresa una dirección", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            CarritoManager.confirmarPedido(etDireccion.text.toString())
            Toast.makeText(requireContext(), "Pedido confirmado", Toast.LENGTH_SHORT).show()
            etDireccion.text.clear()
            recyclerView.adapter = CarritoAdapter(CarritoManager.obtenerCarrito().toMutableList())
            actualizarTotal(txtTotal)
        }
    }

    private fun actualizarTotal(txtTotal: TextView) {
        val total = CarritoManager.obtenerCarrito().sumOf { it.menuItem.precio * it.cantidad }
        txtTotal.text = "Total: $${"%.2f".format(total)}"
    }
}