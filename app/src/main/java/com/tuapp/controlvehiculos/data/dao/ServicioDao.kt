package com.tuapp.controlvehiculos.data.dao

import androidx.room.*
import com.tuapp.controlvehiculos.data.entities.Servicio
import kotlinx.coroutines.flow.Flow

@Dao
interface ServicioDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertar(servicio: Servicio): Long

    @Update
    suspend fun actualizar(servicio: Servicio)

    @Delete
    suspend fun eliminar(servicio: Servicio)

    @Query("SELECT * FROM servicios ORDER BY fecha DESC")
    fun obtenerTodos(): Flow<List<Servicio>>

    @Query("SELECT * FROM servicios WHERE vehiculoId = :vehiculoId ORDER BY fecha DESC")
    fun obtenerPorVehiculo(vehiculoId: Int): Flow<List<Servicio>>

    @Query("SELECT * FROM servicios WHERE id = :id")
    suspend fun obtenerPorId(id: Int): Servicio?

    @Query("SELECT SUM(costo) FROM servicios WHERE vehiculoId = :vehiculoId")
    suspend fun costoTotalPorVehiculo(vehiculoId: Int): Double?
}
