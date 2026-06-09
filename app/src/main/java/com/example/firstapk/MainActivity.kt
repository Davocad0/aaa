package com.example.firstapk

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.button.MaterialButton
import com.google.android.material.textfield.TextInputEditText
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main_container)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val etUsuario = findViewById<TextInputEditText>(R.id.etUsuario)
        val etPassword = findViewById<TextInputEditText>(R.id.etPassword)
        val btnIngresar = findViewById<MaterialButton>(R.id.buttonIngresar)

        btnIngresar.setOnClickListener {
            val nombreUser = etUsuario.text.toString().trim()
            val password = etPassword.text.toString().trim()

            if (nombreUser.isNotEmpty() && password.isNotEmpty()) {
                // 1. Uso de Plugins (Parcelize): Creamos el objeto Usuario
                val fechaActual = SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.getDefault()).format(Date())
                val usuarioObjeto = Usuario(
                    nombre = nombreUser,
                    contrasenia = password,
                    fechaIngreso = fechaActual
                )

                // 2. Uso de Intents para enviar un OBJETO completo
                val intent = Intent(this, HomeActivity::class.java)
                intent.putExtra("EXTRA_USUARIO", usuarioObjeto) 
                
                Toast.makeText(this, "Bienvenido $nombreUser", Toast.LENGTH_SHORT).show()
                startActivity(intent)
            } else {
                Toast.makeText(this, "Completa todos los campos", Toast.LENGTH_SHORT).show()
            }
        }
    }
}