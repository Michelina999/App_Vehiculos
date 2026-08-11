package com.tuapp.controlvehiculos.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.asLiveData
import androidx.lifecycle.viewModelScope
import com.tuapp.controlvehiculos.data.database.AppDatabase
import com.tuapp.controlvehiculos.data.entities.Vehiculo
import com.tuapp.controlvehiculos.data.entities.VehiculoConServicios
import com.tuapp.controlvehiculos.repository.VehiculoRepository
import kotlinx.coroutines.launch

class VehiculoViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: VehiculoRepository
    val vehiculos = repository.todos.asLiveData()

    init {
        val dao = AppDatabase.getDatabase(application).vehiculoDao()
        repository = VehiculoRepository(dao)
    }

    fun insertar(vehiculo: Vehiculo) = viewModelScope.launch {
        repository.insertar(vehiculo)
    }

    fun actualizar(vehiculo: Vehiculo) = viewModelScope.launch {
        repository.actualizar(vehiculo)
    }

    fun eliminar(vehiculo: Vehiculo) = viewModelScope.launch {
        repository.eliminar(vehiculo)
    }

    suspend fun obtenerPorId(id: Int): Vehiculo? = repository.obtenerPorId(id)

    suspend fun obtenerConServicios(id: Int): VehiculoConServicios? = repository.obtenerConServicios(id)

    fun buscar(query: String) = repository.buscar(query).asLiveData()
}
