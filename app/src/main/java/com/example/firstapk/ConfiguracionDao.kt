package com.example.firstapk

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface ConfiguracionDao {
    @Query("SELECT * FROM configuracion WHERE clave = :clave LIMIT 1")
    suspend fun obtenerPorClave(clave: String): Configuracion?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun guardar(config: Configuracion)

    @Query("SELECT * FROM configuracion")
    fun obtenerTodas(): Flow<List<Configuracion>>
}
