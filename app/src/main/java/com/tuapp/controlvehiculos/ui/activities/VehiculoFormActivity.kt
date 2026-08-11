package com.tuapp.controlvehiculos.ui.activities

import android.os.Bundle
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.tuapp.controlvehiculos.data.entities.Vehiculo
import com.tuapp.controlvehiculos.databinding.ActivityVehiculoFormBinding
import com.tuapp.controlvehiculos.viewmodel.VehiculoViewModel
import kotlinx.coroutines.launch

class VehiculoFormActivity : AppCompatActivity() {

    private lateinit var binding: ActivityVehiculoFormBinding
    private val viewModel: VehiculoViewModel by viewModels()
    private var vehiculoId: Int = -1
    private var vehiculoActual: Vehiculo? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityVehiculoFormBinding.inflate(layoutInflater)
        setContentView(binding.root)

        vehiculoId = intent.getIntExtra("vehiculo_id", -1)
        val esEdicion = vehiculoId != -1

        setSupportActionBar(binding.toolbar)
        supportActionBar?.title = if (esEdicion) "✏️ Editar Vehículo" else "➕ Nuevo Vehículo"
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        if (esEdicion) cargarDatos()

        binding.btnGuardar.setOnClickListener { guardar() }
        binding.btnLimpiar.setOnClickListener { limpiarFormulario() }
    }

    private fun cargarDatos() {
        lifecycleScope.launch {
            vehiculoActual = viewModel.obtenerPorId(vehiculoId)
            vehiculoActual?.let { v ->
                binding.etMarca.setText(v.marca)
                binding.etModelo.setText(v.modelo)
                binding.etAnio.setText(v.anio.toString())
                binding.etPlaca.setText(v.placa)
                binding.etColor.setText(v.color)
                binding.etPropietario.setText(v.propietario)
            }
        }
    }

    private fun guardar() {
        val marca = binding.etMarca.text.toString().trim()
        val modelo = binding.etModelo.text.toString().trim()
        val anioStr = binding.etAnio.text.toString().trim()
        val placa = binding.etPlaca.text.toString().trim()
        val color = binding.etColor.text.toString().trim()
        val propietario = binding.etPropietario.text.toString().trim()

        // Validaciones
        if (marca.isEmpty()) { binding.tilMarca.error = "Ingresa la marca"; return }
        else binding.tilMarca.error = null

        if (modelo.isEmpty()) { binding.tilModelo.error = "Ingresa el modelo"; return }
        else binding.tilModelo.error = null

        if (anioStr.isEmpty()) { binding.tilAnio.error = "Ingresa el año"; return }
        else binding.tilAnio.error = null

        val anio = anioStr.toIntOrNull()
        if (anio == null || anio < 1900 || anio > 2100) {
            binding.tilAnio.error = "Año inválido"; return
        } else binding.tilAnio.error = null

        if (placa.isEmpty()) { binding.tilPlaca.error = "Ingresa la placa"; return }
        else binding.tilPlaca.error = null

        if (color.isEmpty()) { binding.tilColor.error = "Ingresa el color"; return }
        else binding.tilColor.error = null

        if (propietario.isEmpty()) { binding.tilPropietario.error = "Ingresa el propietario"; return }
        else binding.tilPropietario.error = null

        val vehiculo = Vehiculo(
            id = vehiculoActual?.id ?: 0,
            marca = marca,
            modelo = modelo,
            anio = anio,
            placa = placa.uppercase(),
            color = color,
            propietario = propietario
        )

        if (vehiculoActual == null) {
            viewModel.insertar(vehiculo)
            Toast.makeText(this, "✅ Vehículo guardado", Toast.LENGTH_SHORT).show()
        } else {
            viewModel.actualizar(vehiculo)
            Toast.makeText(this, "✅ Vehículo actualizado", Toast.LENGTH_SHORT).show()
        }
        finish()
    }

    private fun limpiarFormulario() {
        binding.etMarca.text?.clear()
        binding.etModelo.text?.clear()
        binding.etAnio.text?.clear()
        binding.etPlaca.text?.clear()
        binding.etColor.text?.clear()
        binding.etPropietario.text?.clear()
        binding.tilMarca.error = null
        binding.tilModelo.error = null
        binding.tilAnio.error = null
        binding.tilPlaca.error = null
        binding.tilColor.error = null
        binding.tilPropietario.error = null
    }

    override fun onSupportNavigateUp(): Boolean { finish(); return true }
}
