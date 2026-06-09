package com.example.firstapk

import android.app.Application

class BaseApp : Application() {
    val database by lazy { AppDatabase.getDatabase(this) }
    val usuarioRepository by lazy { UsuarioRepository(database.usuarioDao()) }
    val tutorialRepository by lazy { TutorialRepository(database.tutorialDao()) }
}
