package com.example.firstapk

import kotlinx.coroutines.flow.Flow

class TutorialRepository(private val tutorialDao: TutorialDao) {

    val todosLosTutoriales: Flow<List<TutorialItem>> = tutorialDao.obtenerTodos()

    suspend fun insertar(tutorial: TutorialItem) {
        tutorialDao.insertar(tutorial)
    }

    suspend fun eliminar(tutorial: TutorialItem) {
        tutorialDao.eliminar(tutorial)
    }
}
