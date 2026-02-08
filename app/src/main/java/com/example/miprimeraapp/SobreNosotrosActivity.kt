package com.example.miprimeraapp

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.miprimeraapp.databinding.ActivitySobreNosotrosBinding

class SobreNosotrosActivity : AppCompatActivity() {

    private lateinit var binding: ActivitySobreNosotrosBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Cargar el layout utilizando inflate
        binding = ActivitySobreNosotrosBinding.inflate(layoutInflater)
        setContentView(binding.root)
    }
}