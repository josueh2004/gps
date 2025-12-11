package com.example.gps.utils


import com.example.gps.models.Models

import utils.PedidoManager
import kotlin.random.Random


object CarritoManager {
    private val carrito = mutableListOf<Models.ItemPedido>()

    fun agregarAlCarrito(item: Models.MenuItem) {
        val itemExistente = carrito.find { it.menuItem.id == item.id }
        if (itemExistente != null) {
            itemExistente.cantidad++
        } else {
            carrito.add(Models.ItemPedido(item, 1))
        }
    }

    fun obtenerCarrito() = carrito

    fun confirmarPedido(direccion: String) {
        val total = carrito.sumOf { it.menuItem.precio * it.cantidad }
        val pedido = Models.Pedido(
            id = Random.nextInt(),
            items = carrito.toList(),
            total = total,
            estado = "En preparación",
            direccion = direccion,
            latitud = 19.4326 + Random.nextDouble(-0.1, 0.1),
            longitud = -99.1332 + Random.nextDouble(-0.1, 0.1)
        )
        PedidoManager.agregarPedido(pedido)
        carrito.clear()
    }
}