package com.tuapp.controlvehiculos.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.asLiveData
import androidx.lifecycle.viewModelScope
import com.tuapp.controlvehiculos.data.database.AppDatabase
import com.tuapp.controlvehiculos.data.entities.Servicio
import com.tuapp.controlvehiculos.repository.ServicioRepository
import kotlinx.coroutines.launch

class ServicioViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: ServicioRepository

    init {
        val dao = AppDatabase.getDatabase(application).servicioDao()
        repository = ServicioRepository(dao)
    }

    fun obtenerPorVehiculo(vehiculoId: Int) = repository.obtenerPorVehiculo(vehiculoId).asLiveData()

    fun insertar(servicio: Servicio) = viewModelScope.launch {
        repository.insertar(servicio)
    }

    fun actualizar(servicio: Servicio) = viewModelScope.launch {
        repository.actualizar(servicio)
    }

    fun eliminar(servicio: Servicio) = viewModelScope.launch {
        repository.eliminar(servicio)
    }

    suspend fun obtenerPorId(id: Int): Servicio? = repository.obtenerPorId(id)

    suspend fun costoTotal(vehiculoId: Int): Double = repository.costoTotal(vehiculoId)
}
