package com.tuapp.controlvehiculos.ui.activities

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.SearchView
import androidx.recyclerview.widget.LinearLayoutManager
import com.tuapp.controlvehiculos.R
import com.tuapp.controlvehiculos.data.entities.Vehiculo
import com.tuapp.controlvehiculos.databinding.ActivityMainBinding
import com.tuapp.controlvehiculos.ui.adapters.VehiculoAdapter
import com.tuapp.controlvehiculos.viewmodel.VehiculoViewModel

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private val viewModel: VehiculoViewModel by viewModels()
    private lateinit var adapter: VehiculoAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setSupportActionBar(binding.toolbar)
        supportActionBar?.title = "🚗 Control de Vehículos"

        setupRecyclerView()
        setupFab()
        setupSearch()
        observeData()
    }

    private fun setupRecyclerView() {
        adapter = VehiculoAdapter(
            onEditar = { vehiculo -> abrirFormulario(vehiculo) },
            onEliminar = { vehiculo -> confirmarEliminacion(vehiculo) },
            onVerServicios = { vehiculo -> abrirServicios(vehiculo) }
        )
        binding.recyclerVehiculos.layoutManager = LinearLayoutManager(this)
        binding.recyclerVehiculos.adapter = adapter
    }

    private fun setupFab() {
        binding.fabAgregar.setOnClickListener {
            abrirFormulario(null)
        }
    }

    private fun setupSearch() {
        binding.searchView.setOnQueryTextListener(object : SearchView.OnQueryTextListener {
            override fun onQueryTextSubmit(query: String?): Boolean = false
            override fun onQueryTextChange(newText: String?): Boolean {
                if (newText.isNullOrBlank()) {
                    observeData()
                } else {
                    viewModel.buscar(newText).observe(this@MainActivity) { adapter.submitList(it) }
                }
                return true
            }
        })
    }

    private fun observeData() {
        viewModel.vehiculos.observe(this) { lista ->
            adapter.submitList(lista)
            binding.tvEmpty.visibility = if (lista.isEmpty())
                android.view.View.VISIBLE else android.view.View.GONE
        }
    }

    private fun abrirFormulario(vehiculo: Vehiculo?) {
        val intent = Intent(this, VehiculoFormActivity::class.java)
        vehiculo?.let { intent.putExtra("vehiculo_id", it.id) }
        startActivity(intent)
    }

    private fun abrirServicios(vehiculo: Vehiculo) {
        val intent = Intent(this, ServiciosActivity::class.java)
        intent.putExtra("vehiculo_id", vehiculo.id)
        intent.putExtra("vehiculo_nombre", "${vehiculo.marca} ${vehiculo.modelo} - ${vehiculo.placa}")
        startActivity(intent)
    }

    private fun confirmarEliminacion(vehiculo: Vehiculo) {
        AlertDialog.Builder(this)
            .setTitle("⚠️ Confirmar eliminación")
            .setMessage("¿Deseas eliminar el vehículo ${vehiculo.marca} ${vehiculo.modelo} (${vehiculo.placa})?\n\nTambién se eliminarán todos sus servicios.")
            .setPositiveButton("Eliminar") { _, _ ->
                viewModel.eliminar(vehiculo)
                Toast.makeText(this, "Vehículo eliminado", Toast.LENGTH_SHORT).show()
            }
            .setNegativeButton("Cancelar", null)
            .setIcon(R.drawable.ic_delete)
            .show()
    }
}
