package com.tuapp.controlvehiculos.data.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.tuapp.controlvehiculos.data.dao.ServicioDao
import com.tuapp.controlvehiculos.data.dao.VehiculoDao
import com.tuapp.controlvehiculos.data.entities.Servicio
import com.tuapp.controlvehiculos.data.entities.Vehiculo

@Database(
    entities = [Vehiculo::class, Servicio::class],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {

    abstract fun vehiculoDao(): VehiculoDao
    abstract fun servicioDao(): ServicioDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "control_vehiculos_db"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}
