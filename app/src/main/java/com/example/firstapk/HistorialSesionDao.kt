package com.example.firstapk

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface HistorialSesionDao {
    @Query("SELECT * FROM historial_sesiones ORDER BY fechaHora DESC")
    fun obtenerTodo(): Flow<List<HistorialSesion>>

    @Insert
    suspend fun insertar(sesion: HistorialSesion)

    @Query("DELETE FROM historial_sesiones")
    suspend fun eliminarTodo()
}
