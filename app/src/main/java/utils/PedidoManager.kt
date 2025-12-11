package utils

import com.example.gps.models.Models


object PedidoManager {
    private val pedidos = mutableListOf<Models.Pedido>()

    fun agregarPedido(pedido: Models.Pedido) {
        pedidos.add(pedido)
    }

    fun obtenerUltimoPedido() = pedidos.lastOrNull()

    fun obtenerTodos() = pedidos
}