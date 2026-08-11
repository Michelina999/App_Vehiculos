package com.tuapp.controlvehiculos.ui.activities

import android.app.DatePickerDialog
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.tuapp.controlvehiculos.data.entities.Servicio
import com.tuapp.controlvehiculos.databinding.ActivityServicioFormBinding
import com.tuapp.controlvehiculos.viewmodel.ServicioViewModel
import kotlinx.coroutines.launch
import java.util.Calendar

class ServicioFormActivity : AppCompatActivity() {

    private lateinit var binding: ActivityServicioFormBinding
    private val viewModel: ServicioViewModel by viewModels()
    private var vehiculoId: Int = -1
    private var servicioId: Int = -1
    private var servicioActual: Servicio? = null

    private val tiposServicio = listOf(
        "Cambio de aceite", "Afinación", "Frenos", "Suspensión",
        "Transmisión", "Motor", "Eléctrico", "Aire acondicionado",
        "Llantas", "Carrocería", "Revisión general", "Otro"
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityServicioFormBinding.inflate(layoutInflater)
        setContentView(binding.root)

        vehiculoId = intent.getIntExtra("vehiculo_id", -1)
        servicioId = intent.getIntExtra("servicio_id", -1)
        val esEdicion = servicioId != -1

        setSupportActionBar(binding.toolbar)
        supportActionBar?.title = if (esEdicion) "✏️ Editar Servicio" else "➕ Nuevo Servicio"
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        // Spinner de tipos de servicio
        val spinnerAdapter = ArrayAdapter(this, android.R.layout.simple_dropdown_item_1line, tiposServicio)
        binding.actvTipoServicio.setAdapter(spinnerAdapter)

        // DatePicker
        binding.etFecha.setOnClickListener { mostrarDatePicker() }
        binding.tilFecha.setEndIconOnClickListener { mostrarDatePicker() }

        if (esEdicion) cargarDatos()

        binding.btnGuardar.setOnClickListener { guardar() }
        binding.btnLimpiar.setOnClickListener { limpiarFormulario() }
    }

    private fun mostrarDatePicker() {
        val cal = Calendar.getInstance()
        DatePickerDialog(this, { _, y, m, d ->
            binding.etFecha.setText("$d/${m + 1}/$y")
        }, cal.get(Calendar.YEAR), cal.get(Calendar.MONTH), cal.get(Calendar.DAY_OF_MONTH)).show()
    }

    private fun cargarDatos() {
        lifecycleScope.launch {
            servicioActual = viewModel.obtenerPorId(servicioId)
            servicioActual?.let { s ->
                binding.actvTipoServicio.setText(s.tipoServicio, false)
                binding.etDescripcion.setText(s.descripcion)
                binding.etFecha.setText(s.fecha)
                binding.etCosto.setText(s.costo.toString())
                binding.etMecanico.setText(s.mecanico)
            }
        }
    }

    private fun guardar() {
        val tipo = binding.actvTipoServicio.text.toString().trim()
        val descripcion = binding.etDescripcion.text.toString().trim()
        val fecha = binding.etFecha.text.toString().trim()
        val costoStr = binding.etCosto.text.toString().trim()
        val mecanico = binding.etMecanico.text.toString().trim()

        if (tipo.isEmpty()) { binding.tilTipoServicio.error = "Selecciona el tipo"; return }
        else binding.tilTipoServicio.error = null

        if (descripcion.isEmpty()) { binding.tilDescripcion.error = "Ingresa una descripción"; return }
        else binding.tilDescripcion.error = null

        if (fecha.isEmpty()) { binding.tilFecha.error = "Selecciona la fecha"; return }
        else binding.tilFecha.error = null

        val costo = costoStr.toDoubleOrNull()
        if (costoStr.isEmpty() || costo == null || costo < 0) {
            binding.tilCosto.error = "Ingresa un costo válido"; return
        } else binding.tilCosto.error = null

        if (mecanico.isEmpty()) { binding.tilMecanico.error = "Ingresa el mecánico"; return }
        else binding.tilMecanico.error = null

        val servicio = Servicio(
            id = servicioActual?.id ?: 0,
            vehiculoId = vehiculoId,
            tipoServicio = tipo,
            descripcion = descripcion,
            fecha = fecha,
            costo = costo,
            mecanico = mecanico
        )

        if (servicioActual == null) {
            viewModel.insertar(servicio)
            Toast.makeText(this, "✅ Servicio registrado", Toast.LENGTH_SHORT).show()
        } else {
            viewModel.actualizar(servicio)
            Toast.makeText(this, "✅ Servicio actualizado", Toast.LENGTH_SHORT).show()
        }
        finish()
    }

    private fun limpiarFormulario() {
        binding.actvTipoServicio.text?.clear()
        binding.etDescripcion.text?.clear()
        binding.etFecha.text?.clear()
        binding.etCosto.text?.clear()
        binding.etMecanico.text?.clear()
        listOf(binding.tilTipoServicio, binding.tilDescripcion, binding.tilFecha,
            binding.tilCosto, binding.tilMecanico).forEach { it.error = null }
    }

    override fun onSupportNavigateUp(): Boolean { finish(); return true }
}
