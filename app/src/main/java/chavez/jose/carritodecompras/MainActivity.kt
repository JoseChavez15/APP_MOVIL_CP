package chavez.jose.carritodecompras

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import android.widget.TextView
import android.widget.Button
import org.json.JSONArray

class MainActivity : AppCompatActivity() {

    private lateinit var rvListaProductos: RecyclerView
    private lateinit var tvCantProductos: TextView
    private lateinit var btnVerCarro: Button
    private lateinit var adapter: CarritoProducto

    var listaProductos = ArrayList<Producto>()
    var carroCompras = ArrayList<Producto>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        rvListaProductos = findViewById(R.id.rvListaProductos)
        tvCantProductos = findViewById(R.id.tvCantProductos)
        btnVerCarro = findViewById(R.id.btnVerCarro)

        agregarProductos()
        setupRecyclerView()
        leerSharedPreferences()
    }

    fun setupRecyclerView() {
        rvListaProductos.layoutManager = LinearLayoutManager(this)
        adapter = CarritoProducto(this, tvCantProductos, btnVerCarro, listaProductos, carroCompras)
        rvListaProductos.adapter = adapter
    }

    fun agregarProductos() {
        listaProductos.add(Producto("1", "Producto 1", "Descripcion del Producto 1", 50.0))
        listaProductos.add(Producto("2", "Producto 2", "Descripcion del Producto 2", 80.0))
        listaProductos.add(Producto("3", "Producto 3", "Descripcion del Producto 3", 40.0))
        listaProductos.add(Producto("4", "Producto 4", "Descripcion del Producto 4", 20.0))
        listaProductos.add(Producto("5", "Producto 5", "Descripcion del Producto 5", 56.0))
    }

    fun leerSharedPreferences() {
        val sp = this.getSharedPreferences("carro_compras", MODE_PRIVATE)
        val jsonString = sp.getString("productos", "")
        if (!jsonString.isNullOrEmpty()) {
            val jsonArray = JSONArray(jsonString)
            for (i in 0 until jsonArray.length()) {
                val jsonObject = jsonArray.getJSONObject(i)
                carroCompras.add(
                    Producto(
                        jsonObject.getString("idProducto"),
                        jsonObject.getString("nomProducto"),
                        jsonObject.getString("descripcion"),
                        jsonObject.getDouble("precio")
                    )
                )
            }
        }
    }
}
