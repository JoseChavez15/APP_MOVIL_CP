package chavez.jose.carritodecompras

import android.content.Context
import android.content.Context.MODE_PRIVATE
import android.content.Intent
import android.content.SharedPreferences
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.CheckBox
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import org.json.JSONArray
import org.json.JSONObject

class CarritoProducto(
    var context: Context,
    var tvCantProductos: TextView,
    var btnVerCarro: Button,
    var listaProductos: ArrayList<Producto>,
    var carroCompras: ArrayList<Producto>
) : RecyclerView.Adapter<CarritoProducto.ViewHolder>() {

    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvNomProducto = itemView.findViewById(R.id.tvNomProducto) as TextView
        val tvDescripcion = itemView.findViewById(R.id.tvDescripcion) as TextView
        val cbCarro = itemView.findViewById(R.id.cbCarro) as CheckBox
        val tvPrecio = itemView.findViewById(R.id.tvPrecio) as TextView
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ViewHolder {
        val vista = LayoutInflater.from(parent.context).inflate(R.layout.item_rv_productos, parent, false)
        return ViewHolder(vista)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val producto = listaProductos[position]

        tvCantProductos.text = carroCompras.size.toString()

        holder.tvNomProducto.text = producto.nomProducto
        holder.tvDescripcion.text = producto.descripcion
        holder.tvPrecio.text = producto.precio.toString()

        carroCompras.forEach {
            if (it.idProducto == producto.idProducto) {
                holder.cbCarro.isChecked = true
            }
        }

        holder.cbCarro.setOnCheckedChangeListener { _, isChecked ->
            if (isChecked) {
                tvCantProductos.text = "${Integer.parseInt(tvCantProductos.text.toString().trim()) + 1}"
                carroCompras.add(listaProductos[position])
                guardarSharedPreferences()
            } else {
                tvCantProductos.text = "${Integer.parseInt(tvCantProductos.text.toString().trim()) - 1}"
                carroCompras.remove(listaProductos[position])
                guardarSharedPreferences()
            }
        }

        btnVerCarro.setOnClickListener {
            val intent = Intent(context, Compras::class.java)
            intent.putExtra("carro_compras", carroCompras)
            context.startActivity(intent)
        }
    }

    override fun getItemCount(): Int {
        return listaProductos.size
    }

    fun guardarSharedPreferences() {
        val sp: SharedPreferences = context.getSharedPreferences("carro_compras", MODE_PRIVATE)
        val editor = sp.edit()
        editor.clear().apply()

        val jsonArray = JSONArray()

        carroCompras.forEach { producto ->
            val jsonObject = JSONObject()
            jsonObject.put("idProducto", producto.idProducto)
            jsonObject.put("nomProducto", producto.nomProducto)
            jsonObject.put("descripcion", producto.descripcion)
            jsonObject.put("precio", producto.precio)
            jsonArray.put(jsonObject)
        }

        editor.putString("productos", jsonArray.toString())
        editor.apply()
    }
}
