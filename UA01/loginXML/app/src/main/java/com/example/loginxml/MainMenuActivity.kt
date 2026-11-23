package com.example.loginxml

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.net.toUri
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.loginxml.databinding.ActivityMainMenuBinding

class MainMenuActivity : AppCompatActivity() {
    private lateinit var binding : ActivityMainMenuBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainMenuBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val usuario = intent.getStringExtra("usuario")
        binding.textViewBienvenida.text = "¡Bienvenido, $usuario!"

        binding.btnNavegador.setOnClickListener {
            val inputNavegador = binding.inputTexto.text.toString()
            val intentNavegador = Intent(Intent.ACTION_VIEW)
            intentNavegador.data = "https://www.google.com/search?q=${inputNavegador}".toUri()
            startActivity(intentNavegador)
        }

        binding.btnTelefono.setOnClickListener {
            val inputTelefono = binding.inputTexto.text.toString()
            val intentTelefono = Intent(Intent.ACTION_DIAL)
            intentTelefono.data = "tel:$inputTelefono".toUri()
            startActivity(intentTelefono)
        }

        binding.btnMensaje.setOnClickListener {
            val inputMensaje = binding.inputTexto.text.toString()
            val intentMensaje = Intent(Intent.ACTION_VIEW)
            intentMensaje.data = Uri.parse("smsto:" + inputMensaje)
            intentMensaje.putExtra("sms_body", "Hola desde mi app")
            startActivity(intentMensaje)
        }

        binding.btnCompartir.setOnClickListener {
            val inputCompartir = binding.inputTexto.text.toString()
            val intentCompartir = Intent(Intent.ACTION_SEND)
            intentCompartir.type = "text/plain"
            intentCompartir.putExtra(Intent.EXTRA_TEXT, inputCompartir)
            startActivity(Intent.createChooser(intentCompartir, "Compartir con..."))
        }

        binding.btnAtras?.setOnClickListener {
            finish()
        }
    }
}