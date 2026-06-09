package com.example.firstapk

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface TutorialDao {
    @Query("SELECT * FROM tutoriales")
    fun obtenerTodos(): Flow<List<TutorialItem>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertar(tutorial: TutorialItem)

    @Delete
    suspend fun eliminar(tutorial: TutorialItem)

    @Query("DELETE FROM tutoriales")
    suspend fun eliminarTodo()
}
