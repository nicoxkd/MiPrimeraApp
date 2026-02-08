package com.example.miprimeraapp

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.miprimeraapp.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    // Declaramos la variable para el ViewBinding.
    // Esto nos permitirá acceder a los elementos del XML sin usar findViewById.
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Inicializamos el binding usando el método inflate como pide el enunciado.
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Configuramos el listener para el botón de Login
        binding.btnLogin.setOnClickListener {
            // Guardamos en variables lo que el usuario ha escrito en las cajas de texto
            val usuario = binding.etUsuario.text.toString()
            val contrasena = binding.etContrasena.text.toString()

            // Validamos que los campos no estén vacíos antes de continuar
            if (usuario.isNotEmpty() && contrasena.isNotEmpty()) {

                // Creamos el Intent para navegar a la pantalla de Inicio
                val intent = Intent(this, InicioActivity::class.java)

                // Pasamos el nombre de usuario a la siguiente actividad mediante un "Extra"
                intent.putExtra("EXTRA_USUARIO", usuario)

                // Iniciamos la nueva actividad
                startActivity(intent)
            } else {
                // Si falta algún dato, avisamos al usuario con un Toast
                Toast.makeText(this, "Por favor, rellena todos los campos", Toast.LENGTH_SHORT).show()
            }
        }
    }
}