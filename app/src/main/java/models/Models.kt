package com.example.gps.models

class Models {

    data class MenuItem(
        val id: Int,
        val nombre: String,
        val descripcion: String,
        val precio: Double,
        val icono: Int
    )

    data class ItemPedido(
        val menuItem: MenuItem,
        var cantidad: Int
    )

    data class Pedido(
        val id: Int,
        val items: List<ItemPedido>,
        val total: Double,
        val estado: String,
        val direccion: String,
        val latitud: Double,
        val longitud: Double
    )
}