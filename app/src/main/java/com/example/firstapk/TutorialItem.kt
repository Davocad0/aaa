package com.example.firstapk

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "tutoriales")
data class TutorialItem(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val titulo: String,
    val descripcion: String
)
