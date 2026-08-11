package com.tuapp.controlvehiculos.repository

import com.tuapp.controlvehiculos.data.dao.VehiculoDao
import com.tuapp.controlvehiculos.data.entities.Vehiculo
import com.tuapp.controlvehiculos.data.entities.VehiculoConServicios
import kotlinx.coroutines.flow.Flow

class VehiculoRepository(private val dao: VehiculoDao) {

    val todos: Flow<List<Vehiculo>> = dao.obtenerTodos()

    suspend fun insertar(vehiculo: Vehiculo): Long = dao.insertar(vehiculo)

    suspend fun actualizar(vehiculo: Vehiculo) = dao.actualizar(vehiculo)

    suspend fun eliminar(vehiculo: Vehiculo) = dao.eliminar(vehiculo)

    suspend fun obtenerPorId(id: Int): Vehiculo? = dao.obtenerPorId(id)

    suspend fun obtenerConServicios(id: Int): VehiculoConServicios? = dao.obtenerConServicios(id)

    fun buscar(query: String): Flow<List<Vehiculo>> = dao.buscar(query)
}
