package com.example.termometro_seguridad

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.activity.viewModels
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class ActivityTemperatura : AppCompatActivity() {
    private val viewModel: TemperaturaViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_temperatura)

        val etTemperatura = findViewById<EditText>(R.id.etTemperatura)
        val tvColVer = findViewById<TextView>(R.id.tvColVer)

        viewModel.tcolVer.observe(this) { texto ->
            tvColVer.text = texto
        }

        viewModel.color.observe(this) { color ->
            tvColVer.setTextColor(color)
        }

        findViewById<Button>(R.id.btnVerificar).setOnClickListener {
            val respuesta = etTemperatura.text.toString().toDoubleOrNull() ?: 0.0
            viewModel.verificar(respuesta)
        }
    }
}