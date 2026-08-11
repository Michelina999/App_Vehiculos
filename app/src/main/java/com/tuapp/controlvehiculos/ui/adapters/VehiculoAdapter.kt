package com.tuapp.controlvehiculos.ui.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import android.widget.TextView
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.tuapp.controlvehiculos.R
import com.tuapp.controlvehiculos.data.entities.Vehiculo

class VehiculoAdapter(
    private val onEditar: (Vehiculo) -> Unit,
    private val onEliminar: (Vehiculo) -> Unit,
    private val onVerServicios: (Vehiculo) -> Unit
) : ListAdapter<Vehiculo, VehiculoAdapter.VehiculoViewHolder>(DIFF_CALLBACK) {

    companion object {
        val DIFF_CALLBACK = object : DiffUtil.ItemCallback<Vehiculo>() {
            override fun areItemsTheSame(a: Vehiculo, b: Vehiculo) = a.id == b.id
            override fun areContentsTheSame(a: Vehiculo, b: Vehiculo) = a == b
        }
    }

    inner class VehiculoViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tvMarcaModelo: TextView = view.findViewById(R.id.tvMarcaModelo)
        val tvPlaca: TextView = view.findViewById(R.id.tvPlaca)
        val tvAnio: TextView = view.findViewById(R.id.tvAnio)
        val tvColor: TextView = view.findViewById(R.id.tvColor)
        val tvPropietario: TextView = view.findViewById(R.id.tvPropietario)
        val btnEditar: ImageButton = view.findViewById(R.id.btnEditar)
        val btnEliminar: ImageButton = view.findViewById(R.id.btnEliminar)
        val btnServicios: ImageButton = view.findViewById(R.id.btnServicios)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VehiculoViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_vehiculo, parent, false)
        return VehiculoViewHolder(view)
    }

    override fun onBindViewHolder(holder: VehiculoViewHolder, position: Int) {
        val v = getItem(position)
        holder.tvMarcaModelo.text = "${v.marca} ${v.modelo}"
        holder.tvPlaca.text = "🚗 ${v.placa}"
        holder.tvAnio.text = "📅 ${v.anio}"
        holder.tvColor.text = "🎨 ${v.color}"
        holder.tvPropietario.text = "👤 ${v.propietario}"
        holder.btnEditar.setOnClickListener { onEditar(v) }
        holder.btnEliminar.setOnClickListener { onEliminar(v) }
        holder.btnServicios.setOnClickListener { onVerServicios(v) }
    }
}
