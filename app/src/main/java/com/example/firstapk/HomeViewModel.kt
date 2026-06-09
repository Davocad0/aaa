package com.example.firstapk

import androidx.lifecycle.*
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class HomeViewModel(private val repository: TutorialRepository) : ViewModel() {

    // Ahora obtenemos los datos directamente de Room como LiveData
    val notas: LiveData<List<TutorialItem>> = repository.todosLosTutoriales.asLiveData()

    private val _estaCargando = MutableLiveData<Boolean>()
    val estaCargando: LiveData<Boolean> get() = _estaCargando

    // Función para agregar una nota persistente
    fun agregarNota(titulo: String, descripcion: String) {
        viewModelScope.launch {
            _estaCargando.value = true
            
            // Simulación de carga (opcional, puedes quitar el delay)
            delay(500) 
            
            val nuevaNota = TutorialItem(titulo = titulo, descripcion = descripcion)
            repository.insertar(nuevaNota)
            
            _estaCargando.value = false
        }
    }

    // Factory para el ViewModel
    class HomeViewModelFactory(private val repository: TutorialRepository) : ViewModelProvider.Factory {
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            if (modelClass.isAssignableFrom(HomeViewModel::class.java)) {
                @Suppress("UNCHECKED_CAST")
                return HomeViewModel(repository) as T
            }
            throw IllegalArgumentException("Unknown ViewModel class")
        }
    }
}
