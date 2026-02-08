package com.example.miprimeraapp

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.miprimeraapp.databinding.ActivityLocalizacionBinding

class LocalizacionActivity : AppCompatActivity() {

    private lateinit var binding: ActivityLocalizacionBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Inicializamos la vista usando ViewBinding (inflate)
        binding = ActivityLocalizacionBinding.inflate(layoutInflater)
        setContentView(binding.root)
    }
}