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
import com.tuapp.controlvehiculos.data.entities.Servicio

class ServicioAdapter(
    private val onEditar: (Servicio) -> Unit,
    private val onEliminar: (Servicio) -> Unit
) : ListAdapter<Servicio, ServicioAdapter.ServicioViewHolder>(DIFF_CALLBACK) {

    companion object {
        val DIFF_CALLBACK = object : DiffUtil.ItemCallback<Servicio>() {
            override fun areItemsTheSame(a: Servicio, b: Servicio) = a.id == b.id
            override fun areContentsTheSame(a: Servicio, b: Servicio) = a == b
        }
    }

    inner class ServicioViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tvTipo: TextView = view.findViewById(R.id.tvTipoServicio)
        val tvDescripcion: TextView = view.findViewById(R.id.tvDescripcion)
        val tvFecha: TextView = view.findViewById(R.id.tvFecha)
        val tvCosto: TextView = view.findViewById(R.id.tvCosto)
        val tvMecanico: TextView = view.findViewById(R.id.tvMecanico)
        val btnEditar: ImageButton = view.findViewById(R.id.btnEditarServicio)
        val btnEliminar: ImageButton = view.findViewById(R.id.btnEliminarServicio)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ServicioViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_servicio, parent, false)
        return ServicioViewHolder(view)
    }

    override fun onBindViewHolder(holder: ServicioViewHolder, position: Int) {
        val s = getItem(position)
        holder.tvTipo.text = s.tipoServicio
        holder.tvDescripcion.text = s.descripcion
        holder.tvFecha.text = "📅 ${s.fecha}"
        holder.tvCosto.text = "💰 $${String.format("%.2f", s.costo)}"
        holder.tvMecanico.text = "🔧 ${s.mecanico}"
        holder.btnEditar.setOnClickListener { onEditar(s) }
        holder.btnEliminar.setOnClickListener { onEliminar(s) }
    }
}
