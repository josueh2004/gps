package adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.gps.R
import com.example.gps.models.Models


class CarritoAdapter(private val items: MutableList<Models.ItemPedido>) :
    RecyclerView.Adapter<CarritoAdapter.CarritoViewHolder>() {

    inner class CarritoViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val icono: ImageView = itemView.findViewById(R.id.carrito_icono)
        val nombre: TextView = itemView.findViewById(R.id.carrito_nombre)
        val precio: TextView = itemView.findViewById(R.id.carrito_precio)
        val cantidad: TextView = itemView.findViewById(R.id.carrito_cantidad)
        val btnMenos: Button = itemView.findViewById(R.id.btn_menos)
        val btnMas: Button = itemView.findViewById(R.id.btn_mas)

        fun bind(itemPedido: Models.ItemPedido, position: Int) {
            val menuItem = itemPedido.menuItem

            nombre.text = menuItem.nombre
            precio.text = "$${menuItem.precio}"
            icono.setImageResource(menuItem.icono)
            cantidad.text = itemPedido.cantidad.toString()

            btnMenos.setOnClickListener {
                if (itemPedido.cantidad > 1) {
                    itemPedido.cantidad--
                    cantidad.text = itemPedido.cantidad.toString()
                    notifyItemChanged(position)
                } else {
                    items.removeAt(position)
                    notifyItemRemoved(position)
                }
            }

            btnMas.setOnClickListener {
                itemPedido.cantidad++
                cantidad.text = itemPedido.cantidad.toString()
                notifyItemChanged(position)
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CarritoViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_carrito, parent, false)
        return CarritoViewHolder(view)
    }

    override fun onBindViewHolder(holder: CarritoViewHolder, position: Int) {
        holder.bind(items[position], position)
    }

    override fun getItemCount() = items.size
}