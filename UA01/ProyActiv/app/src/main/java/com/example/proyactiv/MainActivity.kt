package com.example.proyactiv

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.proyactiv.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        enableEdgeToEdge()
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
//        binding.miBoton.setOnClickListener {
//            val toast = Toast.makeText(
//                applicationContext,
//                "¡Saludos!",
//                Toast.LENGTH_SHORT
//            ).show()
//            val intent = Intent(this, WelcomeActivity::class.java)
//            startActivity(intent)
//        }
        binding.buttonSend.setOnClickListener {
            val message = binding.editTextMessage.text.toString()
            val intent = Intent(this, SecondActivity::class.java).apply {
                putExtra("EXTRA_MESSAGE", message)
            }
            startActivity(intent)
        }

        binding.buttonOpenBrowser?.setOnClickListener {
            val webpage: Uri = Uri.parse("https://www.google.com")
            val intent = Intent(Intent.ACTION_VIEW, webpage)
            startActivity(intent)
        }
    }

//    // Primero se crea la función
//    override fun onStop() {
//        // Hereda de super
//        super.onStop()
//        // Muestra la pantalla de detenida
//        setContentView(R.layout.stop)
//    }
}