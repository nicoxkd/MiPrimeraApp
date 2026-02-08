package com.example.miprimeraapp

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.miprimeraapp.databinding.ActivityContactoBinding

class ContactoActivity : AppCompatActivity() {

    private lateinit var binding: ActivityContactoBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Configuramos ViewBinding para acceder a los EditText del diseño
        binding = ActivityContactoBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnEnviarContacto.setOnClickListener {
            // Obtenemos los valores introducidos por el usuario
            val nombre = binding.etNombreContacto.text.toString()
            val email = binding.etEmailContacto.text.toString()
            val mensaje = binding.etMensajeContacto.text.toString()

            // Creamos un Intent vacío solo para transportar los datos de vuelta
            val intentRespuesta = Intent()
            intentRespuesta.putExtra("EXTRA_NOMBRE", nombre)
            intentRespuesta.putExtra("EXTRA_EMAIL", email)
            intentRespuesta.putExtra("EXTRA_MENSAJE", mensaje)

            // Establecemos el resultado como OK y adjuntamos el intent con los datos
            setResult(Activity.RESULT_OK, intentRespuesta)

            // Cerramos la actividad actual para volver automáticamente a la anterior (Inicio)
            finish()
        }
    }
}