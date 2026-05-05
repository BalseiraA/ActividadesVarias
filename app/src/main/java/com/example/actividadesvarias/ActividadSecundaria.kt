package com.example.actividadesvarias

import android.os.Bundle
import android.view.LayoutInflater
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.actividadesvarias.databinding.ActivityActividadSecundariaBinding

class ActividadSecundaria : AppCompatActivity() {

    lateinit var binding: ActivityActividadSecundariaBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityActividadSecundariaBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val bundle = intent.extras

        val miHeroe = bundle?.getParcelable<Heroe>("USER_HEROE")

        binding.txtName.text = "Hola, soy ${miHeroe?.nombre}!" //para desempaquetar información guardada en intent y mostrarla
        binding.txtAge.text = "Soy nivel ${miHeroe?.nivel}"
        binding.txtStudent.text = "Tengo ${miHeroe?.vida} de HP"

    }
}