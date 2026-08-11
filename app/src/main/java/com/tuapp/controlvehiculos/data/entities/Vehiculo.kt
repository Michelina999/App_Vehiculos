package com.tuapp.controlvehiculos.data.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "vehiculos")
data class Vehiculo(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val marca: String,
    val modelo: String,
    val anio: Int,
    val placa: String,
    val color: String,
    val propietario: String
)
