package com.example.firstapk

import android.os.Build
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class HomeActivity : AppCompatActivity() {

    // Inicialización del ViewModel usando el Factory y el repositorio de BaseApp
    private val viewModel: HomeViewModel by viewModels {
        HomeViewModel.HomeViewModelFactory((application as BaseApp).tutorialRepository)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_home)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.headerView)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(0, systemBars.top, 0, 0)
            insets
        }

        // Recepción de Objeto por Intent (Parcelable)
        val usuarioObj = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            intent.getParcelableExtra("EXTRA_USUARIO", Usuario::class.java)
        } else {
            @Suppress("DEPRECATION")
            intent.getParcelableExtra<Usuario>("EXTRA_USUARIO")
        }

        val nombre = usuarioObj?.nombre ?: "Usuario"
        findViewById<TextView>(R.id.tvBienvenida).text = getString(R.string.home_title, nombre)

        // Configuración del RecyclerView
        val rvTutorial = findViewById<RecyclerView>(R.id.rvTutorial)
        rvTutorial.layoutManager = LinearLayoutManager(this)
        
        val adapter = TutorialAdapter(mutableListOf())
        rvTutorial.adapter = adapter

        // Observando LiveData desde la Base de Datos
        viewModel.notas.observe(this) { nuevasNotas ->
            adapter.updateItems(nuevasNotas)
        }

        // Formulario de Anotaciones
        val etTitulo = findViewById<EditText>(R.id.etNotaTitulo)
        val etDesc = findViewById<EditText>(R.id.etNotaDescripcion)
        val btnGuardar = findViewById<Button>(R.id.btnGuardarNota)

        btnGuardar.setOnClickListener {
            val titulo = etTitulo.text.toString().trim()
            val desc = etDesc.text.toString().trim()

            if (titulo.isNotEmpty() && desc.isNotEmpty()) {
                // Guardamos la nota en Room a través del ViewModel
                viewModel.agregarNota(titulo, desc)
                
                etTitulo.text.clear()
                etDesc.text.clear()
                Toast.makeText(this, "Nota guardada", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "Completa los campos", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
