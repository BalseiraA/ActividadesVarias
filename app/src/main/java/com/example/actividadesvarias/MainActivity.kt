package com.example.actividadesvarias

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.actividadesvarias.databinding.ActivityMainBinding


class MainActivity : AppCompatActivity() {
    lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        binding.botonSend.setOnClickListener{
            val miHeroe = Heroe("Aimep3", 1, 100)
            val bundle = Bundle().apply {
                putString("USER_NAME", binding.txtName.text.toString()) //para empaquetar la información que se deberá guardar
                putInt("USER_AGE", 21)
                putBoolean("IS_STUDENT", true)
                putParcelable("USER_HEROE", miHeroe)
            }
            val intent = Intent(this, ActividadSecundaria::class.java).apply { //para mover datos entre actividades
                putExtras(bundle)
            }
            startActivity(intent)
        }
    }
}