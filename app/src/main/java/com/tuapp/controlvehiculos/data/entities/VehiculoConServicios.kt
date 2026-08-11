package com.tuapp.controlvehiculos.data.entities

import androidx.room.Embedded
import androidx.room.Relation

data class VehiculoConServicios(
    @Embedded val vehiculo: Vehiculo,
    @Relation(
        parentColumn = "id",
        entityColumn = "vehiculoId"
    )
    val servicios: List<Servicio>
)
