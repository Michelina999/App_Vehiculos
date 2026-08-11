package com.tuapp.controlvehiculos.ui.activities

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.tuapp.controlvehiculos.data.entities.Servicio
import com.tuapp.controlvehiculos.databinding.ActivityServiciosBinding
import com.tuapp.controlvehiculos.ui.adapters.ServicioAdapter
import com.tuapp.controlvehiculos.viewmodel.ServicioViewModel
import kotlinx.coroutines.launch

class ServiciosActivity : AppCompatActivity() {

    private lateinit var binding: ActivityServiciosBinding
    private val viewModel: ServicioViewModel by viewModels()
    private lateinit var adapter: ServicioAdapter
    private var vehiculoId: Int = -1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityServiciosBinding.inflate(layoutInflater)
        setContentView(binding.root)

        vehiculoId = intent.getIntExtra("vehiculo_id", -1)
        val vehiculoNombre = intent.getStringExtra("vehiculo_nombre") ?: "Vehículo"

        setSupportActionBar(binding.toolbar)
        supportActionBar?.title = "🔧 Servicios"
        supportActionBar?.subtitle = vehiculoNombre
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        setupRecyclerView()
        observeData()

        binding.fabAgregarServicio.setOnClickListener {
            abrirFormulario(null)
        }
    }

    private fun setupRecyclerView() {
        adapter = ServicioAdapter(
            onEditar = { servicio -> abrirFormulario(servicio) },
            onEliminar = { servicio -> confirmarEliminacion(servicio) }
        )
        binding.recyclerServicios.layoutManager = LinearLayoutManager(this)
        binding.recyclerServicios.adapter = adapter
    }

    private fun observeData() {
        viewModel.obtenerPorVehiculo(vehiculoId).observe(this) { lista ->
            adapter.submitList(lista)
            binding.tvEmptyServicios.visibility = if (lista.isEmpty())
                android.view.View.VISIBLE else android.view.View.GONE

            // Actualizar costo total
            lifecycleScope.launch {
                val total = viewModel.costoTotal(vehiculoId)
                binding.tvCostoTotal.text = "💰 Costo total: $${String.format("%.2f", total)}"
            }
        }
    }

    private fun abrirFormulario(servicio: Servicio?) {
        val intent = Intent(this, ServicioFormActivity::class.java)
        intent.putExtra("vehiculo_id", vehiculoId)
        servicio?.let { intent.putExtra("servicio_id", it.id) }
        startActivity(intent)
    }

    private fun confirmarEliminacion(servicio: Servicio) {
        AlertDialog.Builder(this)
            .setTitle("⚠️ Confirmar eliminación")
            .setMessage("¿Deseas eliminar el servicio \"${servicio.tipoServicio}\" del ${servicio.fecha}?")
            .setPositiveButton("Eliminar") { _, _ ->
                viewModel.eliminar(servicio)
                Toast.makeText(this, "Servicio eliminado", Toast.LENGTH_SHORT).show()
            }
            .setNegativeButton("Cancelar", null)
            .show()
    }

    override fun onSupportNavigateUp(): Boolean { finish(); return true }
}
