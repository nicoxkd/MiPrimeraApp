package com.example.miprimeraapp

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import com.example.miprimeraapp.databinding.ActivityInicioBinding

class InicioActivity : AppCompatActivity() {

    private lateinit var binding: ActivityInicioBinding

    // Definimos el "contrato" para recibir datos de vuelta desde la actividad de Contacto.
    // Esto sustituye al antiguo método startActivityForResult.
    private val respuestaContacto = registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
        // Comprobamos si la actividad de Contacto finalizó correctamente (RESULT_OK)
        if (result.resultCode == Activity.RESULT_OK) {
            val data = result.data
            // Extraemos los datos que nos ha devuelto el formulario
            val nombre = data?.getStringExtra("EXTRA_NOMBRE")
            val email = data?.getStringExtra("EXTRA_EMAIL")
            val mensaje = data?.getStringExtra("EXTRA_MENSAJE")

            // Construimos el mensaje final y actualizamos el TextView de bienvenida
            val textoCompleto = "Bienvenido de nuevo\n\nDatos recibidos del formulario:\nNombre: $nombre\nEmail: $email\nMensaje: $mensaje"
            binding.tvBienvenida.text = textoCompleto
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Inflamos la vista con ViewBinding
        binding = ActivityInicioBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Recuperamos el nombre de usuario que nos pasaron desde el Login.
        // Si por error viniera nulo, usamos "Usuario" por defecto.
        val usuario = intent.getStringExtra("EXTRA_USUARIO") ?: "Usuario"

        // Mostramos el saludo inicial
        binding.tvBienvenida.text = "Bienvenido, $usuario"

        // Botón para ir a Contacto usando el lanzador que espera respuesta
        binding.btnContacto.setOnClickListener {
            val intent = Intent(this, ContactoActivity::class.java)
            respuestaContacto.launch(intent)
        }

        // Botón para ir a Sobre Nosotros (navegación simple)
        binding.btnSobreNosotros.setOnClickListener {
            val intent = Intent(this, SobreNosotrosActivity::class.java)
            startActivity(intent)
        }

        // Botón para ir a Localización (navegación simple)
        binding.btnLocalizacion.setOnClickListener {
            val intent = Intent(this, LocalizacionActivity::class.java)
            startActivity(intent)
        }
    }
}