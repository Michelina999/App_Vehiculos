package com.tuapp.controlvehiculos.repository

import com.tuapp.controlvehiculos.data.dao.ServicioDao
import com.tuapp.controlvehiculos.data.entities.Servicio
import kotlinx.coroutines.flow.Flow

class ServicioRepository(private val dao: ServicioDao) {

    val todos: Flow<List<Servicio>> = dao.obtenerTodos()

    fun obtenerPorVehiculo(vehiculoId: Int): Flow<List<Servicio>> = dao.obtenerPorVehiculo(vehiculoId)

    suspend fun insertar(servicio: Servicio): Long = dao.insertar(servicio)

    suspend fun actualizar(servicio: Servicio) = dao.actualizar(servicio)

    suspend fun eliminar(servicio: Servicio) = dao.eliminar(servicio)

    suspend fun obtenerPorId(id: Int): Servicio? = dao.obtenerPorId(id)

    suspend fun costoTotal(vehiculoId: Int): Double = dao.costoTotalPorVehiculo(vehiculoId) ?: 0.0
}
