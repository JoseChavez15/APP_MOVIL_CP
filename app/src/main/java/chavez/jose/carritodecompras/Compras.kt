package chavez.jose.carritodecompras

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import android.widget.TextView

class Compras : AppCompatActivity() {

    private lateinit var rvListaCarro: RecyclerView
    private lateinit var tvTotal: TextView
    private lateinit var adapter: CarritoCompras

    var carroCompras = ArrayList<Producto>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.carrito_compras)

        rvListaCarro = findViewById(R.id.rvListaCarro)
        tvTotal = findViewById(R.id.tvTotal)

        carroCompras = intent.getSerializableExtra("carro_compras") as ArrayList<Producto>

        setupRecyclerView()
    }

    fun setupRecyclerView() {
        rvListaCarro.layoutManager = LinearLayoutManager(this)
        adapter = CarritoCompras(tvTotal, carroCompras)
        rvListaCarro.adapter = adapter
    }
}

