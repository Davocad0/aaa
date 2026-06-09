package com.example.firstapk

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "historial_sesiones")
data class HistorialSesion(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val nombreUsuario: String,
    val fechaHora: String,
    val accion: String // "LOGIN", "LOGOUT", etc.
)
