package com.tuapp.controlvehiculos.data.entities

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "servicios",
    foreignKeys = [
        ForeignKey(
            entity = Vehiculo::class,
            parentColumns = ["id"],
            childColumns = ["vehiculoId"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [Index(value = ["vehiculoId"])]
)
data class Servicio(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val vehiculoId: Int,
    val tipoServicio: String,
    val descripcion: String,
    val fecha: String,
    val costo: Double,
    val mecanico: String
)
