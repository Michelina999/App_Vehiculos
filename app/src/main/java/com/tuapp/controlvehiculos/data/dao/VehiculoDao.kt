package com.tuapp.controlvehiculos.data.dao

import androidx.room.*
import com.tuapp.controlvehiculos.data.entities.Vehiculo
import com.tuapp.controlvehiculos.data.entities.VehiculoConServicios
import kotlinx.coroutines.flow.Flow

@Dao
interface VehiculoDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertar(vehiculo: Vehiculo): Long

    @Update
    suspend fun actualizar(vehiculo: Vehiculo)

    @Delete
    suspend fun eliminar(vehiculo: Vehiculo)

    @Query("SELECT * FROM vehiculos ORDER BY marca ASC")
    fun obtenerTodos(): Flow<List<Vehiculo>>

    @Query("SELECT * FROM vehiculos WHERE id = :id")
    suspend fun obtenerPorId(id: Int): Vehiculo?

    @Transaction
    @Query("SELECT * FROM vehiculos WHERE id = :vehiculoId")
    suspend fun obtenerConServicios(vehiculoId: Int): VehiculoConServicios?

    @Query("SELECT * FROM vehiculos WHERE marca LIKE '%' || :busqueda || '%' OR modelo LIKE '%' || :busqueda || '%' OR placa LIKE '%' || :busqueda || '%'")
    fun buscar(busqueda: String): Flow<List<Vehiculo>>
}
